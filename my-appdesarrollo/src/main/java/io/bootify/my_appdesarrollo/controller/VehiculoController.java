package io.bootify.my_appdesarrollo.controller;

import io.bootify.my_appdesarrollo.model.VehiculoDTO;
import io.bootify.my_appdesarrollo.service.ConductorService;
import io.bootify.my_appdesarrollo.service.VehiculoService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/vehiculos")
public class VehiculoController {

    private final VehiculoService vehiculoService;
    private final ConductorService conductorService;

    public VehiculoController(final VehiculoService vehiculoService,
            final ConductorService conductorService) {
        this.vehiculoService = vehiculoService;
        this.conductorService = conductorService;
    }

    @ModelAttribute
    public void prepareContext(final Model model) {
        model.addAttribute("conductorValues", conductorService.getConductorValues());
    }

    @GetMapping
    public String list(final Model model) {
        model.addAttribute("vehiculoes", vehiculoService.findAll());
        return "vehiculo/list";
    }

    
    @GetMapping("/search")
    public String buscarPorPlaca(@RequestParam("placa") String placa,
                             final Model model,
                             final RedirectAttributes redirectAttributes) {
        try {
         VehiculoDTO vehiculo = vehiculoService.getByPlaca(placa);
        
        
        model.addAttribute("vehiculoes", java.util.List.of(vehiculo));
        
        return "vehiculo/list"; // reutilizamos la misma tabla
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute(WebUtils.MSG_ERROR,
                "No se encontró vehículo con la placa: " + placa);
        return "redirect:/vehiculos";
    }
}

    @GetMapping("/add")
    public String add(@ModelAttribute("vehiculo") final VehiculoDTO vehiculoDTO) {
        return "vehiculo/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute("vehiculo") @Valid final VehiculoDTO vehiculoDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "vehiculo/add";
        }
        vehiculoService.create(vehiculoDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("vehiculo.create.success"));
        return "redirect:/vehiculos";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id, final Model model) {
        model.addAttribute("vehiculo", vehiculoService.get(id));
        return "vehiculo/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") final Long id,
            @ModelAttribute("vehiculo") @Valid final VehiculoDTO vehiculoDTO,
            final BindingResult bindingResult, final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "vehiculo/edit";
        }
        vehiculoService.update(id, vehiculoDTO);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_SUCCESS, WebUtils.getMessage("vehiculo.update.success"));
        return "redirect:/vehiculos";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable(name = "id") final Long id,
            final RedirectAttributes redirectAttributes) {
        vehiculoService.delete(id);
        redirectAttributes.addFlashAttribute(WebUtils.MSG_INFO, WebUtils.getMessage("vehiculo.delete.success"));
        return "redirect:/vehiculos";
    }

}