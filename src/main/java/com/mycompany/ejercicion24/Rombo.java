/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicion24;
public class Rombo {
    int altura;
    int lado;
    public Rombo(int lado, int altura){
    this.altura = altura;
    this.lado = lado;
    }
    double calcularPerimetro() {
        return lado * 4;
    }
    double calcularArea() {
        return lado * altura;
    }
}
