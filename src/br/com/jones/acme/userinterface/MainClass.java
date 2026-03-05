package br.com.jones.acme.userinterface;

import br.com.jones.acme.core.*;

public class MainClass {
    public static void main(String[] args) {
        Funcionario folha[] = new Funcionario[8];
        folha[0] = new Chefe(1234, "Joe Boss",10000,2000,15);
        folha[1] = new Comissionado(1235, "Keeith Seller", 3500,22);
        folha[2] = new Comissionado(1236, "Jeff", 3250,20);
        folha[3] = new Horista(1237, "Jaison Estilista",30,70 );
        folha[4] = new Horista(1238, "Drake Auxiliar", 45, (int) 82.30f);
        folha[5] = new Empreiteiro(1239, "Jackson Constructor", 4500.0f);
        folha[6] = new Empreiteiro(1230, "Jaqueline Enginner", 3920.0f);
        folha[7] = new Empreiteiro(1231, "Mary Decorator", 4230);

        for (Funcionario f: folha){
            System.out.println(String.format("| o | REG: %5d - Nome: %-22s | o | ", f.getNumeroRegistro(), f.getNomeFuncionario()));
            System.out.println(String.format("| O | Salario Liquido: R$ %.2f               | o |", f.calcularSalario()));
            System.out.println("| o | ........................................  | o |");
        }
    }
}
