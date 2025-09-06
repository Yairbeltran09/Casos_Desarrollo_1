package io.bootify.my_appdesarrollo.controller;

import io.bootify.my_appdesarrollo.model.ConductorDTO;
import io.bootify.my_appdesarrollo.service.ConductorService;
import io.bootify.my_appdesarrollo.util.ReferencedException;
import io.bootify.my_appdesarrollo.util.WebUtils;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/conductors")
public class ConductorController {

    private final ConductorService conductorService;

    public ConductorController(final ConductorService conductorService) {
        this.conductorService = conductorService;
    }

    @GetMapping
    public String list(final Model model) {
        model.addAttribute("conductors", conductorService.findAll());
        return "conductor/list";
    }

    @GetMapping("/add")
    public String add(@ModelAttribute("conductor") final ConductorDTO conductorDTO) {
        return "conductor/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute("conductor") @Valid final ConductorDTO conductorDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "conductor/add";
        }
        conductorService.create(conductorDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("conductor.create.success"));
        return "redirect:/conductors";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id, final Model model) {
        model.addAttribute("conductor", conductorService.get(id));
        return "conductor/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id,
            @ModelAttribute("conductor") @Valid final ConductorDTO conductorDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "conductor/edit";
        }
        conductorService.update(id, conductorDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("conductor.update.success"));
        return "redirect:/conductors";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable(name = "id") final Long id,
            final RedirectAttributes redirectAttributes) {
        try {
            conductorService.delete(id);
            redirectAttributes.addFlashAttribute(WebUtils.MSG_INFO, WebUtils.getMessage("conductor.delete.success"));
        } catch (final ReferencedException referencedException) {
            redirectAttributes.addFlashAttribute(WebUtils.MSG_ERROR, WebUtils.getMessage(
                    referencedException.getKey(), referencedException.getParams().toArray()));
        }
        return "redirect:/conductors";
    }

}
