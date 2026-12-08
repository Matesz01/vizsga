package com.vizsga.lumi.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.HtmlUtils;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String from;

    public void sendVerificationEmail(String to, String firstName, String code) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject("Lumi – Fiók aktiválása");
            helper.setText(buildHtml(firstName, code), true);
            mailSender.send(message);
        } catch (MessagingException | MailException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Az aktiváló email küldése nem sikerült");
        }
    }

    private String buildHtml(String firstName, String code) {
        String html = """
                <!DOCTYPE html>
                <html lang="hu">
                <body style="margin:0;padding:0;background-color:#f3f4f6;font-family:Arial,Helvetica,sans-serif;">
                  <table role="presentation" width="100%" cellspacing="0" cellpadding="0" style="background-color:#f3f4f6;padding:32px 0;">
                    <tr>
                      <td align="center">
                        <table role="presentation" width="480" cellspacing="0" cellpadding="0"
                               style="background-color:#ffffff;border-radius:12px;overflow:hidden;">
                          <tr>
                            <td style="background-color:#4f46e5;padding:24px;text-align:center;">
                              <h1 style="margin:0;color:#ffffff;font-size:26px;">Lumi</h1>
                            </td>
                          </tr>
                          <tr>
                            <td style="padding:32px 32px 16px 32px;color:#111827;">
                              <h2 style="margin:0 0 12px 0;font-size:20px;">Szia {{name}}!</h2>
                              <p style="margin:0;font-size:15px;line-height:1.6;color:#374151;">
                                Köszönjük a regisztrációt! A fiókod aktiválásához add meg az alábbi
                                6 jegyű kódot az alkalmazásban.
                              </p>
                            </td>
                          </tr>
                          <tr>
                            <td align="center" style="padding:16px 32px;">
                              <div style="display:inline-block;background-color:#eef2ff;border:2px dashed #4f46e5;
                                          border-radius:10px;padding:16px 32px;font-size:34px;font-weight:bold;
                                          letter-spacing:10px;color:#4f46e5;">
                                {{code}}
                              </div>
                            </td>
                          </tr>
                          <tr>
                            <td style="padding:8px 32px 32px 32px;">
                              <p style="margin:0;font-size:13px;line-height:1.6;color:#6b7280;">
                                A kód <strong>15 percig</strong> érvényes. Ha nem te regisztráltál,
                                nyugodtan hagyd figyelmen kívül ezt az emailt.
                              </p>
                            </td>
                          </tr>
                        </table>
                      </td>
                    </tr>
                  </table>
                </body>
                </html>
                """;
        return html
                .replace("{{name}}", HtmlUtils.htmlEscape(firstName))
                .replace("{{code}}", code);
    }
}