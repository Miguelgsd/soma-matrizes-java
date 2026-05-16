package matrizes.app;
// importação dos pacotes necessários
import javax.swing.JOptionPane;
import matrizes.service.MatrizService;
import java.util.Arrays;

public class ProgramaMatriz{
    public static void main(String[] args){
    	// criação das matrizes
        int[][] primeiraMatriz = new int[2][2];
        int[][] segundaMatriz = new int[2][2];

        try{
            // atribui os valores obtidos no painel à matriz 1
            for(int i = 0; i < 2; i++){
                for(int j = 0; j < 2; j++){
                    primeiraMatriz[i][j] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para a primeira matriz"));
                }
            }
        } catch(Exception NumberFormatException){
            // caso um caracter inválido seja inserido, os erros são tratados com mensagens
            JOptionPane.showMessageDialog(null, "Por favor, insira apenas números inteiros!", "Erro", JOptionPane.ERROR_MESSAGE);
            JOptionPane.showMessageDialog(null, "Reinicie a execução do programa.", "Aviso", JOptionPane.WARNING_MESSAGE);
            System.exit(1); // encerra totalmente o programa
        }

        try{
            // recebe os valores da matriz 2
            for(int i = 0; i < 2; i++){
                for(int j = 0; j < 2; j++){
                    segundaMatriz[i][j] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para a segunda matriz"));
                }
            }
        } catch(Exception NumberFormatException){
            // mesmo sistema de tratamento de erros
            JOptionPane.showMessageDialog(null, "Por favor, insira apenas números inteiros!", "Erro", JOptionPane.ERROR_MESSAGE);
            JOptionPane.showMessageDialog(null, "Reinicie a execução do programa.", "Aviso", JOptionPane.WARNING_MESSAGE);
            System.exit(1);
        }
        
        // cria um objeto para a realização da soma
        MatrizService matriz = new MatrizService(primeiraMatriz, segundaMatriz);
        
        // exibe as informações finais ao usuário por meio do painel
        JOptionPane.showMessageDialog(null, "Primeira matriz: " + Arrays.deepToString(primeiraMatriz) + "\n\nSegunda matriz: " + Arrays.deepToString(segundaMatriz) + "\n\nResultado da soma: " + Arrays.deepToString(matriz.soma()), "Pares", JOptionPane.PLAIN_MESSAGE);
    }
}
