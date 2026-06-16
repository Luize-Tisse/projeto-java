# Projeto Java - CRUD Pessoas e Endereços (POO)

Software de console em Java que cadastra **Pessoas** (Cliente, Fornecedor ou ambos) e seus **Endereços**, com persistência em arquivos texto (CSV), menus carregados de arquivos `.txt` e log de operações.

## Estrutura

```
projeto-java/
├── src/
│   ├── Main.java
│   ├── model/        (Pessoa, Endereco, TipoPessoa, TipoEndereco)
│   ├── service/      (PessoaService, EnderecoService)
│   └── util/         (Arquivo, Log, Menu, Entrada)
├── menus/            (menus em .txt lidos em tempo de execução)
├── dados/            (criado em tempo de execução: pessoas.csv, enderecos.csv)
└── log/              (criado em tempo de execução: operacoes.log)
```

## Como compilar e executar (Windows)

```bat
compilar.bat
executar.bat
```

Ou manualmente:

```bat
javac -d bin src\*.java src\model\*.java src\service\*.java src\util\*.java
java -cp bin Main
```

Requer **JDK 8+** instalado e `javac`/`java` no PATH.

## Princípios de POO aplicados

- **Encapsulamento**: atributos privados com getters/setters em `Pessoa` e `Endereco`.
- **Herança**: `Pessoa` e `Endereco` herdam de `EntidadeBase` (campo `codigo`).
- **Abstração**: `EntidadeBase` é classe abstrata; serviços expõem operações de alto nível.
- **Polimorfismo**: método `toString()` sobrescrito; `enum TipoPessoa` com comportamento.

## Funcionalidades

- CRUD de Pessoas (criar, listar, buscar, atualizar, excluir).
- CRUD de Endereços vinculados a uma Pessoa.
- Filtro/ordenação simples na listagem (por nome).
- Validações básicas de entrada (campos obrigatórios, CEP numérico).
- Toda escrita registrada em `log/operacoes.log`.
