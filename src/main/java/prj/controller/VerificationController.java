package prj.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import prj.service.UserService;

@Controller
public class VerificationController {

    private final UserService userService;

    public VerificationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/verification")
    public String verify(@RequestParam("code") String code) {
        boolean verified = userService.verifyUser(code);
        if (verified) {
            return "redirect:/login?verified";
        }
        return "redirect:/login?error";
    }
}