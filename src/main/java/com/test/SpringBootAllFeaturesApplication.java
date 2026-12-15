package com.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.test.scopeCheck.Products;

@SpringBootApplication
@EnableCaching
@EnableAsync
@EnableScheduling
public class SpringBootAllFeaturesApplication {
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SpringBootAllFeaturesApplication.class, args);
		Products bean1 = context.getBean(Products.class);
		System.out.println("Bean1:" + bean1);
		Products bean2 = context.getBean(Products.class);
		System.out.println("Bean2:" + bean2);
		System.out.println("Comparision:" + (bean1 == bean2));
	}
}
