import java.util.ArrayList;
import java.util.Scanner;

public class MenuSistema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> numerosArmazenados = new ArrayList<>();
        int opcao;
        
        do {
            System.out.println("\nMenu:");
            System.out.println("1 - Dividir dois números");
            System.out.println("2 - Ler 3 números e mostrar qual é o maior deles");
            System.out.println("3 - Ler e armazenar N números");
            System.out.println("4 - Mostrar a soma dos números armazenados");
            System.out.println("5 - Contar quantos números armazenados são pares e ímpares");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            
            opcao = scanner.nextInt();
            
            switch(opcao) {
                case 1:
                    dividirDoisNumeros(scanner);
                    break;
                case 2:
                    encontrarMaiorNumero(scanner);
                    break;
                case 3:
                    lerEArmazenarNumeros(scanner, numerosArmazenados);
                    break;
                case 4:
                    mostrarSomaNumerosArmazenados(numerosArmazenados);
                    break;
                case 5:
                    contarParesEImpares(numerosArmazenados);
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while(opcao != 0);
        
        scanner.close();
    }
    
    // Opção 1: Dividir dois números
    public static void dividirDoisNumeros(Scanner scanner) {
        System.out.print("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Digite o segundo número: ");
        double num2 = scanner.nextDouble();
        
        if(num2 == 0) {
            System.out.println("Erro: Divisão por zero!");
        } else {
            double resultado = num1 / num2;
            System.out.printf("Resultado da divisão: %.2f\n", resultado);
        }
    }
    
    // Opção 2: Encontrar o maior de 3 números
    public static void encontrarMaiorNumero(Scanner scanner) {
        System.out.print("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Digite o segundo número: ");
        double num2 = scanner.nextDouble();
        System.out.print("Digite o terceiro número: ");
        double num3 = scanner.nextDouble();
        
        double maior = num1;
        if(num2 > maior) {
            maior = num2;
        }
        if(num3 > maior) {
            maior = num3;
        }
        
        System.out.printf("O maior número é: %.2f\n", maior);
    }
    
    // Opção 3: Ler e armazenar N números
    public static void lerEArmazenarNumeros(Scanner scanner, ArrayList<Double> lista) {
        System.out.print("Quantos números deseja armazenar? ");
        int n = scanner.nextInt();
        
        lista.clear(); // Limpa a lista antes de adicionar novos números
        System.out.println("Digite os números:");
        for(int i = 0; i < n; i++) {
            double num = scanner.nextDouble();
            lista.add(num);
        }
        
        System.out.println(n + " números armazenados com sucesso!");
    }
    
    // Opção 4: Mostrar soma dos números armazenados
    public static void mostrarSomaNumerosArmazenados(ArrayList<Double> lista) {
        if(lista.isEmpty()) {
            System.out.println("Nenhum número armazenado ainda!");
            return;
        }
        
        double soma = 0;
        for(double num : lista) {
            soma += num;
        }
        
        System.out.printf("Soma dos números armazenados: %.2f\n", soma);
    }
    
    // Opção 5: Contar pares e ímpares
    public static void contarParesEImpares(ArrayList<Double> lista) {
        if(lista.isEmpty()) {
            System.out.println("Nenhum número armazenado ainda!");
            return;
        }
        
        int pares = 0;
        int impares = 0;
        
        for(double num : lista) {
            if(num % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }
        
        System.out.println("Quantidade de números pares: " + pares);
        System.out.println("Quantidade de números ímpares: " + impares);
    }
}