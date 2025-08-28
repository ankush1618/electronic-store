package com.anku.electronic.store.config;


import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


//We can define beans in this Project configuration
//These beans can be Autowired

@Configuration
public class ProjectConfiguration {

    @Bean
    public ModelMapper mapper(){
        return new ModelMapper();
    }



}
