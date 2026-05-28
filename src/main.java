import Entity.Carros;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int tamanho;
        double valorTotal = 0;

        System.out.println("Digite a quantidade de carros que deseja registrar (Maximo 50): ");
        tamanho = sc.nextInt();

        if (tamanho > 50) {
            System.out.println("A quantidade deve ser no maximo 50! Reinicie o programa");
            return;
        }

        Carros[] vetor = new Carros[tamanho];
        System.out.println("Vamor popular os carros que deseja registrar!");

        for (int i = 0; i < vetor.length; i++) {
            String nome;
            double preco;
            System.out.println("Digite o nome do " + (i + 1) + " carro: ");
            nome = sc.next();
            System.out.println("Digite o valor do " + (i + 1) + " carro: ");
            preco = sc.nextDouble();
            vetor[i] = new Carros(nome, preco);
            Carros.quantidade ++;
            valorTotal += preco;
        }

        for (Carros carro : vetor) {
            System.out.println(carro);
        }

        System.out.println("Quantidade de carros: " + Carros.quantidade);
        System.out.println("Valor total dos carros: " + valorTotal);

        sc.close();
    }
}
