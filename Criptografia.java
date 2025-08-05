import java.util.Scanner;

public class Criptografia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Escolha uma opção:");
        System.out.println("1 - Criptografar texto");
        System.out.println("2 - Descriptografar texto");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine(); // Consumir a quebra de linha
        
        if (opcao == 1) {
            System.out.print("Digite a string a ser criptografada: ");
            String texto = scanner.nextLine();
            String criptografado = criptografar(texto);
            System.out.println("Texto criptografado: " + criptografado);
        } else if (opcao == 2) {
            System.out.print("Digite a string criptografada: ");
            String criptografado = scanner.nextLine();
            String textoOriginal = descriptografar(criptografado);
            System.out.println("Texto original: " + textoOriginal);
        } else {
            System.out.println("Opção inválida!");
        }
        
        scanner.close();
    }
    
    public static String criptografar(String texto) {
        int numBlocos = (int) Math.ceil((double) texto.length() / 5);
        char[][] blocos = new char[numBlocos][5];
        
        int index = 0;
        for (int i = 0; i < numBlocos; i++) {
            for (int j = 0; j < 5; j++) {
                if (index < texto.length()) {
                    blocos[i][j] = texto.charAt(index++);
                } else {
                    blocos[i][j] = ' ';
                }
            }
        }
        
        StringBuilder resultado = new StringBuilder();
        for (int col = 0; col < 5; col++) {
            for (int lin = 0; lin < numBlocos; lin++) {
                resultado.append(blocos[lin][col]);
            }
            if (col < 4) {
                resultado.append('*');
            }
        }
        
        return resultado.toString();
    }
    
    public static String descriptografar(String criptografado) {
        // Dividir a string criptografada nos asteriscos
        String[] colunas = criptografado.split("\\*", -1);
        
        if (colunas.length != 5) {
            System.out.println("Formato criptografado inválido!");
            return "";
        }
        
        // Determinar o número de blocos originais
        int numBlocos = colunas[0].length();
        char[][] blocos = new char[numBlocos][5];
        
        // Preencher a matriz com os caracteres das colunas
        for (int col = 0; col < 5; col++) {
            if (col < colunas.length) {
                String coluna = colunas[col];
                for (int lin = 0; lin < numBlocos; lin++) {
                    if (lin < coluna.length()) {
                        blocos[lin][col] = coluna.charAt(lin);
                    } else {
                        blocos[lin][col] = ' ';
                    }
                }
            }
        }
        
        // Reconstruir o texto original lendo linha por linha
        StringBuilder resultado = new StringBuilder();
        for (int lin = 0; lin < numBlocos; lin++) {
            for (int col = 0; col < 5; col++) {
                resultado.append(blocos[lin][col]);
            }
        }
        
        // Remover espaços extras do preenchimento
        return resultado.toString().trim();
    }
}