import java.io.*;

public class ValidadorDataArquivo {
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("entrada_datas.txt"));
            int numExecucoes = Integer.parseInt(reader.readLine());
            
            for (int i = 0; i < numExecucoes; i++) {
                String data = reader.readLine();
                if (data == null) break;
                
                validarData(data);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
    
    public static void validarData(String data) {
        if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {
            System.out.println("Formato inválido para: " + data);
            return;
        }
        
        String[] partes = data.split("/");
        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int ano = Integer.parseInt(partes[2]);
        
        if (ano < 1) {
            System.out.println("Ano inválido em: " + data);
            return;
        }
        
        if (mes < 1 || mes > 12) {
            System.out.println("Mês inválido em: " + data);
            return;
        }
        
        int maxDias = 31;
        if (mes == 2) {
            maxDias = (ano % 400 == 0 || (ano % 100 != 0 && ano % 4 == 0)) ? 29 : 28;
        } else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            maxDias = 30;
        }
        
        if (dia < 1 || dia > maxDias) {
            System.out.println("Dia inválido em: " + data);
            return;
        }
        
        System.out.println("Data válida: " + data);
    }
}