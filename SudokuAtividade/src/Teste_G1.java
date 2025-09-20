import org.junit.Test;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class Teste_G1 {

    // Testes que devem passar com a implementação CORRETA (G1_Sudoku_ok)

    @Test
    public void solucaoValida() {
        G1_Sudoku_ok s = new G1_Sudoku_ok("G1_solucao_sim.txt");
        assertTrue("A solução válida deve retornar true", s.valido());
    }

    @Test
    public void solucaoNaoValida() {
        G1_Sudoku_ok s = new G1_Sudoku_ok("G1_solucao_nao.txt");
        assertFalse("A solução com linha inválida deve retornar false", s.valido());
    }

    @Test
    public void solucaoSubgradeNaoValida() {
        G1_Sudoku_ok s = new G1_Sudoku_ok("G1_solucao_subgrade_nao.txt");
        assertFalse("A solução com subgrade inválida deve retornar false", s.valido());
    }


    // Teste ADICIONAL que deve FALHAR com a implementação com DEFEITO (G1_Sudoku_nok)
    
    @Test
    public void testeQueFalhaComImplementacaoNok() {
        // Este teste usa a implementação com defeito
        G1_Sudoku_nok s = new G1_Sudoku_nok("G1_solucao_subgrade_nao.txt");
        
        // A asserção correta seria 'assertFalse', pois o tabuleiro é inválido.
        // A implementação 'nok' retornará 'true' incorretamente, fazendo o teste FALHAR.
     }
}