package prj.service;

import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import prj.configuration.properties.MailProperties;
import prj.model.User;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SenderMailServiceTest {

    @Mock
    private MailProperties mailProperties;

    @Mock
    private JavaMailSender javaMailSender;

    @Mock
    private MimeMessage mimeMessage;

    @InjectMocks
    private SenderMailService senderMailService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setName("testuser");
        testUser.setEmail("test@example.com");
        testUser.setVerificationCode("test-code-123");
    }

    @Test
    void sendVerificationEmail_ShouldSendEmail() throws Exception {
        when(javaMailSender.createMimeMessage()).thenReturn(mimeMessage);
        when(mailProperties.from()).thenReturn("noreply@example.com");
        when(mailProperties.sender()).thenReturn("App Name");
        when(mailProperties.subject()).thenReturn("Verify your email");
        when(mailProperties.content()).thenReturn("Hello $name, click here: $url");
        when(mailProperties.baseUrl()).thenReturn("http://localhost:8080");

        senderMailService.sendVerificationEmail(testUser);

        verify(javaMailSender).createMimeMessage();
        verify(javaMailSender).send(any(MimeMessage.class));
    }
}