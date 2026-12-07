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

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Equipment;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Repair;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.EquipmentRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.RepairRepository;
import jakarta.validation.Valid;

@Controller
public class RepairController {
	
	@Autowired //Spring incrementa e me da via injençao de dependencia
	private RepairRepository repairRepo;
	
	@Autowired
	private EquipmentRepository equipmentRepo;//add para endereço
	
	@GetMapping ("/repairs")
	public String listRepairs(Model model) {
		List<Repair> repairs = repairRepo.findAll();
		model.addAttribute("reparosList",repairs); // lista q a gente definiu que fica definida para a pagina que a gente definiu
		
		return "reparos"; //ja é um redirecionamento, requetdes para uma pagina tamplate para uma pagina users só o nome do tamplate faz um foward
	}

	@GetMapping("/repairs/form")
	public String repairForm (@ModelAttribute("reparo") //pega requisição, converter requisição, criar, dar o set, o spring faz pra gente
							Repair repair,
							Model model) { //model usado para transportar informações do Controller até a página HTML
		
		model.addAttribute("equipamentosList", equipmentRepo.findAll());//enviar a lista de equipamentos do Controller para o HTML
		
		return "repair_form";
	}
	

	@PostMapping("/repairs/save")//validar o usuario
	public String repairSave(@Valid //ele vai rodas as infomações colocadas na classe user //caso erro colocar 
						   @ModelAttribute("reparo") //anotações
							Repair repair, 
							BindingResult bindingResult,
							Model model) {//add para valição // BindingResult vai como uma EXPRESSÃO no USER_FORM THYMELEAF 
		
	    System.out.println("ENTROU NO MÉTODO REPAIR SAVE");
	    
	    //validação equipamento
	    if (repair.getEquipment() == null ||
	        repair.getEquipment().getId() == null) {

	        model.addAttribute("equipamentosList", equipmentRepo.findAll());
	        model.addAttribute("erroEquipamento", "Selecione um equipamento.");
	        return "repair_form";
	    }
	    
		if (bindingResult.hasErrors()) {
			model.addAttribute("equipamentosList", equipmentRepo.findAll());
			return "repair_form"; // retorna o erro para a pagina de formulario forward
		}
		
	    Equipment equipment = equipmentRepo.findById(repair.getEquipment().getId())
	            .orElseThrow(() -> new IllegalArgumentException("Equipamento inválido."));

	    repair.setEquipment(equipment);
	    
		repairRepo.save(repair);
		
	    System.out.println("REPARO SALVO COM SUCESSO");
		
		return "redirect:/repairs"; 
	}
	
	@GetMapping("/repairs/update/{id}")//parametro, variavel de caminho
	public String repairUpdate(@PathVariable("id") 
							 Integer id,
							 Model model) {
		
		Optional<Repair> repairOpt = repairRepo.findById(id); //optinal nunca retorna um null pointer isPresente retorna true or false
		
		Repair repair = null;
		
		if (repairOpt.isPresent()) {
			repair = repairOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usário inválido."); //dificl acontecer, pode acontecer se alguem deleta e outra pessoa tentar acessar
		}
		
		// agora é seguro acessar
		
		model.addAttribute("reparo",repair);
		model.addAttribute("equipamentosList", equipmentRepo.findAll());
		
		return "repair_form";
	}
	
	@GetMapping("/repairs/delete/{id}")
	public String repairDelete(@PathVariable("id") 
							 Integer id) {
		
		Optional<Repair> repairOpt = repairRepo.findById(id); //optinal nunca retorna um null pointer isPresente retorna true or false
		
		Repair repair = null;
		
		if (repairOpt.isPresent()) {
			repair = repairOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usário inválido."); //dificl acontecer, pode acontecer se alguem deleta e outra pessoa tentar deletar
		}
		
		repairRepo.delete(repair);
		
		return "redirect:/repairs";
		
	}
	
	
}
