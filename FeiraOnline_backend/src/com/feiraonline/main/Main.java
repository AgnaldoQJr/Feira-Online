package com.feiraonline.main;
import com.feiraonline.model.Loja;
import com.feiraonline.model.Plano;
import com.feiraonline.model.StatusMarca;
import com.feiraonline.service.CalculadoraVendaService;

public class Main {
	public static void main(String[] args) {
		Loja boutique = new Loja(
				"Karla ",
				"12.345.678/0001-90",
				"Karla Boutique",
				"Moda feminina",
				"(31) 996387642",
				"Belo Horizonte",
				StatusMarca.REGISTRADA_INPI, 
				Plano.PROFISSIONAL );
		CalculadoraVendaService.processarVenda(boutique, 100.00); }
				
	}


