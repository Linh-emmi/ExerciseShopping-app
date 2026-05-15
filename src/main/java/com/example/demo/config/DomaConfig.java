package com.example.demo.config;

import org.seasar.doma.boot.autoconfigure.DomaAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(DomaAutoConfiguration.class)
public class DomaConfig {
}