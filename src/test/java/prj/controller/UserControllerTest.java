package prj.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.*;
import prj.dto.UserDto;
import prj.service.HelloService;
import prj.service.UserService;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
public class UserControllerTest {
    @MockitoBean
    private UserService userService;
    @MockitoBean
    private HelloService helloService;

    @Autowired
    private MockMvc mvc;

    @Test
    void testGetUsers() throws Exception {
        UserDto userDto = new UserDto(1L, "username");
        given(userService.getAllUsers()).willReturn(List.of(userDto));
        mvc.perform(get("/users").with(user("user").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].name").value("username"));
    }

    @Test
    void testHello() throws Exception {
        mvc.perform(get("/hello").with(user("user").roles("USER"))
                .param("name", "abc"))
                .andExpect(status().isOk());
    }

    @Test
    void testPostUser() throws Exception {
        UserDto savedUserDto = new UserDto(1L, "aboba");
        given(userService.saveUser(any(UserDto.class))).willReturn(savedUserDto);
        mvc.perform(post("/user").with(csrf()).with(user("user").roles("USER"))
                .param("name", "aboba")
        ).andExpect(status().isOk());
    }

    @Test
    void testPostUserError() throws Exception {
        mvc.perform(post("/user").with(user("user").roles("USER"))
        ).andExpect(status().is4xxClientError());
    }

    @Test
    void testPutError() throws Exception {
        mvc.perform(put("/users").with(user("user").roles("USER"))).andExpect(status().is4xxClientError());
    }

    @Test
    void testPut() throws Exception {
        UserDto userDto = new UserDto(1L, "aboba");
        given(userService.findUserById(1L)).willReturn(null);
        mvc.perform(put("/users").with(csrf()).with(user("user").roles("USER")).param("id", "1").param("name", "aboba")).andExpect(status().isOk());
    }

    @Test
    void testDelete() throws Exception {
        mvc.perform(delete("/users").with(csrf()).with(user("admin").roles("ADMIN").authorities(() -> {return "ADMIN";})).param("id", "1")).andExpect(status().is4xxClientError());
    }
}
