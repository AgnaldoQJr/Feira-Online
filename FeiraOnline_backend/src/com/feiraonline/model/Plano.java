package com.feiraonline.model;

public enum Plano {
	BASICO(49.90, 0.10),
	PROFISSIONAL(99.90, 0.07),
	PREMIUM(199.90, 0.05);
	
	private final double valorMensal;
	private final double percentualComissao;
	Plano(double valorMensal, double percentualComissao) {
		this.valorMensal = valorMensal;
		this.percentualComissao = percentualComissao; }

public double getValorMensal() { return valorMensal; }
public double getPercentualComissao() { return percentualComissao; }
}



