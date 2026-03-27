package ma.fstg.security.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String login() {
        return view("login");
    }

    @GetMapping("/home")
    public String home() {
        return view("home");
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return view("admin-dashboard");
    }

    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return view("user-dashboard");
    }

    private String view(String pageName) {
        return pageName;
    }
}