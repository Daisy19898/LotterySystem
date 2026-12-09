package com.daisy.lotterysystem.common.utils;

import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import java.util.Properties;

/**
 * 邮件工具类
 *
 * <p>与短信工具类（SMSUtil）对应：负责把一条消息发给指定收件人，
 * 配置项从 application.properties 的 mail.* 读取。</p>
 */
@Component
public class EmailUtil {
    private static final Logger logger = LoggerFactory.getLogger(EmailUtil.class);

    /** 验证码邮件主题 */
    private static final String VERIFICATION_SUBJECT = "【抽奖系统】登录验证码";

    /** 验证码邮件正文模板，%s 为验证码 */
    private static final String VERIFICATION_CONTENT =
            "<h3>登录验证码</h3>"
                    + "<p>本次验证码：<b style=\"font-size:20px;\">%s</b>，5 分钟内有效。</p>"
                    + "<p>如非本人操作，请忽略本邮件。</p>";

    @Value("${mail.host}")
    private String host;

    @Value("${mail.port}")
    private int port;

    @Value("${mail.username}")
    private String username;

    @Value("${mail.password}")
    private String password;

    /**
     * 发送登录验证码邮件
     *
     * @param mail 收件人邮箱
     * @param code 验证码
     */
    public void sendEmail(String mail, String code) {
        try {
            JavaMailSenderImpl mailSender = createMailSender();
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");
            helper.setFrom(username);
            helper.setTo(mail);
            helper.setSubject(VERIFICATION_SUBJECT);
            helper.setText(String.format(VERIFICATION_CONTENT, code), true);
            mailSender.send(message);
            logger.info("向{}发送验证码邮件成功", mail);
            return;
        } catch (Exception e) {
            logger.error("向{}发送验证码邮件失败", mail, e);
        }
    }

    /**
     * 使用配置初始化邮件客户端
     *
     * @return JavaMailSenderImpl
     */
    private JavaMailSenderImpl createMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(host);
        mailSender.setPort(port);
        mailSender.setUsername(username);
        mailSender.setPassword(password);
        mailSender.setDefaultEncoding("UTF-8");
        Properties properties = mailSender.getJavaMailProperties();
        properties.put("mail.smtp.auth", "true");
        // QQ/163 邮箱使用 465 端口时需要开启 SSL；若改用 587 端口，请去掉 ssl 并开启 starttls
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.connectiontimeout", "5000");
        properties.put("mail.smtp.timeout", "5000");
        properties.put("mail.smtp.writetimeout", "5000");
        return mailSender;
    }
}
