package apppostgresymongod.app.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authorization.method.AuthorizeReturnObject;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class securityconfig {

    private final UserDetailsService userdetailservice;

    private final PasswordEncoder passwordenconder;

    @Autowired
    private gestorautenticacionexitosaautentincacion gestionautenticacion;

    @Autowired
    public securityconfig(UserDetailsService userdetailservice, PasswordEncoder passwordenconder) {
        this.userdetailservice = userdetailservice;
        this.passwordenconder = passwordenconder;
    }

    /*
    @Bean
    public SecurityFilterChain securityfiltechain(HttpSecurity http) throws Exception {
        http.
            csrf(csrf -> csrf.disable()).
            authorizeHttpRequests(autorizacion -> autorizacion.
            requestMatchers("/login", "/resources/**", "/estilos/**").
            permitAll().
            requestMatchers("/listaservicio", "/listadeprogramacion", "/listtrazabilidad").
            hasAnyRole("ingenieroproyecto", "liderdeproyectos").
            requestMatchers("/listadeempleados", "/listadeprogramacion").
            hasAnyRole("supervisor", "superadmin").
            requestMatchers("/navegaciongeneral").
            hasRole("liderdeproyectos").
            requestMatchers("/listadecentrocosto").
            hasRole("comercial").
            requestMatchers("/").
            hasRole("superadmin").
            anyRequest().authenticated()).
            formLogin(logi -> logi.
            loginPage("/login").
            successHandler(gestionautenticacion).
            permitAll()).
            logout(salida -> salida.
            logoutUrl("/logout")).
            exceptionHandling(excepsion -> excepsion.
            accessDeniedPage("/errores/403"));
        return http.build();
    }
     */

 /*
    @Bean
    public SecurityFilterChain securityfiltechain(HttpSecurity http) throws Exception {
        http.
            csrf(csrf -> csrf.disable()).
            authorizeHttpRequests(autorizacion -> autorizacion.
            requestMatchers("/login", "/resources/**", "/estilos/**").
            permitAll().
            requestMatchers("/listaservicio", "/listadeprogramacion", "/listtrazabilidad","/navegaciongeneral").
            hasAnyRole("ingenieroproyecto", "liderdeproyectos","supervisor", "superadmin","comercial").
            requestMatchers("/listaservicio", "/listadeprogramacion", "/listtrazabilidad","/listadeempleados", "/listadeprogramacion").
            hasAnyRole("supervisor", "superadmin").
            requestMatchers("/navegaciongeneral").
            hasRole("superadmin").
            requestMatchers("/navegaciongeneral").
            hasAnyRole("superadmin","supervisor").
            requestMatchers("/").
            hasRole("superadmin").
            requestMatchers("/listadecentrocosto").
            hasRole("liderdeproyectos").
            anyRequest().authenticated()).
            formLogin(logi -> logi.
            loginPage("/login").
            successHandler(gestionautenticacion).
            permitAll()).
            logout(salida -> salida.
            logoutUrl("/logout")).
            exceptionHandling(excepsion -> excepsion.
            accessDeniedPage("/errores/403"));
        return http.build();
    }
     */
    @Bean
    public SecurityFilterChain securityfiltechain(HttpSecurity http) throws Exception {
        http.
                csrf(csrf -> csrf.disable()).
                authorizeHttpRequests(autorizacion -> autorizacion.
                requestMatchers("/login", "/resources/**", "/estilos/**").
                permitAll().
                        //Ventana navegacion todos los roles
                requestMatchers("/navegaciongeneral").
                        hasAnyRole("comercial","ingenieroproyecto","liderdeproyectos","supervisor","superadmin","admin").
                        //ingenieroproyecto,liderproyecto,supervisor,admin -> actividades
                requestMatchers("/listtrazabilidad").
                        hasAnyRole("ingenieroproyecto","liderdeproyectos","supervisor","admin","superadmin").
                        //comercial,superadmin,admin -> ordencompra,clientes,servicio
                requestMatchers("/listadeordenesdecompra","/listadodecliente","/listaservicio").
                        hasAnyRole("comercial","admin","superadmin").
                        //supervisor,superadmin,admin -> programacion
                requestMatchers("/listadeprogramacion").
                        hasAnyRole("supervisor","superadmin","admin").
                        // superadmin,admin -> empleados, centrodecostos
                requestMatchers("/listadeempleados","/listadecentrocosto").
                        hasAnyRole("superadmin","admin").
                        //superadmin,admin -> ventana principal
                requestMatchers("/").
                hasRole("superadmin").
                anyRequest().authenticated()).
                formLogin(logi -> logi.
                loginPage("/login").
                successHandler(gestionautenticacion).
                permitAll()).
                logout(salida -> salida.
                logoutUrl("/logout")).
                exceptionHandling(excepsion -> excepsion.
                accessDeniedPage("/errores/403"));
        return http.build();
    }
}
