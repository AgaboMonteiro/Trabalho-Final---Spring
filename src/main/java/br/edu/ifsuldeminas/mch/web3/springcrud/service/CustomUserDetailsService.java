package br.edu.ifsuldeminas.mch.web3.springcrud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
//anotação que indica que uma classe contém regras de negócio ou lógica de serviço.
@Service
public class CustomUserDetailsService implements UserDetailsService { //Interface utilizada pelo Spring Security para buscar usuários

    @Autowired
    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String email) //Recebe o e-mail informado no login
            throws UsernameNotFoundException {

        User user = userRepo.findByEmail(email)//Pesquisa o usuário no MySQL
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuário não encontrado: " + email));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())//Recupera a senha armazenada
                .roles("USER")//Define o perfil básico do usuário
                .build();//Monta o objeto de autenticação
    }
}