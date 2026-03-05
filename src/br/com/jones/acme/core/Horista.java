package br.com.jones.acme.core;

public class Horista extends Funcionario{
    private int numeroDeHoras;
    private int valorDeHoras;

    public Horista(int numeroRegistro, String nomeFuncionario, int numeroDeHoras, int valorDeHoras) {
        super(numeroRegistro, nomeFuncionario);
        this.numeroDeHoras = numeroDeHoras;
        this.valorDeHoras = valorDeHoras;
    }

    public int getNumeroDeHoras() {
        return numeroDeHoras;
    }

    public void setNumeroDeHoras(int numeroDeHoras) {
        this.numeroDeHoras = numeroDeHoras;
    }

    public int getValorDeHoras() {
        return valorDeHoras;
    }

    public void setValorDeHoras(int valorDeHoras) {
        this.valorDeHoras = valorDeHoras;
    }

    @Override
    public float calcularSalario() {
        return this.numeroDeHoras * this.valorDeHoras;
    }
}
