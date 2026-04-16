package com.email.sender.service

import com.email.sender.dto.DashboardRequest
import com.email.sender.dto.EmailRequest
import com.email.sender.dto.MessageDto
import com.email.sender.entity.EmailLog
import com.email.sender.entity.Message
import com.email.sender.entity.Recipient
import com.email.sender.entity.User
import com.resend.Resend
import com.resend.core.exception.ResendException
import com.resend.services.emails.model.CreateEmailOptions
import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import jakarta.transaction.Transactional
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
@Transactional
class EmailService(
    @PersistenceContext private val entityManager: EntityManager,
    private val resend: Resend
) {
    private val log = LoggerFactory.getLogger(EmailService::class.java)

    fun sendMassiveEmail(emailRequest: EmailRequest) {
        val user = entityManager.find(User::class.java, emailRequest.user_id )
        val message = Message(
            user = user,
            subject = emailRequest.subject,
            body = emailRequest.body,
        )
        entityManager.persist(message)
        val emailLog = EmailLog(
            message = message,
            status = 1,
            sent_at = LocalDateTime.now()
        )
        entityManager.persist(emailLog)
        for (email in emailRequest.emails) {
            val params = CreateEmailOptions.builder()
                .from("Jhonny <yogui@jhoninformatic4.online>")
                .to(email)
                .subject(emailRequest.subject)
                .html(emailRequest.body)
                .build();

            try {
                val data = resend.emails().send(params);
                val recipient = Recipient(
                    emailLog = emailLog,
                    email = email
                )
                entityManager.persist(recipient)
                log.info("Email sent successfully to $email: ${data.id}")
            } catch (e: ResendException) {
                log.error("Failed to send email to $email: ${e.message}")
            }
        }
    }

    fun getDashboardInformation(): DashboardRequest {
        val nro = entityManager.createQuery("SELECT COUNT(m) FROM Message m", Int::class.java).singleResult
        val jpql = ("SELECT m.subject, m.body, COUNT(r.id) " +
                "FROM Message m " +
                "JOIN EmailLog e ON e.message.id = m.id " +
                "JOIN Recipient r ON r.emailLog.id = e.id " +
                "GROUP BY m.id " +
                "ORDER BY m.id DESC");
        val messages = entityManager.createQuery(jpql, List::class.java).setMaxResults(3).resultList

        val dashboardRequest = DashboardRequest(
            number = nro,
            messages = messages as List<MessageDto>
        )
        return dashboardRequest
    }
}