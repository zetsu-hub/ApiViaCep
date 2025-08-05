package com.emanuel.ApiProcurandoCep;

import com.emanuel.ApiProcurandoCep.Models.Menu;
import com.emanuel.ApiProcurandoCep.Models.ObterDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiProcurandoCepApplication implements CommandLineRunner {

	public static void main(String[] args)  {
		SpringApplication.run(ApiProcurandoCepApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Menu o = new Menu();

		o.menu();

	}
}
