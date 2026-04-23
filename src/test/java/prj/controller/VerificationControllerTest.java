package prj.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import prj.service.UserService;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VerificationController.class)
public class VerificationControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private UserService userService;

    @Test
    @WithMockUser
    void verify_WithValidCode_ShouldRedirectToLoginWithVerified() throws Exception {
        when(userService.verifyUser("valid-code-123")).thenReturn(true);

        mvc.perform(get("/verification")
                        .param("code", "valid-code-123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?verified"));
    }

    @Test
    @WithMockUser
    void verify_WithInvalidCode_ShouldRedirectToLoginWithError() throws Exception {
        when(userService.verifyUser("invalid-code")).thenReturn(false);

        mvc.perform(get("/verification")
                        .param("code", "invalid-code"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"));
    }

    @Test
    @WithMockUser
    void verify_WithEmptyCode_ShouldRedirectToLoginWithError() throws Exception {
        when(userService.verifyUser("")).thenReturn(false);

        mvc.perform(get("/verification")
                        .param("code", ""))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"));
    }

    @Test
    void verify_WithNullCode_ShouldReturnBadRequest() throws Exception {
        mvc.perform(get("/verification"))
                .andExpect(status().is4xxClientError());
    }
}