package com.feiraonline.model;

public class Loja {
	private String nomeEmpreendedor;
	private String documento;
	private String nomeLoja;
	private String categoria;
	private String whatsapp;
	private String cidade;
	private StatusMarca statusMarca;
	private Plano planoContratado;
	
	public Loja(String nomeEmpreendedor, String documento, String nomeLoja, String categoria, String whatsapp, String cidade, StatusMarca statusMarca, Plano planoContratado) {
		this.nomeEmpreendedor = nomeEmpreendedor;
		this.documento = documento;
		this.nomeLoja = nomeLoja;
		this.categoria = categoria;
		this.whatsapp = whatsapp;
		this.cidade = cidade;
		this.statusMarca = statusMarca;
		this.planoContratado = planoContratado;
	}
public String getNomeEmpreendedor() { return nomeEmpreendedor; }
public String getDocumento() { return documento; }
public String getNomeLoja() { return nomeLoja; }
public String getCategoria() { return categoria; }
public String getWhatsapp() { return whatsapp; }
public String getCidade() { return cidade; }
public StatusMarca getStatusMarca() { return statusMarca; }
public Plano getPlanoContratado() { return planoContratado; }
}
