import java.io.*;

public class CalculadoraNotasArquivo {
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("entrada_notas.txt"));
            int numAlunos = Integer.parseInt(reader.readLine());
            
            for (int i = 0; i < numAlunos; i++) {
                String linha = reader.readLine();
                if (linha == null) break;
                
                String[] notasStr = linha.split(" ");
                if (notasStr.length != 7) {
                    System.out.println("Linha inválida: " + linha);
                    continue;
                }
                
                double[] notas = new double[7];
                try {
                    for (int j = 0; j < 7; j++) {
                        notas[j] = Double.parseDouble(notasStr[j]);
                    }
                    
                    double notaFinal = calcularNotaFinal(
                        new double[]{notas[0], notas[1], notas[2], notas[3]}, // Exercícios
                        new double[]{notas[4], notas[5]}, // Provas
                        notas[6] // Trabalho
                    );
                    
                    System.out.printf("%.2f\n", notaFinal);
                } catch (NumberFormatException e) {
                    System.out.println("Valores inválidos na linha: " + linha);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
    
    public static double calcularNotaFinal(double[] exercicios, double[] provas, double trabalho) {
        double mediaExercicios = (exercicios[0] + exercicios[1] + exercicios[2] + exercicios[3]) / 4;
        double mediaProvas = (provas[0] + provas[1]) / 2;
        return (mediaExercicios * 0.2) + (mediaProvas * 0.6) + (trabalho * 1.0);
    }
}