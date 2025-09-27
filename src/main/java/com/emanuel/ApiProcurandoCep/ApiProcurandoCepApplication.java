package com.emanuel.ApiProcurandoCep;

import com.emanuel.ApiProcurandoCep.Menu.Menu;
import com.emanuel.ApiProcurandoCep.Repository.CepRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiProcurandoCepApplication implements CommandLineRunner {

	@Autowired
	private CepRepository repositorio;


	public static void main(String[] args)  {
		SpringApplication.run(ApiProcurandoCepApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Menu menu = new Menu(repositorio);
		System.out.println("\n");
		menu.menu();
	}
}
