package com.vizsga.lumi.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.util.HtmlUtils;
import com.vizsga.lumi.model.cart.TableSize;
import org.springframework.scheduling.annotation.Async;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    @Value("${spring.mail.username}")
    private String from;

    @Async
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
            log.error("Nem sikerült elküldeni az aktiváló emailt erre a címre: {}", to, e);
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
    public record ReservationDetails(
            Integer reservationId,
            String to,
            String firstName,
            String eventName,
            LocalDateTime startTime,
            String location,
            int quantity,
            int totalPrice,
            TableSize tableSize,
            boolean adult
    ) {
    }

    @Async
    public void sendReservationEmail(ReservationDetails d) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(from);
            helper.setTo(d.to());
            helper.setSubject("Lumi – Foglalás visszaigazolása: " + d.eventName());
            helper.setText(buildReservationHtml(d), true);
            mailSender.send(message);
        } catch (MessagingException | MailException e) {
            log.error("Nem sikerült elküldeni a foglalási visszaigazoló emailt erre a címre: {}",
                    d.to(), e);
        }
    }


    private String buildReservationHtml(ReservationDetails d) {
        Locale hu = Locale.of("hu", "HU");
        String when = d.startTime().format(DateTimeFormatter.ofPattern("yyyy. MM. dd. HH:mm", hu));
        String price = NumberFormat.getIntegerInstance(hu).format(d.totalPrice()) + " Ft";

        // zöld = 18 éven felüli, piros = 18 év alatti
        String stripeColor = d.adult() ? "#16a34a" : "#dc2626";
        String stripeTitle = d.adult() ? "ZÖLD KARSZALAG" : "PIROS KARSZALAG";
        String stripeText = d.adult()
                ? "A rendezvény napján elmúltál 18 éves."
                : "A rendezvény napján még nem töltötted be a 18. életévedet.";

        String rows = row("Esemény", d.eventName())
                + row("Időpont", when)
                + row("Helyszín", d.location())
                + row("Jegyek száma", d.quantity() + " db")
                + row("Asztal", tableLabel(d.tableSize()))
                + row("Fizetendő összeg", price)
                + row("Foglalási azonosító", "#" + d.reservationId());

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
                                A foglalásodat rögzítettük. Az alábbi adatokkal várunk az eseményen.
                              </p>
                            </td>
                          </tr>
                          <tr>
                            <td bgcolor="{{stripeColor}}"
                                style="background-color:{{stripeColor}};padding:18px 32px;text-align:center;color:#ffffff;">
                              <div style="font-size:22px;font-weight:bold;letter-spacing:3px;">{{stripeTitle}}</div>
                              <div style="font-size:13px;margin-top:6px;">{{stripeText}}</div>
                            </td>
                          </tr>
                          <tr>
                            <td style="padding:24px 32px 8px 32px;">
                              <table role="presentation" width="100%" cellspacing="0" cellpadding="0">
                                {{rows}}
                              </table>
                            </td>
                          </tr>
                          <tr>
                            <td style="padding:8px 32px 32px 32px;">
                              <div style="background-color:#fef3c7;border-radius:8px;padding:14px 16px;
                                          font-size:13px;line-height:1.6;color:#92400e;">
                                <strong>Fizetés:</strong> kizárólag készpénzzel, a helyszínen, belépéskor.
                                Online fizetésre nincs lehetőség.
                              </div>
                              <p style="margin:16px 0 0 0;font-size:13px;line-height:1.6;color:#6b7280;">
                                Belépéskor mutasd meg ezt az emailt. A fenti csík színe alapján kapod meg a karszalagodat.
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
                .replace("{{name}}", HtmlUtils.htmlEscape(d.firstName(), "UTF-8"))
                .replace("{{stripeColor}}", stripeColor)
                .replace("{{stripeTitle}}", stripeTitle)
                .replace("{{stripeText}}", stripeText)
                .replace("{{rows}}", rows);
    }

    private String row(String label, String value) {
        return "<tr>"
                + "<td style=\"padding:8px 0;color:#6b7280;font-size:14px;width:45%;\">"
                + HtmlUtils.htmlEscape(label, "UTF-8") + "</td>"
                + "<td style=\"padding:8px 0;color:#111827;font-size:14px;font-weight:bold;\">"
                + HtmlUtils.htmlEscape(value, "UTF-8") + "</td>"
                + "</tr>";
    }

    private String tableLabel(TableSize size) {
        return switch (size) {
            case NONE -> "Nincs";
            case SMALL -> "Kis asztal";
            case MEDIUM -> "Közepes asztal";
            case LARGE -> "Nagy asztal";
        };
    }
}