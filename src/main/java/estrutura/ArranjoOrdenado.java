package estrutura;
/**
 * Estrutura de dados ArranjoOrdenado.
 * Armazena inteiros em um arranjo mantendo a ordem (crescente ou decrescente).
 */
public class ArranjoOrdenado {

    private int[] dados;
    private int tamanho;
    private boolean crescente;

    /**
     * Cria um ArranjoOrdenado com a capacidade e o tipo de ordenação indicados.
     *
     * @param capacidade capacidade máxima do arranjo
     * @param crescente  true para ordenação crescente, false para decrescente
     */
    public ArranjoOrdenado(int capacidade, boolean crescente) {
        this.dados = new int[capacidade];
        this.tamanho = 0;
        this.crescente = crescente;
    }

    /**
     * Insere um elemento mantendo a ordenação.
     * Desloca os elementos para abrir espaço na posição correta.
     *
     * @param valor valor a ser inserido
     * @throws RuntimeException se o arranjo estiver cheio
     */
    public void inserir(int valor) {
        if (tamanho >= dados.length) {
            throw new RuntimeException("ArranjoOrdenado está cheio.");
        }

        int posicao = encontrarPosicaoInsercao(valor);

        // Desloca elementos para a direita
        for (int i = tamanho; i > posicao; i--) {
            dados[i] = dados[i - 1];
        }

        dados[posicao] = valor;
        tamanho++;
    }

    /**
     * Remove um elemento do arranjo. Utiliza busca binária para encontrá-lo.
     *
     * @param valor valor a ser removido
     * @throws RuntimeException se o elemento não for encontrado
     */
    public void remover(int valor) {
        int indice = buscaBinaria(valor);

        if (indice == -1) {
            throw new RuntimeException("Elemento " + valor + " não encontrado.");
        }

        // Desloca elementos para a esquerda
        for (int i = indice; i < tamanho - 1; i++) {
            dados[i] = dados[i + 1];
        }
        tamanho--;
    }

    /**
     * Busca binária adaptada para ordem crescente ou decrescente.
     *
     * @param valor valor a ser buscado
     * @return índice do elemento ou -1 se não encontrado
     */
    public int buscaBinaria(int valor) {
        int esquerda = 0;
        int direita = tamanho - 1;

        while (esquerda <= direita) {
            int meio = (esquerda + direita) / 2;

            if (dados[meio] == valor) {
                return meio;
            }

            if (crescente) {
                if (dados[meio] < valor) {
                    esquerda = meio + 1;
                } else {
                    direita = meio - 1;
                }
            } else {
                if (dados[meio] > valor) {
                    esquerda = meio + 1;
                } else {
                    direita = meio - 1;
                }
            }
        }

        return -1;
    }

    /**
     * Encontra a posição correta para inserção mantendo a ordem.
     */
    private int encontrarPosicaoInsercao(int valor) {
        int esquerda = 0;
        int direita = tamanho;

        while (esquerda < direita) {
            int meio = (esquerda + direita) / 2;

            if (crescente) {
                if (dados[meio] < valor) {
                    esquerda = meio + 1;
                } else {
                    direita = meio;
                }
            } else {
                if (dados[meio] > valor) {
                    esquerda = meio + 1;
                } else {
                    direita = meio;
                }
            }
        }

        return esquerda;
    }

    /**
     * Retorna o elemento na posição indicada.
     */
    public int obter(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
        return dados[indice];
    }

    /**
     * Retorna a quantidade de elementos armazenados.
     */
    public int getTamanho() {
        return tamanho;
    }

    /**
     * Retorna a capacidade máxima do arranjo.
     */
    public int getCapacidade() {
        return dados.length;
    }

    /**
     * Verifica se o arranjo está cheio.
     */
    public boolean estaCheio() {
        return tamanho >= dados.length;
    }

    /**
     * Verifica se o arranjo está vazio.
     */
    public boolean estaVazio() {
        return tamanho == 0;
    }

    /**
     * Retorna se a ordenação é crescente.
     */
    public boolean isCrescente() {
        return crescente;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamanho; i++) {
            sb.append(dados[i]);
            if (i < tamanho - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
