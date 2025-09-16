/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.protect;

/**
 *
 * @author keity
 */
public class Funcionario extends Pessoa {
    public String cargo;
    public String dataAdmissao;
    public Double salario;
    
    
    
    public Funcionario(String nome, int idade, String cpf, String cargo, String dataAdmissao, Double salario){
        super(nome, idade, cpf);
        this.cargo = cargo;
        this.dataAdmissao = dataAdmissao;
        this.salario = salario;
    }
    
    
    @Override
    public void mostrarDados(){
        super.mostrarDados();
        System.out.println("\nCargo: "+ getCargo() + "\nData Admissao: " + getDataAdmissao() + "\nSalario: " + getSalario());
    }
    
    public Double salarioAnual(){
        return getSalario() * 12;
    }
    
    public Double receberAumento(double porcentagem){
        return (getSalario() * porcentagem) + getSalario();
    } 

    /**
     * @return the cargo
     */
    public String getCargo() {
        return cargo;
    }

    /**
     * @param cargo the cargo to set
     */
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /**
     * @return the dataAdmissao
     */
    public String getDataAdmissao() {
        return dataAdmissao;
    }

    /**
     * @param dataAdmissao the dataAdmissao to set
     */
    public void setDataAdmissao(String dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    /**
     * @return the salario
     */
    public Double getSalario() {
        return salario;
    }

    /**
     * @param salario the salario to set
     */
    public void setSalario(Double salario) {
        this.salario = salario;
    } 
    
}
