import java.io.*;

public class CriptografiaArquivo {
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("entrada_criptografia.txt"));
            int numExecucoes = Integer.parseInt(reader.readLine());
            
            for (int i = 0; i < numExecucoes; i++) {
                String texto = reader.readLine();
                if (texto == null) break;
                
                String criptografado = criptografar(texto);
                System.out.println(criptografado);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
    
    public static String criptografar(String texto) {
        int numBlocos = (int) Math.ceil((double) texto.length() / 5);
        char[][] blocos = new char[numBlocos][5];
        
        int index = 0;
        for (int i = 0; i < numBlocos; i++) {
            for (int j = 0; j < 5; j++) {
                blocos[i][j] = (index < texto.length()) ? texto.charAt(index++) : ' ';
            }
        }
        
        StringBuilder resultado = new StringBuilder();
        for (int col = 0; col < 5; col++) {
            for (int lin = 0; lin < numBlocos; lin++) {
                resultado.append(blocos[lin][col]);
            }
            if (col < 4) resultado.append('*');
        }
        
        return resultado.toString();
    }
}