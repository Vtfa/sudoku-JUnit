// Prompt: Crie uma classe Java chamada GX_Sudoku_ok que valida uma solução de Sudoku 9x9 a partir de um arquivo de texto. A classe deve ter um construtor que recebe o caminho do arquivo e um método public boolean valido() que retorna true se o tabuleiro for uma solução válida e false caso contrário. Assuma que o arquivo está bem formado com números de 1 a 9.
// LLM: Gemini 2.5 Pro
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class G1_Sudoku_ok {

    private int[][] tabuleiro;

    public G1_Sudoku_ok(String caminhoArquivo) {
        this.tabuleiro = new int[9][9];
        try (BufferedReader leitor = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            int i = 0;
            while ((linha = leitor.readLine()) != null && i < 9) {
                String[] numeros = linha.split(",\\s*");
                for (int j = 0; j < 9; j++) {
                    tabuleiro[i][j] = Integer.parseInt(numeros[j]);
                }
                i++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean valido() {
        // Verifica linhas e colunas
        for (int i = 0; i < 9; i++) {
            Set<Integer> numerosLinha = new HashSet<>();
            Set<Integer> numerosColuna = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (!numerosLinha.add(tabuleiro[i][j]) || !numerosColuna.add(tabuleiro[j][i])) {
                    return false;
                }
            }
        }

        // Verifica subgrades 3x3
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                Set<Integer> numerosSubgrade = new HashSet<>();
                for (int linha = i; linha < i + 3; linha++) {
                    for (int coluna = j; coluna < j + 3; coluna++) {
                        if (!numerosSubgrade.add(tabuleiro[linha][coluna])) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}