package experimento;

import java.util.Random;

import estrutura.ArranjoOrdenado;

/**
 * Experimento científico sobre operações de inserção e exclusão
 * na estrutura de dados ArranjoOrdenado.
 *
 * Metodologia:
 * - 100 execuções para cada cenário
 * - Capacidade de 100.000 elementos
 * - Medição com System.nanoTime()
 * - Cálculo de média e desvio padrão
 * - Teste de Wilcoxon para comparação
 */
public class Experimento {

    private static final int CAPACIDADE = 100_000;
    private static final int EXECUCOES = 100;

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("  EXPERIMENTO - ArranjoOrdenado (Inserção e Exclusão)");
        System.out.println("  Capacidade: " + CAPACIDADE + " | Execuções: " + EXECUCOES);
        System.out.println("==========================================================\n");

        // ===================== INSERÇÃO =====================
        System.out.println("==================== INSERÇÃO ====================\n");

        // Inserção Crescente
        double[] insercaoCrescente_crescente = executarInsercao(true, "crescente");
        double[] insercaoCrescente_decrescente = executarInsercao(true, "decrescente");
        double[] insercaoCrescente_aleatoria = executarInsercao(true, "aleatoria");

        // Inserção Decrescente
        double[] insercaoDecrescente_crescente = executarInsercao(false, "crescente");
        double[] insercaoDecrescente_decrescente = executarInsercao(false, "decrescente");
        double[] insercaoDecrescente_aleatoria = executarInsercao(false, "aleatoria");

        // ===================== EXCLUSÃO =====================
        System.out.println("\n==================== EXCLUSÃO ====================\n");

        double[] exclusaoCrescente_crescente = executarExclusao(true, "crescente");
        double[] exclusaoCrescente_decrescente = executarExclusao(true, "decrescente");
        double[] exclusaoCrescente_aleatoria = executarExclusao(true, "aleatoria");

        double[] exclusaoDecrescente_crescente = executarExclusao(false, "crescente");
        double[] exclusaoDecrescente_decrescente = executarExclusao(false, "decrescente");
        double[] exclusaoDecrescente_aleatoria = executarExclusao(false, "aleatoria");

        // ===================== TABELA DE RESULTADOS =====================
        System.out.println("\n==========================================================");
        System.out.println("                  TABELA DE RESULTADOS (ms)");
        System.out.println("==========================================================\n");

        // Inserção
        System.out.println("--- INSERÇÃO ---");
        System.out.printf("%-35s | %-22s | %-22s%n", "", "Ordenação crescente", "Ordenação decrescente");
        System.out.println("-".repeat(85));
        imprimirLinha("Inserção crescente", insercaoCrescente_crescente, insercaoDecrescente_crescente);
        imprimirLinha("Inserção decrescente", insercaoCrescente_decrescente, insercaoDecrescente_decrescente);
        imprimirLinha("Inserção aleatória", insercaoCrescente_aleatoria, insercaoDecrescente_aleatoria);

        System.out.println();

        // Exclusão
        System.out.println("--- EXCLUSÃO ---");
        System.out.printf("%-35s | %-22s | %-22s%n", "", "Ordenação crescente", "Ordenação decrescente");
        System.out.println("-".repeat(85));
        imprimirLinha("Exclusão crescente", exclusaoCrescente_crescente, exclusaoDecrescente_crescente);
        imprimirLinha("Exclusão decrescente", exclusaoCrescente_decrescente, exclusaoDecrescente_decrescente);
        imprimirLinha("Exclusão aleatória", exclusaoCrescente_aleatoria, exclusaoDecrescente_aleatoria);

        // ===================== TESTE DE WILCOXON =====================
        System.out.println("\n==========================================================");
        System.out.println("              TESTE DE WILCOXON (Inserção)");
        System.out.println("==========================================================\n");

        System.out.println("Comparação: Ordenação crescente vs decrescente\n");
        testeWilcoxon("Inserção crescente", insercaoCrescente_crescente, insercaoDecrescente_crescente);
        testeWilcoxon("Inserção decrescente", insercaoCrescente_decrescente, insercaoDecrescente_decrescente);
        testeWilcoxon("Inserção aleatória", insercaoCrescente_aleatoria, insercaoDecrescente_aleatoria);

        System.out.println("\n==========================================================");
        System.out.println("              TESTE DE WILCOXON (Exclusão)");
        System.out.println("==========================================================\n");

