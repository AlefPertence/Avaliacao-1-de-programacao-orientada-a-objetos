/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ava_1;

/**
 *
 * @author alefp
 */
public class Veiculo
{
    // Atributos privados da classe
    // Representam características do veículo
    private int massa;
    private String cor;
    
    Veiculo(int massa, String cor)
    {
        this.massa=massa; // Atribui o valor recebido ao atributo massa
        this.cor=cor; // Atribui o valor recebido ao atributo cor
    }
     // Permite criar um objeto Veiculo sem definir valores iniciais
    Veiculo()
    {
        
    }
     // Método que altera a cor do veículo
    void setCor(String cor)
    {
        this.cor=cor;
    }
    
    // Método que altera a massa do veículo
    void setMassa(int massa)
    {
        this.massa=massa;
    }
    
    // Método que retorna a massa do veículo
    int getMassa()
    {
        return(massa);
        
    }
    
    // Método que retorna a cor do veículo
    String getCor()
    
    {
        return(cor);
    }
}

