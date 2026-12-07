package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name="equipamentos")
public class Equipment {
	
	@Id//ja tem automaticamente a validação mas n aparece ao usuario 
	@GeneratedValue(strategy = GenerationType.AUTO)//ele cria um sequence, um id novo
	private Integer id;
	
	@NotBlank(message ="Nome do equipamento não pode ser vazio.")
	private String name;
	
	@NotBlank(message ="Marca do equipamento não pode ser vazio.")
	private String brand;
	
	@NotBlank(message ="Patrimonio do equipamento não pode ser vazio.")
	private String assetNumber;
	
	@NotBlank(message ="Local do equipamento não pode ser vazio.")
	private String location;
	
	@OneToMany(mappedBy = "equipment") //possui varios reparos
	private List<Repair> repairs = new ArrayList<>();
	
	public Equipment() {
	}
	
	public Equipment(Integer id) {
		setId(id);
		setName("");
		setBrand("");
		setAssetNumber("");
		setLocation("");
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

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getAssetNumber() {
		return assetNumber;
	}

	public void setAssetNumber(String assetNumber) {
		this.assetNumber = assetNumber;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
	
	public List<Repair> getRepairs() {
	    return repairs;
	}

	public void setRepairs(List<Repair> repairs) {
	    this.repairs = repairs;
	}
	
	
}
