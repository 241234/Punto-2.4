/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicion24;

public class Trapecio {
    int baseMayor;
    int baseMenor;
    int altura;
    double ladoOblicuoUno;
    double LadoOblicuoDos;
    
    public Trapecio(int baseMayor, int baseMenor, int altura, double ladoOblicuoUno, double LadoOblicuoDos) {
        this.baseMayor = baseMayor;
        this.baseMenor = baseMenor;
        this.ladoOblicuoUno = ladoOblicuoUno;
        this.LadoOblicuoDos = LadoOblicuoDos;
        this.altura = altura;
    }
    
    double calcularArea(){
        return ((baseMayor + baseMenor) * altura) / 2;
    }
    double calcularPerimetro(){
        return baseMayor + baseMenor + ladoOblicuoUno + LadoOblicuoDos;
    }
    
}
