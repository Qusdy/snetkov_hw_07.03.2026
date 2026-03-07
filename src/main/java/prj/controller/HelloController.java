package prj.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import prj.dto.UserDto;
import prj.service.HelloService;
import prj.service.UserService;
import java.util.List;

@RestController
public class HelloController {
    private final HelloService helloService;
    private final UserService userService;

    public HelloController(HelloService helloService, UserService userService) {
        this.helloService = helloService;
        this.userService = userService;
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(required = false, name="name") String name) {
        return helloService.sayHello(name);
    }

    @GetMapping(value = "/users", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<UserDto> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/user")
    public UserDto addUser(@RequestParam(name="name") String name) {
        UserDto user = new UserDto();
        user.setName(name);
        return userService.saveUser(user);
    }

    @PutMapping("/users")
    public UserDto updateUser(@RequestParam(required = true, name="id") Long id, @RequestParam(required = true, name="name") String name) {
        if (findUserById(id) == null) {
            return null;
        } else {
            userService.updateUser(id, name);
            return findUserById(id);
        }
    }

    @GetMapping("/{id}")
    public UserDto findUserById(@PathVariable("id") Long id) {
        return userService.findUserById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable("id") Long id) {
        userService.deleteUserById(id);
    }
}