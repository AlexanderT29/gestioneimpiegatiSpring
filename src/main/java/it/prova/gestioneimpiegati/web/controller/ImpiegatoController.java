package it.prova.gestioneimpiegati.web.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.prova.gestioneimpiegati.model.Impiegato;
import it.prova.gestioneimpiegati.service.ImpiegatoService;

@Controller
@RequestMapping(value = "/impiegato")
public class ImpiegatoController {

	@Autowired
	private ImpiegatoService impiegatoService;

	@GetMapping
	public ModelAndView listAll() {
		ModelAndView mv = new ModelAndView();
		List<Impiegato> results = impiegatoService.listAllElements();
		mv.addObject("impiegato_list_attribute", results);
		mv.setViewName("impiegato/list");
		return mv;
	}

	@GetMapping("/search")
	public String search() {
		return "impiegato/search";
	}

	@PostMapping("/list")
	public String listByExample(Impiegato example, ModelMap model) {
		List<Impiegato> results = impiegatoService.findByExample(example);
		model.addAttribute("impiegato_list_attribute", results);
		return "impiegato/list";
	}

	@GetMapping("/insert")
	public String create(Model model) {
		model.addAttribute("insert_impiegato_attr", new Impiegato());
		return "impiegato/insert";
	}

	@GetMapping("/edit/{idImpiegato}")
	public String prepareEdit(@PathVariable("idImpiegato") Long id, Model model) {
		Impiegato impiegatoDaModificare = impiegatoService.caricaSingoloElemento(id);
		model.addAttribute("insert_impiegato_attr", impiegatoDaModificare);
		return "impiegato/update";
	}

	@PostMapping("/executeEdit")
	public String executeEdit(@ModelAttribute("insert_impiegato_attr") Impiegato impiegato, BindingResult result, RedirectAttributes redirectAttrs) {
		if (result.hasErrors())
			return "impiegato/update";

		impiegatoService.aggiorna(impiegato);

		redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");

		return "redirect:/impiegato";
	}

	@PostMapping("/save")
	public String save(@Valid @ModelAttribute("insert_impiegato_attr") Impiegato impiegato, BindingResult result,
			RedirectAttributes redirectAttrs) {

		if (result.hasErrors())
			return "impiegato/insert";

		impiegatoService.inserisciNuovo(impiegato);

		redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");
		return "redirect:/impiegato";
	}

	@GetMapping("/show/{idImpiegato}")
	public String show(@PathVariable(required = true) Long idImpiegato, Model model) {
		model.addAttribute("show_impiegato_attr", impiegatoService.caricaSingoloElemento(idImpiegato));
		return "impiegato/show";
	}

	@GetMapping("/delete/{idImpiegato}")
	public String rimuovi(@PathVariable(required = true) Long idImpiegato,
						  RedirectAttributes redirectAttrs){


		impiegatoService.rimuovi(idImpiegato);

		redirectAttrs.addFlashAttribute("successMessage", "Operazione eseguita correttamente");

		return "redirect:/impiegato";
	}

}
