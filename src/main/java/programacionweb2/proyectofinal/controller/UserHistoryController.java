package programacionweb2.proyectofinal.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import programacionweb2.proyectofinal.data.User;
import programacionweb2.proyectofinal.service.HistoryService;

@Controller
public class UserHistoryController {
    private final HistoryService historyService;

    public UserHistoryController(
            HistoryService historyService) {

        this.historyService = historyService;
    }

    @GetMapping("/user/history")
    public String history(
            @AuthenticationPrincipal User user,
            Model model) {

        model.addAttribute(
                "orders",
                historyService.getHistory(
                        user.getId()));

        return "userhistory";
    }
}