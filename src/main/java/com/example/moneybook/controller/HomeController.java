package com.example.moneybook.controller;

import javax.validation.Valid;
import com.example.moneybook.domain.TransactionType;
import com.example.moneybook.dto.TransactionForm;
import com.example.moneybook.service.TransactionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    private final TransactionService transactionService;

    public HomeController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/")
    public String index(Model model) {
        if (!model.containsAttribute("transactionForm")) {
            model.addAttribute("transactionForm", new TransactionForm());
        }
        if (!model.containsAttribute("editing")) {
            model.addAttribute("editing", false);
        }
        model.addAttribute("types", TransactionType.values());
        model.addAttribute("transactions", transactionService.findAll());
        model.addAttribute("summary", transactionService.summarize());
        return "index";
    }

    @GetMapping("/transactions/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("transactionForm", TransactionForm.from(transactionService.findById(id)));
        model.addAttribute("editing", true);
        model.addAttribute("editId", id);
        model.addAttribute("types", TransactionType.values());
        model.addAttribute("transactions", transactionService.findAll());
        model.addAttribute("summary", transactionService.summarize());
        return "index";
    }

    @PostMapping("/transactions")
    public String create(
            @Valid @ModelAttribute TransactionForm transactionForm,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("types", TransactionType.values());
            model.addAttribute("transactions", transactionService.findAll());
            model.addAttribute("summary", transactionService.summarize());
            return "index";
        }

        transactionService.create(transactionForm);
        redirectAttributes.addFlashAttribute("message", "\uB0B4\uC5ED\uC744 \uCD94\uAC00\uD588\uC2B5\uB2C8\uB2E4.");
        return "redirect:/";
    }

    @PostMapping("/transactions/{id}")
    public String update(
            @PathVariable Long id,
            @Valid @ModelAttribute TransactionForm transactionForm,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("editing", true);
            model.addAttribute("editId", id);
            model.addAttribute("types", TransactionType.values());
            model.addAttribute("transactions", transactionService.findAll());
            model.addAttribute("summary", transactionService.summarize());
            return "index";
        }

        transactionService.update(id, transactionForm);
        redirectAttributes.addFlashAttribute("message", "\uB0B4\uC5ED\uC744 \uC218\uC815\uD588\uC2B5\uB2C8\uB2E4.");
        return "redirect:/";
    }
}
