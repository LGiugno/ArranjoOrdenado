# ArranjoOrdenado - Experimento Científico

Estrutura de dados ArranjoOrdenado com suporte a ordenação crescente e decrescente, incluindo experimento científico sobre as operações de inserção e exclusão.

## Estrutura do Projeto

```
src/
├── main/java/
│   ├── ArranjoOrdenado.java    # Estrutura de dados
│   └── Experimento.java        # Experimento científico (inserção, exclusão, Wilcoxon)
└── test/java/
    └── ArranjoOrdenadoTest.java # Testes unitários (JUnit 5)

ArranjoOrdenado_Apresentacao.pptx  # Apresentação com resultados
```

## Como Compilar e Executar

### Pré-requisitos
- Java 17+ (JDK)
- JUnit 5 (para testes)

### Compilar
```bash
mkdir -p build
javac -d build src/main/java/ArranjoOrdenado.java src/main/java/Experimento.java
```

### Executar o Experimento
```bash
java -cp build Experimento
```

### Executar Testes (com JUnit 5 no classpath)
```bash
javac -cp build:junit-platform-console-standalone-1.10.0.jar -d build src/test/java/ArranjoOrdenadoTest.java
java -jar junit-platform-console-standalone-1.10.0.jar --class-path build --scan-classpath
```

## Metodologia

- **Capacidade**: 100.000 elementos
- **Execuções**: 100 por cenário
- **Medição**: `System.nanoTime()`
- **Estatísticas**: Média, Desvio Padrão, Teste de Wilcoxon

## Cenários Testados

### Inserção
| Cenário | Descrição |
|---------|-----------|
| Crescente | Elementos inseridos de 1 a N |
| Decrescente | Elementos inseridos de N a 1 |
| Aleatória | Elementos em ordem aleatória (Fisher-Yates) |

### Exclusão
Mesmos cenários de preenchimento, com exclusão de todos os 100.000 elementos.

## Autor
Estrutura de Dados - Trabalho 01
