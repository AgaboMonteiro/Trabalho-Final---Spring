
package br.edu.ifsuldeminas.mch.web3.springcrud.service;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void salvar(User user) {

        if (user.getPassword() == null || user.getPassword().isBlank()) {

            if (user.getId() != null) {
                Optional<User> userOpt = userRepo.findById(user.getId());

                if (userOpt.isPresent()) {
                    user.setPassword(userOpt.get().getPassword());
                }
            }

        } else {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        userRepo.save(user);
    }
}
