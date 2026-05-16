package matrizes.service;
import java.util.Arrays;

public class MatrizService {
    // criação das matrizes
    private int array1[][];
    private int array2[][];
    private int resultado[][] = new int[2][2];

    // construtor parametrizado
    public MatrizService(int[][] array1, int[][] array2) {
        this.array1 = array1;
        this.array2 = array2;
    }

    // criação do método que irá efetuar a soma
    public int[][] soma(){
        for(int i = 0; i < 2; i++){ // loop para percorrer cada índice das matrizes
            for(int j = 0; j < 2; j++){
                resultado[i][j] = array1[i][j] + array2[i][j];
            }
        }
        return resultado; // retorna o resultado final
    }
}
