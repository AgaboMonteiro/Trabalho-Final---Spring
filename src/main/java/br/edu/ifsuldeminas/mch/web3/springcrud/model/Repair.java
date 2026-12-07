package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="reparos")
public class Repair {
	
	@Id//ja tem automaticamente a validação mas n aparece ao usuario 
	@GeneratedValue(strategy = GenerationType.AUTO)//ele cria um sequence, um id novo
	private Integer id;
	
	@NotBlank(message ="Descrição do reparo não pode ser vazio.")
	private String description;
	
	@NotNull(message = "Data do reparo não pode ser vazio.")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate requestDate;
	
	@NotBlank(message ="Status do reparo não pode ser vazio.")
	private String status;
    
	//sem valid O problema era a validação em cascata causada pelo @Valid na associação entre Repair e Equipment.
	@ManyToOne //vários reparos podem pertencer ao mesmo equipamento
	@JoinColumn(name = "equipment_id") //define o nome da coluna que armazenará a chave estrangeira na tabela reparos
	//sem definir o nome o Hibernate pode criar automaticamente uma coluna de chave estrangeira, utilizando um nome padrão
	private Equipment equipment;
	
	public Repair() {
	}
	
	public Repair(Integer id) {
	    setId(id);
	    setDescription("");
	    setStatus("");
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(LocalDate requestDate) {
		this.requestDate = requestDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Equipment getEquipment() {
		return equipment;
	}

	public void setEquipment(Equipment equipment) {
		this.equipment = equipment;
	}
	
	

}
