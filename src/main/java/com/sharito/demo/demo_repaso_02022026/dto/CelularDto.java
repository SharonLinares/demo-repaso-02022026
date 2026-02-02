package com.sharito.demo.demo_repaso_02022026.dto;

public class CelularDto {

	private String marca;
	private String modelo;
	private String memoria;
	private String almacenamiento;
	private String pantalla;
	private String color;

	public CelularDto() {
		super();
	}

	public CelularDto(String marca, String modelo, String memoria, String almacenamiento, String pantalla,
			String color) {
		super();
		this.marca = marca;
		this.modelo = modelo;
		this.memoria = memoria;
		this.almacenamiento = almacenamiento;
		this.pantalla = pantalla;
		this.color = color;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMemoria() {
		return memoria;
	}

	public void setMemoria(String memoria) {
		this.memoria = memoria;
	}

	public String getAlmacenamiento() {
		return almacenamiento;
	}

	public void setAlmacenamiento(String almacenamiento) {
		this.almacenamiento = almacenamiento;
	}

	public String getPantalla() {
		return pantalla;
	}

	public void setPantalla(String pantalla) {
		this.pantalla = pantalla;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

}
