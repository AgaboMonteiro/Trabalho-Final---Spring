package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Equipment;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Repair;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.EquipmentRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.RepairRepository;
import jakarta.validation.Valid;

@Controller
public class EquipmentController {

	@Autowired //permite que o Spring encontre, crie e disponibilize um objeto para você, sem precisar instanciá-lo manualmente com new
	private EquipmentRepository equipmentRepo;
	
	@Autowired
	private RepairRepository repairRepo;//add para poder apresentar erro de delete
	
	@GetMapping ("/equipments")
	public String listEquipments(Model model) {
		List<Equipment> equipments = equipmentRepo.findAll();
		model.addAttribute("equipamentosList",equipments); // lista q a gente definiu que fica definida para a pagina que a gente definiu
		
		return "equipamentos"; //ja é um redirecionamento, requetdes para uma pagina tamplate para uma pagina users só o nome do tamplate faz um foward
	}
	
	@GetMapping("/equipments/form")
	public String equipmentForm (@ModelAttribute("equipamento") //pega requisição, converter requisição, criar, dar o set, o spring faz pra gente
							Equipment equipment) {
		
		return "equipment_form";
	}
	
	@PostMapping("/equipments/save")
	public String equipmentSave(@Valid 
							    @ModelAttribute("equipamento") 
								Equipment equipment, 
								BindingResult bindingResult) {
		
		if (bindingResult.hasErrors()) {
			return "equipment_form"; // retorna o erro para a pagina de formulario forward
		}
		
		equipmentRepo.save(equipment);
		
		return "redirect:/equipments"; 
	}
	
	@GetMapping("/equipments/update/{id}")//parametro, variavel de caminho
	public String equipmentUpdate(@PathVariable("id") 
							    Integer id,
							    Model model) {
		
		Optional<Equipment> equipmentOpt = equipmentRepo.findById(id); //optinal nunca retorna um null pointer isPresente retorna true or false
		
		Equipment equipment = null;
		
		if (equipmentOpt.isPresent()) {
			equipment = equipmentOpt.get();
		} else {
			throw new IllegalArgumentException("Id de equipamento inválido."); //dificl acontecer, pode acontecer se alguem deleta e outra pessoa tentar acessar
		}
		
		// agora é seguro acessar
		
		model.addAttribute("equipamento",equipment);
		
		return "equipment_form";
	}
	
	@GetMapping("/equipments/delete/{id}")
	public String equipmentDelete(@PathVariable("id") 
							 Integer id,
							 RedirectAttributes redirectAttributes) { //add para apresentar msg de erro
		
		
		
		
		
		Optional<Equipment> equipmentOpt = equipmentRepo.findById(id); //optinal nunca retorna um null pointer isPresente retorna true or false
		
		Equipment equipment = null;
		
		if (equipmentOpt.isPresent()) {
			equipment = equipmentOpt.get();
		} else {
			throw new IllegalArgumentException("Id de equipamento inválido."); //dificl acontecer, pode acontecer se alguem deleta e outra pessoa tentar deletar
		}
		
		//msg n é possivel  deletar
		List<Repair> repairs = repairRepo.findAll();

	    boolean possuiReparos = repairs.stream()
	            .anyMatch(repair -> repair.getEquipment() != null
	                    && repair.getEquipment().getId().equals(id));

	    if (possuiReparos) {
	        redirectAttributes.addFlashAttribute(
	                "erro",
	                "Não é possível excluir este equipamento, pois existem reparos vinculados a ele."
	        );

	        return "redirect:/equipments";
	    }
	  //msg n é possivel  deletar
		
		equipmentRepo.delete(equipment);
		
		return "redirect:/equipments";
		
	}

	
	
	
}
