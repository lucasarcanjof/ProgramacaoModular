import java.util.Scanner;

public class ValidadorData {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite uma data no formato DD/MM/AAAA: ");
        String data = scanner.nextLine();
        
        validarData(data);
        
        scanner.close();
    }
    
    public static void validarData(String data) {
        // Verificar formato básico
        if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {
            System.out.println("Formato inválido. Use DD/MM/AAAA.");
            return;
        }
        
        // Separar dia, mês e ano
        String[] partes = data.split("/");
        int dia, mes, ano;
        
        try {
            dia = Integer.parseInt(partes[0]);
            mes = Integer.parseInt(partes[1]);
            ano = Integer.parseInt(partes[2]);
        } catch (NumberFormatException e) {
            System.out.println("Erro: Valores numéricos inválidos.");
            return;
        }
        
        // Validar ano
        if (ano < 1) {
            System.out.println("Ano inválido. O ano deve ser positivo.");
            return;
        }
        
        // Validar mês
        if (mes < 1 || mes > 12) {
            System.out.println("Mês inválido. O mês deve estar entre 1 e 12.");
            return;
        }
        
        // Validar dia
        int maxDias;
        switch (mes) {
            case 2: // Fevereiro
                if ((ano % 400 == 0) || (ano % 100 != 0 && ano % 4 == 0)) {
                    maxDias = 29; // Ano bissexto
                } else {
                    maxDias = 28;
                }
                break;
            case 4: case 6: case 9: case 11:
                maxDias = 30;
                break;
            default:
                maxDias = 31;
        }
        
        if (dia < 1 || dia > maxDias) {
            System.out.println("Dia inválido. Para o mês " + mes + ", o dia deve estar entre 1 e " + maxDias + ".");
            return;
        }
        
        // Se passou por todas as validações
        System.out.println("Data válida: " + data);
    }
}