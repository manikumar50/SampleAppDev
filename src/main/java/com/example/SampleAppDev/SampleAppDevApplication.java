package com.example.SampleAppDev;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication // @Configuration + @ComponentScan + @EnableAutoConfiguration
public class SampleAppDevApplication
{
	public static void main(String[] args)
	{
		SpringApplication.run(SampleAppDevApplication.class, args);
	}
}