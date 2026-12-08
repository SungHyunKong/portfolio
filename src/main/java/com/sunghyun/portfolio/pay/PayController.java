package com.sunghyun.portfolio.pay;

import com.sunghyun.portfolio.member.Member;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class PayController {

    private final PayService payService;

    @GetMapping("/")
    public String home() { return "redirect:/pay"; }

    @GetMapping("/pay")
    public String list(@SessionAttribute("loginUser") Member loginUser, Model model) {
        model.addAttribute("waiting", payService.waitingList());
        model.addAttribute("done", payService.doneList());
        model.addAttribute("loginUser", loginUser);
        return "pay/list";
    }

    @GetMapping("/pay/write")
    public String writeForm() { return "pay/write"; }

    @PostMapping("/pay/write")
    public String write(@SessionAttribute("loginUser") Member loginUser, Pay pay) {
        pay.setPayWriter(loginUser.getMemberName());
        payService.write(pay);
        return "redirect:/pay";
    }

    @GetMapping("/pay/{payCode}")
    public String detail(@PathVariable int payCode,
                         @SessionAttribute("loginUser") Member loginUser, Model model) {
        model.addAttribute("pay", payService.detail(payCode));
        model.addAttribute("loginUser", loginUser);
        return "pay/detail";
    }

    @PostMapping("/pay/{payCode}/approve")
    public String approve(@PathVariable int payCode, @SessionAttribute("loginUser") Member loginUser) {
        if (loginUser.isAdmin()) payService.approve(payCode, loginUser.getMemberName());
        return "redirect:/pay";
    }

    @PostMapping("/pay/{payCode}/reject")
    public String reject(@PathVariable int payCode, @SessionAttribute("loginUser") Member loginUser) {
        if (loginUser.isAdmin()) payService.reject(payCode, loginUser.getMemberName());
        return "redirect:/pay";
    }
}