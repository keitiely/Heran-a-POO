/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.protect;

/**
 *
 * @author keity
 */
public class Gerente extends Funcionario {
    public int equipe;
    public double bonus;
    
    
    public Gerente(String nome, int idade, String cpf, String cargo, String dataAdmissao, Double salario, int equipe, double bonus){
        super(nome, idade, cpf, cargo, dataAdmissao, salario);
        this.equipe = equipe;
        this.bonus = bonus;
    }
    
    public Double calcularSalarioBonus(){
        return getSalario() + getBonus();
    }
    
    public void gerenciarEquipe(){
        System.out.println("nome: , pessoas gerenciando: " + getNome() + getEquipe());
    }
    
    @Override
    public void mostrarDados(){
        super.mostrarDados();
        System.out.println("\nEquipe: " + getEquipe() + "\nBonus: " + getBonus());
    }

    /**
     * @return the equipe
     */
    public int getEquipe() {
        return equipe;
    }

    /**
     * @param equipe the equipe to set
     */
    public void setEquipe(int equipe) {
        this.equipe = equipe;
    }

    /**
     * @return the bonus
     */
    public double getBonus() {
        return bonus;
    }

    /**
     * @param bonus the bonus to set
     */
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    
    
}
