/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.protect;

/**
 *
 * @author keity
 */
public class Protect {

    public static void main(String[] args) {
        // Criando uma Pessoa
        Pessoa p1 = new Pessoa("Ana", 25, "123.456.789-00");
        p1.mostrarDados();
        
        System.out.println("----------------------");
        
        // Criando um Funcionário
        Funcionario f1 = new Funcionario("Carlos", 30, "987.654.321-00", 
                                         "Analista", "01/02/2020", 3500.0);
        f1.mostrarDados();
        System.out.println("Salário Anual: " + f1.salarioAnual());
        System.out.println("Salário com aumento: " + f1.receberAumento(0.1)); // 10% aumento
        
        System.out.println("----------------------");
        
        // Criando um Gerente
        Gerente g1 = new Gerente("Mariana", 40, "111.222.333-44", 
                                 "Gerente de Projetos", "15/03/2015", 8000.0, 
                                 10, 2000.0);
        g1.mostrarDados();
        System.out.println("Salário + Bônus: " + g1.calcularSalarioBonus());
        g1.gerenciarEquipe();
    }
}

