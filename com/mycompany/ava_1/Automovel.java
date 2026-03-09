/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ava_1;

/**
 *
 * @aunthor alefp
 */
public class Automovel extends Veiculo
{
    private int porta; // Atributo privado que representa a quantidade de portas do automóvel
    public int getPorta()
    
    {
        
        return (porta); // Método público que retorna a quantidade de portas
    }
    
    public void setPorta(int porta)
    {
        this.porta=porta; //"this" indica que o valor está sendo atribuído ao atributo da classe Automovel
    }
    
    
}
