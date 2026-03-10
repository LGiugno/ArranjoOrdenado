package estrutura;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ArranjoOrdenadoTest {

    // ==================== TESTES ORDENAÇÃO CRESCENTE ====================

    @Test
    @DisplayName("Crescente: inserir elementos em ordem crescente")
    void testInserirCrescenteEmOrdem() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(1);
        arranjo.inserir(2);
        arranjo.inserir(3);

        assertEquals(3, arranjo.getTamanho());
        assertEquals(1, arranjo.obter(0));
        assertEquals(2, arranjo.obter(1));
        assertEquals(3, arranjo.obter(2));
    }

    @Test
    @DisplayName("Crescente: inserir elementos em ordem decrescente mantém ordenação crescente")
    void testInserirCrescenteEmOrdemInversa() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(3);
        arranjo.inserir(2);
        arranjo.inserir(1);

        assertEquals(1, arranjo.obter(0));
        assertEquals(2, arranjo.obter(1));
        assertEquals(3, arranjo.obter(2));
    }

    @Test
    @DisplayName("Crescente: inserir elementos aleatórios mantém ordenação")
    void testInserirCrescenteAleatorio() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(5);
        arranjo.inserir(1);
        arranjo.inserir(8);
        arranjo.inserir(3);
        arranjo.inserir(7);

        for (int i = 0; i < arranjo.getTamanho() - 1; i++) {
            assertTrue(arranjo.obter(i) <= arranjo.obter(i + 1),
                "Elemento na posição " + i + " deve ser <= ao da posição " + (i + 1));
        }
    }

    @Test
    @DisplayName("Crescente: busca binária encontra elemento existente")
    void testBuscaBinariaCrescenteEncontrado() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(10);
        arranjo.inserir(20);
        arranjo.inserir(30);

        assertNotEquals(-1, arranjo.buscaBinaria(20));
        assertEquals(20, arranjo.obter(arranjo.buscaBinaria(20)));
    }

    @Test
    @DisplayName("Crescente: busca binária retorna -1 para elemento inexistente")
    void testBuscaBinariaCrescenteNaoEncontrado() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(10);
        arranjo.inserir(20);
        arranjo.inserir(30);

        assertEquals(-1, arranjo.buscaBinaria(25));
    }

    @Test
    @DisplayName("Crescente: remover elemento existente")
    void testRemoverCrescente() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(1);
        arranjo.inserir(2);
        arranjo.inserir(3);

        arranjo.remover(2);
        assertEquals(2, arranjo.getTamanho());
        assertEquals(1, arranjo.obter(0));
        assertEquals(3, arranjo.obter(1));
    }

    @Test
    @DisplayName("Crescente: remover elemento inexistente lança exceção")
    void testRemoverCrescenteInexistente() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(1);
        arranjo.inserir(3);

        assertThrows(RuntimeException.class, () -> arranjo.remover(2));
    }

    // ==================== TESTES ORDENAÇÃO DECRESCENTE ====================

    @Test
    @DisplayName("Decrescente: inserir elementos em ordem decrescente")
    void testInserirDecrescenteEmOrdem() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, false);
        arranjo.inserir(3);
        arranjo.inserir(2);
        arranjo.inserir(1);

        assertEquals(3, arranjo.getTamanho());
        assertEquals(3, arranjo.obter(0));
        assertEquals(2, arranjo.obter(1));
        assertEquals(1, arranjo.obter(2));
    }

    @Test
    @DisplayName("Decrescente: inserir elementos em ordem crescente mantém ordenação decrescente")
    void testInserirDecrescenteEmOrdemInversa() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, false);
        arranjo.inserir(1);
        arranjo.inserir(2);
        arranjo.inserir(3);

        assertEquals(3, arranjo.obter(0));
        assertEquals(2, arranjo.obter(1));
        assertEquals(1, arranjo.obter(2));
    }

    @Test
    @DisplayName("Decrescente: inserir elementos aleatórios mantém ordenação")
    void testInserirDecrescenteAleatorio() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, false);
        arranjo.inserir(5);
        arranjo.inserir(1);
        arranjo.inserir(8);
        arranjo.inserir(3);
        arranjo.inserir(7);

        for (int i = 0; i < arranjo.getTamanho() - 1; i++) {
            assertTrue(arranjo.obter(i) >= arranjo.obter(i + 1),
                "Elemento na posição " + i + " deve ser >= ao da posição " + (i + 1));
        }
    }

    @Test
    @DisplayName("Decrescente: busca binária encontra elemento existente")
    void testBuscaBinariaDecrescenteEncontrado() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, false);
        arranjo.inserir(10);
        arranjo.inserir(20);
        arranjo.inserir(30);

        assertNotEquals(-1, arranjo.buscaBinaria(20));
        assertEquals(20, arranjo.obter(arranjo.buscaBinaria(20)));
    }

    @Test
    @DisplayName("Decrescente: busca binária retorna -1 para elemento inexistente")
    void testBuscaBinariaDecrescenteNaoEncontrado() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, false);
        arranjo.inserir(10);
        arranjo.inserir(20);
        arranjo.inserir(30);

        assertEquals(-1, arranjo.buscaBinaria(25));
    }

    @Test
    @DisplayName("Decrescente: remover elemento existente")
    void testRemoverDecrescente() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, false);
        arranjo.inserir(1);
        arranjo.inserir(2);
        arranjo.inserir(3);

        arranjo.remover(2);
        assertEquals(2, arranjo.getTamanho());
        assertEquals(3, arranjo.obter(0));
        assertEquals(1, arranjo.obter(1));
    }

    @Test
    @DisplayName("Decrescente: remover elemento inexistente lança exceção")
    void testRemoverDecrescenteInexistente() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, false);
        arranjo.inserir(1);
        arranjo.inserir(3);

        assertThrows(RuntimeException.class, () -> arranjo.remover(2));
    }

    // ==================== TESTES GERAIS ====================

    @Test
    @DisplayName("Arranjo vazio tem tamanho 0")
    void testArranjoVazio() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(100, true);
        assertEquals(0, arranjo.getTamanho());
        assertTrue(arranjo.estaVazio());
        assertFalse(arranjo.estaCheio());
    }

    @Test
    @DisplayName("Arranjo cheio lança exceção ao inserir")
    void testArranjoCheio() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(3, true);
        arranjo.inserir(1);
        arranjo.inserir(2);
        arranjo.inserir(3);

        assertTrue(arranjo.estaCheio());
        assertThrows(RuntimeException.class, () -> arranjo.inserir(4));
    }

    @Test
    @DisplayName("Obter índice inválido lança exceção")
    void testObterIndiceInvalido() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(1);

        assertThrows(IndexOutOfBoundsException.class, () -> arranjo.obter(5));
        assertThrows(IndexOutOfBoundsException.class, () -> arranjo.obter(-1));
    }

    @Test
    @DisplayName("Capacidade retorna valor correto")
    void testCapacidade() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(100000, true);
        assertEquals(100000, arranjo.getCapacidade());
    }

    @Test
    @DisplayName("Inserir e remover todos os elementos")
    void testInserirRemoverTodos() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(5, true);
        for (int i = 1; i <= 5; i++) arranjo.inserir(i);
        for (int i = 1; i <= 5; i++) arranjo.remover(i);

        assertEquals(0, arranjo.getTamanho());
        assertTrue(arranjo.estaVazio());
    }

    @Test
    @DisplayName("Elementos duplicados são suportados")
    void testElementosDuplicados() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(5);
        arranjo.inserir(5);
        arranjo.inserir(5);

        assertEquals(3, arranjo.getTamanho());
        assertEquals(5, arranjo.obter(0));
        assertEquals(5, arranjo.obter(1));
        assertEquals(5, arranjo.obter(2));
    }

    @Test
    @DisplayName("toString retorna representação correta")
    void testToString() {
        ArranjoOrdenado arranjo = new ArranjoOrdenado(10, true);
        arranjo.inserir(3);
        arranjo.inserir(1);
        arranjo.inserir(2);

        assertEquals("[1, 2, 3]", arranjo.toString());
    }
}
