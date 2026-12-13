package com.feiraonline.service;
import com.feiraonline.model.Loja;

public class CalculadoraVendaService {
	public static void processarVenda(Loja loja, double valorVenda) {
		double taxaComissao = loja.getPlanoContratado().getPercentualComissao();
		double valorfeiraonline = valorVenda * taxaComissao;
		double valorVendedor = valorVenda - valorfeiraonline;
		
		System.out.println("--- RESUMO DA VENDA (" + loja.getNomeLoja() + ") ---");
		System.out.println("Plano: " + loja.getPlanoContratado());
		System.out.println("Valor total: R$ " + String.format("%.2f", valorVenda));
		System.out.println("Taxa feiraonline (" + (taxaComissao * 100) + "%): R$ " + String.format("%.2f", valorfeiraonline));
		System.out.println("Repasse Empreendedor: R$ " + String.format("%.2f", valorVendedor));
		System.out.println("-----------------------------------");
		
	}

}