        System.out.println("Comparação: Ordenação crescente vs decrescente\n");
        testeWilcoxon("Exclusão crescente", exclusaoCrescente_crescente, exclusaoDecrescente_crescente);
        testeWilcoxon("Exclusão decrescente", exclusaoCrescente_decrescente, exclusaoDecrescente_decrescente);
        testeWilcoxon("Exclusão aleatória", exclusaoCrescente_aleatoria, exclusaoDecrescente_aleatoria);
    }

    /**
     * Executa o experimento de inserção.
     *
     * @param crescente tipo de ordenação do arranjo
     * @param tipoInsercao "crescente", "decrescente" ou "aleatoria"
     * @return array com os tempos de cada execução (em ms)
     */
    private static double[] executarInsercao(boolean crescente, String tipoInsercao) {
        String nomeOrdenacao = crescente ? "crescente" : "decrescente";
        double[] tempos = new double[EXECUCOES];

        for (int exec = 0; exec < EXECUCOES; exec++) {
            ArranjoOrdenado arranjo = new ArranjoOrdenado(CAPACIDADE, crescente);
            int[] elementos = gerarElementos(tipoInsercao, CAPACIDADE);

            long t1 = System.nanoTime();
            for (int i = 0; i < CAPACIDADE; i++) {
                arranjo.inserir(elementos[i]);
            }
            long t2 = System.nanoTime();

            tempos[exec] = (t2 - t1) / 1_000_000.0; // converter para ms
        }

        double media = calcularMedia(tempos);
        double desvioPadrao = calcularDesvioPadrao(tempos, media);

        System.out.printf("Inserção %-12s | Arranjo %-12s | Média: %10.4f ms | DP: %10.4f ms%n",
                tipoInsercao, nomeOrdenacao, media, desvioPadrao);

        return tempos;
    }

    /**
     * Executa o experimento de exclusão.
     *
     * @param crescente tipo de ordenação do arranjo
     * @param tipoInsercao tipo de inserção para preencher o arranjo
     * @return array com os tempos de cada execução (em ms)
     */
    private static double[] executarExclusao(boolean crescente, String tipoInsercao) {
        String nomeOrdenacao = crescente ? "crescente" : "decrescente";
        double[] tempos = new double[EXECUCOES];

        for (int exec = 0; exec < EXECUCOES; exec++) {
            ArranjoOrdenado arranjo = new ArranjoOrdenado(CAPACIDADE, crescente);
            int[] elementos = gerarElementos(tipoInsercao, CAPACIDADE);

            // Preencher o arranjo
            for (int i = 0; i < CAPACIDADE; i++) {
                arranjo.inserir(elementos[i]);
            }

            // Embaralhar a ordem de exclusão para evitar viés
            int[] ordemExclusao = elementos.clone();
            embaralhar(ordemExclusao);

            long t1 = System.nanoTime();
            for (int i = 0; i < CAPACIDADE; i++) {
                arranjo.remover(ordemExclusao[i]);
            }
            long t2 = System.nanoTime();

            tempos[exec] = (t2 - t1) / 1_000_000.0;
        }

        double media = calcularMedia(tempos);
        double desvioPadrao = calcularDesvioPadrao(tempos, media);

        System.out.printf("Exclusão %-12s | Arranjo %-12s | Média: %10.4f ms | DP: %10.4f ms%n",
                tipoInsercao, nomeOrdenacao, media, desvioPadrao);

        return tempos;
    }

    /**
     * Gera array de elementos conforme o tipo de inserção.
     */
    private static int[] gerarElementos(String tipo, int n) {
        int[] elementos = new int[n];
        switch (tipo) {
            case "crescente":
                for (int i = 0; i < n; i++) elementos[i] = i + 1;
                break;
            case "decrescente":
                for (int i = 0; i < n; i++) elementos[i] = n - i;
                break;
            case "aleatoria":
                Random random = new Random();
                // Gerar números únicos usando permutação de Fisher-Yates
                for (int i = 0; i < n; i++) elementos[i] = i + 1;
                for (int i = n - 1; i > 0; i--) {
                    int j = random.nextInt(i + 1);
                    int temp = elementos[i];
                    elementos[i] = elementos[j];
                    elementos[j] = temp;
                }
                break;
        }
        return elementos;
    }

    /**
     * Embaralha um array usando Fisher-Yates.
     */
    private static void embaralhar(int[] array) {
        Random random = new Random();
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    private static double calcularMedia(double[] valores) {
        double soma = 0;
        for (double v : valores) soma += v;
        return soma / valores.length;
    }

    private static double calcularDesvioPadrao(double[] valores, double media) {
        double somaQuadrados = 0;
        for (double v : valores) {
            somaQuadrados += (v - media) * (v - media);
        }
        return Math.sqrt(somaQuadrados / (valores.length - 1));
    }

    // ===================== TESTE DE WILCOXON =====================

    /**
     * Teste de Wilcoxon simplificado para amostras pareadas.
     * Compara duas distribuições de tempo e indica se há diferença significativa.
     */
    private static void testeWilcoxon(String nome, double[] amostra1, double[] amostra2) {
        int n = amostra1.length;
        double[] diferencas = new double[n];
        double[] absdiferencas = new double[n];

        // Calcular diferenças
        int nNaoZero = 0;
        for (int i = 0; i < n; i++) {
            diferencas[i] = amostra1[i] - amostra2[i];
            if (Math.abs(diferencas[i]) > 1e-10) {
                absdiferencas[nNaoZero] = Math.abs(diferencas[i]);
                nNaoZero++;
            }
        }

        if (nNaoZero == 0) {
            System.out.printf("  %s: Sem diferença (todas as diferenças são zero)%n", nome);
            return;
        }

        // Rankear as diferenças absolutas
        int[] indices = new int[nNaoZero];
        for (int i = 0; i < nNaoZero; i++) indices[i] = i;

        // Bubble sort simples para ranking (suficiente para 100 elementos)
        for (int i = 0; i < nNaoZero - 1; i++) {
            for (int j = 0; j < nNaoZero - 1 - i; j++) {
                if (absdiferencas[indices[j]] > absdiferencas[indices[j + 1]]) {
                    int temp = indices[j];
                    indices[j] = indices[j + 1];
                    indices[j + 1] = temp;
                }
            }
        }

        double[] ranks = new double[nNaoZero];
        for (int i = 0; i < nNaoZero; ) {
            int j = i;
            while (j < nNaoZero - 1 && Math.abs(absdiferencas[indices[j]] - absdiferencas[indices[j + 1]]) < 1e-10) {
                j++;
            }
            double avgRank = (i + 1 + j + 1) / 2.0;
            for (int k = i; k <= j; k++) {
                ranks[indices[k]] = avgRank;
            }
            i = j + 1;
        }

        // Calcular W+ e W-
        double wPositivo = 0;
        double wNegativo = 0;
        int idx = 0;
        for (int i = 0; i < n; i++) {
            if (Math.abs(diferencas[i]) > 1e-10) {
                if (diferencas[i] > 0) {
                    wPositivo += ranks[idx];
                } else {
                    wNegativo += ranks[idx];
                }
                idx++;
            }
        }

        double w = Math.min(wPositivo, wNegativo);

        // Aproximação normal para n >= 20
        double mediaW = nNaoZero * (nNaoZero + 1) / 4.0;
        double dpW = Math.sqrt(nNaoZero * (nNaoZero + 1) * (2 * nNaoZero + 1) / 24.0);
        double z = (w - mediaW) / dpW;

        // p-valor aproximado (bilateral)
        double pValor = 2 * (1 - phi(Math.abs(z)));

        String significancia;
        if (pValor < 0.001) significancia = "*** (p < 0.001)";
        else if (pValor < 0.01) significancia = "**  (p < 0.01)";
        else if (pValor < 0.05) significancia = "*   (p < 0.05)";
        else significancia = "ns  (p >= 0.05)";

        System.out.printf("  %s: W+=%.1f, W-=%.1f, W=%.1f, z=%.4f, p=%.6f %s%n",
                nome, wPositivo, wNegativo, w, z, pValor, significancia);
    }

    /**
     * Função de distribuição acumulada da normal padrão (aproximação).
     */
    private static double phi(double x) {
        double t = 1.0 / (1.0 + 0.2316419 * Math.abs(x));
        double d = 0.3989422804014327;
        double p = d * Math.exp(-x * x / 2.0) *
                (t * (0.3193815 + t * (-0.3565638 + t * (1.781478 + t * (-1.821256 + t * 1.330274)))));
        return x > 0 ? 1.0 - p : p;
    }

    private static void imprimirLinha(String nome, double[] dadosCrescente, double[] dadosDecrescente) {
        double mediaCre = calcularMedia(dadosCrescente);
        double dpCre = calcularDesvioPadrao(dadosCrescente, mediaCre);
        double mediaDec = calcularMedia(dadosDecrescente);
        double dpDec = calcularDesvioPadrao(dadosDecrescente, mediaDec);

        System.out.printf("%-35s | %10.4f+/-%-10.4f | %10.4f+/-%-10.4f%n",
                nome, mediaCre, dpCre, mediaDec, dpDec);
    }
}
