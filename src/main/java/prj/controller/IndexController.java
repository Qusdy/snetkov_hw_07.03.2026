package prj.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import prj.AOP.Benchmark;
import prj.AOP.Metrics;

@Controller
public class IndexController {
    @GetMapping(value = "")
    @Metrics
    @Benchmark
    public String index() {
        return "index";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
