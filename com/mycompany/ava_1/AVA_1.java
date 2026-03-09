/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ava_1;

/**
 *
 * @author alefp
 */
public class AVA_1 {

    public static void main(String[] args) {
        
 Automovel opala=new Automovel();
       Automovel fusca=new Automovel();
       Automovel brasilia=new Automovel();
        // Criação de objetos da classe Motocicleta
       Motocicleta honda=new Motocicleta();
       Motocicleta yamaha=new Motocicleta();
       Motocicleta kawasaki=new Motocicleta();
       
      // atributos do objeto opala
       opala.setMassa(2000);
       opala.setCor("Azul");
       opala.setPorta(4);
       System.out.println("Opala");
       System.out.println("Massa="+opala.getMassa());
       System.out.println("Cor="+opala.getCor());
       System.out.println("Porta="+opala.getPorta());
       
       // atributos do objeto fusca
       fusca.setMassa(3000);
       fusca.setCor("Vermelho");
       fusca.setPorta(4);
       System.out.println("Fusca");
       System.out.println("Massa="+fusca.getMassa());
       System.out.println("Cor="+fusca.getCor());
       System.out.println("Porta="+fusca.getPorta());
       
       // atributos do objeto brasilia
       brasilia.setMassa(2500);
       brasilia.setCor("Amarelo");
       brasilia.setPorta(2);
       System.out.println("Brasilia");
       System.out.println("Massa="+brasilia.getMassa());
       System.out.println("Cor="+brasilia.getCor());
       System.out.println("Porta="+brasilia.getPorta());
       
       // atributos do objeto honda
       honda.setMassa(120);
       honda.setCor("Preta");
       honda.setRoda(2);
       System.out.println("Honda");
       System.out.println("Massa="+honda.getMassa());
       System.out.println("Cor="+honda.getCor());
       System.out.println("Roda="+honda.getRoda());
       System.out.println("\n");
       //atributos do objeto yamaha
       yamaha.setMassa(150);
       yamaha.setCor("Azul Marinho");
       yamaha.setRoda(2);
       System.out.println("Yahama");
       System.out.println("Massa="+yamaha.getMassa());
       System.out.println("Cor="+yamaha.getCor());
       System.out.println("Roda="+yamaha.getRoda());
       System.out.println("\n");
       //atributos do objeto kawasaki
       kawasaki.setMassa(110);
       kawasaki.setCor("Verde");
       kawasaki.setRoda(2);
       System.out.println("Kawasaki");
       System.out.println("Massa="+kawasaki.getMassa());
       System.out.println("Cor="+kawasaki.getCor());
       System.out.println("Roda="+kawasaki.getRoda());
       System.out.println("\n");
    }
}
