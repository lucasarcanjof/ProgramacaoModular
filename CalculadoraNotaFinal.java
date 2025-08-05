import java.util.Scanner;

public class CalculadoraNotaFinal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // a) Quatro notas de exercícios (0-10) - peso 20%
        System.out.println("Digite as 4 notas dos exercícios (0 a 10):");
        double somaExercicios = 0;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Exercício " + i + ": ");
            double nota = scanner.nextDouble();
            // Validar se a nota está entre 0 e 10
            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida! Deve ser entre 0 e 10.");
                i--; // Repetir esta iteração
                continue;
            }
            somaExercicios += nota;
        }
        double mediaExercicios = somaExercicios / 4;
        double ponderadoExercicios = mediaExercicios * 0.2; // 20% do total
        
        // b) Duas notas de prova (0-100) - peso 60%
        System.out.println("\nDigite as 2 notas das provas (0 a 100):");
        double somaProvas = 0;
        for (int i = 1; i <= 2; i++) {
            System.out.print("Prova " + i + ": ");
            double nota = scanner.nextDouble();
            // Validar se a nota está entre 0 e 100
            if (nota < 0 || nota > 100) {
                System.out.println("Nota inválida! Deve ser entre 0 e 100.");
                i--; // Repetir esta iteração
                continue;
            }
            somaProvas += nota;
        }
        double mediaProvas = somaProvas / 2;
        double ponderadoProvas = mediaProvas * 0.6; // 60% do total
        
        // c) Um trabalho prático (0-20) - peso 20%
        System.out.print("\nDigite a nota do trabalho prático (0 a 20): ");
        double trabalho = scanner.nextDouble();
        // Validar se a nota está entre 0 e 20
        while (trabalho < 0 || trabalho > 20) {
            System.out.println("Nota inválida! Deve ser entre 0 e 20.");
            System.out.print("Digite novamente a nota do trabalho prático: ");
            trabalho = scanner.nextDouble();
        }
        double ponderadoTrabalho = trabalho * 1.0; // Já está em 20 pontos (20% de 100)
        
        // Calcular nota final
        double notaFinal = ponderadoExercicios + ponderadoProvas + ponderadoTrabalho;
        
        // Mostrar resultado
        System.out.printf("\nNota Final: %.2f\n", notaFinal);
        
        scanner.close();
    }
}