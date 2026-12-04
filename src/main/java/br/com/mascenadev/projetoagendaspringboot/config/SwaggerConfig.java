package br.com.mascenadev.projetoagendaspringboot.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Value("${projeto-agenda-spring-boot.api.version}")
    private String apiVersion;

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Agenda API")
                .version(apiVersion)
                .description("""
                        API REST para gerenciamento de usuários e contatos, com:
                        - Cadastro, consulta, atualização e exclusão de usuários e contatos
                        - Listagem paginada e busca dinâmica de contatos
                        - Migrations versionadas com Flyway e validação de schema com Hibernate no PostgreSQL 16
                        - Validação de requisições com Bean Validation e respostas padronizadas via GlobalExceptionHandler
                        
                        Desenvolvida com Java 21 e Spring Boot 4.2.0 seguindo o padrão RESTful.
                        """)
                .contact(new Contact()
                        .name("Gilberto | Dev")
                        .email("gilbertomascena@gmail.com")
                        .url("https://github.com/Gilberto-Mascena"))
                .license(apiLicense()));
    }

    private License apiLicense() {
        return new License()
                .name("MIT License")
                .url("https://github.com/Gilberto-Mascena/projeto-agenda-spring-boot/blob/main/LICENSE.md");
    }
}