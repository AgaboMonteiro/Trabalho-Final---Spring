package br.edu.ifsuldeminas.mch.web3.springcrud.model;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

//import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity //aqui q coloca as anotações do spring validation, por enquanto está indicando e não fazendo
@Table(name = "usuarios")
public class User {
	
	@Id//ja tem automaticamente a validação mas n aparece ao usuario 
	@GeneratedValue(strategy = GenerationType.AUTO)//ele cria um sequence, um id novo
	private Integer id;
	
	@NotBlank(message ="Nome de usuário não pode ser vazio.")
	private String name;
	
	@NotBlank(message ="Genero do usuário não pode ser vazio.")
	//@Length(min = 1, max = 1, message = "Gênero deve ter apenas um caracter.")
	@Pattern (regexp = "M|F$", message = "Gênero aceita apenas 'M' ou 'F'")
	private String gender;
	
	@NotBlank(message ="Email não pode ser vazio.")
	@Email(message = "E-mail inválido.")
	private String email;
	
	@Valid // a patir daqui trata as validações
	@OneToOne(optional = false)//se fosse one to many usaria lista
	private Address address;
	
	
	//para login
	//@NotBlank(message = "Senha não pode ser vazia.")
	private String password;
	
	public User() {
		setId(0);
	}
	
	public User(Integer id) {
		setId(id);
		setName("");
		setGender("");
		setEmail("");
		setPassword("");
	}
	//O Hibernate deverá adicionar a coluna password automaticamente à tabela usuarios.
	
	public Address getAddress() {
		return address;
	}
	
	public void setAddress(Address address) {
		this.address = address;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPassword() {
	    return password;
	}

	public void setPassword(String password) {
	    this.password = password;
	}
}
