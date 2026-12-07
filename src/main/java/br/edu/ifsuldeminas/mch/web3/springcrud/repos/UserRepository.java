package br.edu.ifsuldeminas.mch.web3.springcrud.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> { 
	
	Optional<User> findByEmail(String email); //método permite pesquisar um usuário pelo e-mail, sem precisar escrever uma consulta SQL, add pra login

}
