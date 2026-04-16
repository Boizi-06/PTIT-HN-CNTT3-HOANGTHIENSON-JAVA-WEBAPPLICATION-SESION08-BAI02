package ss08.javaweb.it210_ss08_02.config;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.templateresolver.AbstractConfigurableTemplateResolver;

@Configurable
@EnableWebMvc
@ComponentScan(basePackages = "ss08.javaweb.it210_ss08_02")
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public AbstractConfigurableTemplateResolver SpringRecourseTemplateResolver(){
        SpringResourceTemplateResolver templateResolver= new SpringResourceTemplateResolver();
        templateResolver.setPrefix("/VEB-INF/views/");
        templateResolver.setSuffix(".html");
        templateResolver.setTemplateMode("HTML5");
        templateResolver.setCharacterEncoding("UTF-8");
        return templateResolver;
    }
}