import java.util.Scanner;

public class RetanguloComDeslocamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Ler as dimensões do retângulo
        System.out.print("Digite a largura do retângulo: ");
        int largura = scanner.nextInt();
        
        System.out.print("Digite a altura do retângulo: ");
        int altura = scanner.nextInt();
        
        System.out.print("Digite o deslocamento: ");
        int deslocamento = scanner.nextInt();
        
        // Imprimir o retângulo
        imprimirRetangulo(largura, altura, deslocamento);
        
        scanner.close();
    }
    
    public static void imprimirRetangulo(int largura, int altura, int deslocamento) {
        // Verificar se as dimensões são válidas
        if (largura <= 0 || altura <= 0) {
            System.out.println("Largura e altura devem ser maiores que zero!");
            return;
        }
        
        // Imprimir cada linha do retângulo
        for (int i = 0; i < altura; i++) {
            // Aplicar o deslocamento (espaços antes do retângulo)
            for (int d = 0; d < deslocamento; d++) {
                System.out.print(" ");
            }
            
            // Primeira ou última linha: linha cheia
            if (i == 0 || i == altura - 1) {
                for (int j = 0; j < largura; j++) {
                    System.out.print("X");
                }
            }
            // Linhas do meio: apenas as bordas
            else {
                System.out.print("X");
                for (int j = 1; j < largura - 1; j++) {
                    System.out.print(" ");
                }
                if (largura > 1) {
                    System.out.print("X");
                }
            }
            
            System.out.println(); // Nova linha
        }
    }
}