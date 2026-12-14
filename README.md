# Sistema de Chamados

Sistema de chamados em linha de comando, feito em Java puro como projeto de estudo.

## Funcionalidades

O programa mostra um menu no terminal:

| Opção | Ação |
|-------|------|
| `1` | Abrir chamado: registra a descrição de um problema |
| `2` | Listar chamados: mostra os problemas registrados |
| `0` | Sair |

Os chamados ficam em um array de 10 posições, apenas em memória: ao encerrar o programa, eles são perdidos.

## Requisitos

- JDK instalado (o projeto está configurado com o OpenJDK 27)

Não há dependências externas.

## Como executar

Clone o repositório:

```bash
git clone https://github.com/vrosa2004/sistema-chamados.git
cd sistema-chamados
```

### Pelo terminal

```bash
javac -encoding UTF-8 -d out src/br/com/chamados/Main.java
java -cp out br.com.chamados.Main
```

### Pelo IntelliJ IDEA

1. Em **File > Open**, selecione a pasta `sistema-chamados` (não a pasta que a contém).
2. Abra `src/br/com/chamados/Main.java`.
3. Clique no botão de executar ao lado do método `main`.

## Estrutura

```
sistema-chamados/
├── src/
│   └── br/com/chamados/
│       └── Main.java    # menu e lógica dos chamados
├── .gitignore
└── README.md
```
