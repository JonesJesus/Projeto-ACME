package br.com.jones.acme.core;

public class Comissionado extends Funcionario{
    private float salario;
    private float comissao;

    public Comissionado(int numeroRegistro, String nomeFuncionario, float salario, float comissao) {
        super(numeroRegistro, nomeFuncionario);
        this.salario = salario;
        this.comissao = comissao;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    public float getComissao() {
        return comissao;
    }

    public void setComissao(float comissao) {
        this.comissao = comissao;
    }

    @Override
    public float calcularSalario() {
        return this.salario+this.salario*this.comissao/100;
    }
}
