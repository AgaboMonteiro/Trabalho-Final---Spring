package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AddressRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.service.UserService;
import jakarta.validation.Valid;

@Controller
public class UserController {
	// validação acionado a partir do controlador para evitar ser acionado no server
	//entidade, controlador html para validação
	//spring validation cuida do input dos dados
	//ja to validando no html, eu preciso deixar no backend? sim, nesse caso a redundancia faz parte da boa pratica de segurança, front pode ser burlado e back ser acessado
	//Fail Fast: se há problema, é necessário falhar rápido, pratica boa de encapsulamento e garantia de consistencia
	//validação vai ser a primeira coisa executado no controlador
	
	@Autowired //Spring incrementa e me da via injençao de dependencia
	private UserRepository userRepo;
	
	@Autowired
	private AddressRepository addressRepositoy;//add para endereço
	
	@Autowired
	private UserService userService;//add para login
	
	//colocar pagina de home
	
	@GetMapping ("/users")
	public String listUsers(Model model) {
		List<User> users = userRepo.findAll();
		model.addAttribute("usuariosList",users); // lista q a gente definiu que fica definida para a pagina que a gente definiu
		
		return "usuarios"; //ja é um redirecionamento, requetdes para uma pagina tamplate para uma pagina users só o nome do tamplate faz um foward
	}
		
	@GetMapping("/users/form")
	public String userForm (@ModelAttribute("usuario") //pega requisição, converter requisição, criar, dar o set, o spring faz pra gente
							User user) {
		
		return "user_form";
	}
	
	@PostMapping("/users/save")//validar o usuario
	public String userSave(@Valid //ele vai rodas as infomações colocadas na classe user //caso erro colocar 
						   @ModelAttribute("usuario") //anotações
							User user, 
							BindingResult bindingResult) {//add para valição // BindingResult vai como uma EXPRESSÃO no USER_FORM THYMELEAF 
		
		if (bindingResult.hasErrors()) {
			return "user_form"; // retorna o erro para a pagina de formulario forward
		}
		
		
		addressRepositoy.save(user.getAddress());//add para endereço
		userService.salvar(user);//mudei para login
		
		return "redirect:/users"; 
	}
	
	@GetMapping("/users/update/{id}")//parametro, variavel de caminho
	public String userUpdate(@PathVariable("id") 
							 Integer id,
							 Model model) {
		
		Optional<User> userOpt = userRepo.findById(id); //optinal nunca retorna um null pointer isPresente retorna true or false
		
		User user = null;
		
		if (userOpt.isPresent()) {
			user = userOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usário inválido."); //dificl acontecer, pode acontecer se alguem deleta e outra pessoa tentar acessar
		}
		
		// agora é seguro acessar
		
		model.addAttribute("usuario",user);
		
		return "user_form";
	}
	
	@GetMapping("/users/delete/{id}")
	public String userDelete(@PathVariable("id") 
							 Integer id) {
		
		Optional<User> userOpt = userRepo.findById(id); //optinal nunca retorna um null pointer isPresente retorna true or false
		
		User user = null;
		
		if (userOpt.isPresent()) {
			user = userOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usário inválido."); //dificl acontecer, pode acontecer se alguem deleta e outra pessoa tentar deletar
		}
		
		userRepo.delete(user);
		
		return "redirect:/users";
		
	}

}
