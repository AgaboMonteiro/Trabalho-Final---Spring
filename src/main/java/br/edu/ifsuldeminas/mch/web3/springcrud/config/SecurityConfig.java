
package br.edu.ifsuldeminas.mch.web3.springcrud.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();//Criptografa as senhas
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/users", "/users/form","/users/save","/css/**", "/js/**", "/images/**").permitAll()//Permite acessar a página de login sem autenticação
                .anyRequest().authenticated()//	Exige login para as demais páginas
            )
            .formLogin(form -> form
                .loginPage("/login")//Define a página personalizada de login
                .usernameParameter("email")//Utiliza o e-mail como usuário
                .passwordParameter("password")
                .defaultSuccessUrl("/", true)//Redireciona para a página inicial após login
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")//Redireciona para o login após sair
                .permitAll()
            );

        return http.build();
    }
}
