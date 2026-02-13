package application.config;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import application.service.CustomUserDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

  @Override
  protected void configure(HttpSecurity http) throws Exception {
    http
      .authorizeRequests()
      .antMatchers("/profile").authenticated()
      .antMatchers("/updateUsername").authenticated()
      .antMatchers("/updateEmail").authenticated()
      .antMatchers("/updatePassword").authenticated()
      .antMatchers("/profile/review/delete/**").authenticated()
      .antMatchers("/profile/review/edit/**").authenticated()
      .antMatchers("/profile/review/update/**").authenticated()
      .antMatchers("/profile/rating/add").authenticated()
      .antMatchers("/profile/rating/delete").authenticated()
      .antMatchers("/profile/rating/edit/**").authenticated()
      .antMatchers("/profile/rating/update/**").authenticated()
      .antMatchers("/admin").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/movie/delete/").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/movie/addmovie").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/movie/createmovie").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/movie/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/user/edit/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/user/delete/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/user/update/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/review/edit/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/review/delete/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/review/update/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/rating/delete/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/rating/update/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/rating/edit/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/actor/delete/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/actor/create/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/actor/addactor/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/actor/update/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/actor/edit/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/genre/create/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/genre/addgenre/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/genre/delete/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/genre/update/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/admin/genre/edit/**").access("hasRole('ROLE_ADMIN')")
      .antMatchers("/register").not().authenticated()
      .anyRequest().permitAll()
      .and()
      .formLogin()
      .loginPage("/loginuser")
      .defaultSuccessUrl("/")
      .permitAll()
      .and()
      .logout()
      .disable()
      .exceptionHandling()
      .accessDeniedHandler((request, response, accessDeniedException) -> {
          String requestURI = request.getRequestURI();
          if (requestURI.equals("/register")) {
            response.sendRedirect("/profile");
          } else if (requestURI.startsWith("/admin")) {
            response.sendRedirect("/");
          } else {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Nincs megfelelő jogosultság!");
          }
        });
  }

  @Autowired
  protected void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {}

  @Bean
  public BCryptPasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public UserDetailsService userDetailsService() {
    return new CustomUserDetailsService();
  }

}