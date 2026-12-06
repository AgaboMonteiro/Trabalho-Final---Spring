package br.edu.ifsuldeminas.mch.web3.springcrud.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Address;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AddressRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
import jakarta.transaction.Transactional;

@Component
@Transactional
public class DataBaseInitializer implements CommandLineRunner {
	
	@Autowired //insere uma instancia valida, o spring implmenta cria e disponibiliza a instancia dentro da classe 
	private UserRepository userRepository;
	
	@Autowired
	private AddressRepository adressRepository;
	
	@Override
	public void run(String... args) throws Exception {
		// Criando os objetos
		User emerson = new User();
		emerson.setName("Emerson Assis de Carvalho");
		emerson.setGender("M");
		emerson.setEmail("assisemerson@gmail.com");
		
		User luiza = new User();
		luiza.setName("Luiza Oliveira Carvalho");
		luiza.setGender("F");
		luiza.setEmail("lu@gmail.com");
		
		User elenice = new User();
		elenice.setName("Elenice Silva");
		elenice.setGender("F");
		elenice.setEmail("le@gmail.com");
		
		Address addEmerson = new Address();
		addEmerson.setPlace("Rua do Emerson");
		addEmerson.setNumber(1);
		addEmerson.setCity("Alfenas");
		addEmerson.setZipCode(37130000);
		
		Address addLuiza = new Address();
		addLuiza.setPlace("Rua da Luiza");
		addLuiza.setNumber(2);
		addLuiza.setCity("Machado");
		addLuiza.setZipCode(37130000);
		
		Address addElenice = new Address();
		addElenice.setPlace("Rua da Elenice");
		addElenice.setNumber(3);
		addElenice.setCity("Poço Fundo");
		addElenice.setZipCode(37130000);
		
		adressRepository.save(addEmerson);
		adressRepository.save(addLuiza);
		adressRepository.save(addElenice);
		adressRepository.flush();
		
		// Inserir dados no banco de dados
		emerson.setAddress(addEmerson);
		userRepository.save(emerson);
		
		luiza.setAddress(addLuiza);
		userRepository.save(luiza);
		
		elenice.setAddress(addElenice);
		userRepository.save(elenice);
		
		userRepository.flush();
		
		
		for (User user : userRepository.findAll()) {
			System.out.println(
					user.getName() + 
					"Email: " + user.getEmail() +
					"Rua: " + user.getAddress().getPlace()				
					);
		}
	}
}
