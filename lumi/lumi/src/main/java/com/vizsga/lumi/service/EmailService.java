package com.vizsga.lumi.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.HtmlUtils;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String from;

    public void sendVerificationEmail(String to, String firstName, String code) {
        String html = """
                <div style="font-family: Arial, sans-serif; max-width: 480px; margin: 0 auto; padding: 24px; border: 1px solid #e0e0e0; border-radius: 8px;">
                  <h2 style="color: #333;">Üdv, %s!</h2>
                  <p style="color: #555;">Köszönjük a regisztrációt. Az alábbi kóddal tudod aktiválni a fiókodat:</p>
                  <div style="font-size: 32px; font-weight: bold; letter-spacing: 8px; text-align: center; background: #f4f4f4; padding: 16px; border-radius: 6px; color: #222;">
                    %s
                  </div>
                  <p style="color: #777; font-size: 13px;">A kód 15 percig érvényes. Ha nem te regisztráltál, hagyd figyelmen kívül ezt a levelet.</p>
                </div>
                """.formatted(HtmlUtils.htmlEscape(firstName), code);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject("Lumi – Fiók aktiválása");
            helper.setText(html, true);   // true = HTML tartalom
            mailSender.send(message);
        } catch (MessagingException | MailException e) {
            log.error("Email küldési hiba: {}", e.getMessage(), e);
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,
                    "Az email küldése nem sikerült", e);
        }
    }
}