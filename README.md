# Desafio: Abstraindo um Bootcamp Usando Orientação a Objetos em Java

> Projeto de aprendizagem em **Programação Orientada a Objetos (POO)** com Java, desenvolvido através da plataforma [Digital Innovation One](https://web.digitalinnovation.one/).

## Visão Geral

Este projeto implementa um sistema de **gerenciamento de bootcamp** que permite:
- ✅ Criar cursos e mentorias
- ✅ Inscrever desenvolvedores em bootcamps
- ✅ Rastrear progresso através de conteúdos
- ✅ Calcular experiência (XP) ganha
- ✅ Validar dados com regras de negócio

## Objetivos do Desafio

O projeto pratica os **4 pilares da POO**:

| Conceito | Descrição | Implementação |
|----------|-----------|--------------|
| **Abstração** | Simplificar complexidade modelando apenas características relevantes | Classe abstrata `Conteudo` com método abstrato `calcularXp()` |
| **Encapsulamento** | Proteger dados internos com visibilidade controlada | Atributos `private` com `getters`/`setters` validados |
| **Herança** | Reutilizar código através da hierarquia de classes | `Curso` e `Mentoria` herdam de `Conteudo` |
| **Polimorfismo** | Permitir diferentes implementações da mesma interface | Cada subclasse implementa `calcularXp()` diferentemente |

## Estrutura do Projeto

```
desafio-poo-java-dio-accenture/
├── src/
│   ├── Main.java                          # Classe com método main
│   └── br/com/dio/desafio/dominio/
│       ├── Conteudo.java                  # Classe abstrata base
│       ├── Curso.java                     # Conteúdo do tipo Curso
│       ├── Mentoria.java                  # Conteúdo do tipo Mentoria
│       ├── Dev.java                       # Desenvolvedor (aluno)
│       └── Bootcamp.java                  # Gerenciador de bootcamp
├── README.md                              # Este arquivo
└── desafio-dio-POO.iml                    # Arquivo de projeto IDE
```

## Modelo de Classes

### Hierarquia de Herança

```
┌─────────────────────┐
│    Conteudo         │ (abstrata)
│  - titulo           │
│  - descricao        │
│  + calcularXp()     │ (abstrato)
└──────────┬──────────┘
           │
    ┌──────┴──────┐
    │             │
 Curso        Mentoria
 - cargaHoraria  - data
```

### Relacionamentos

```
Bootcamp (1) ──── (muitos) Conteudo
    │
    │
    └── (muitos) Dev

Dev (1) ──── (muitos) Conteudo
    (inscritos/concluídos)
```

## Como Usar

### Pré-requisitos
- **Java 8+** (testado com Java 21)
- IDE com suporte a Java (VS Code, IntelliJ IDEA, Eclipse, etc.)

### Compilação

```bash
# Compilar o projeto
javac -d bin src/Main.java src/br/com/dio/desafio/dominio/*.java

# Ou usar a IDE para compilar automaticamente
```

### Execução

```bash
# Executar o programa
java -cp bin Main
```

### Saída Esperada

```
Conteúdos Inscritos Kelvya:[Curso{titulo='Curso Java', descricao='Exemplo de descrição do curso Java', cargaHoraria=8}, 
Mentoria{titulo='Mentoria de Java', descricao='Exemplo de descrição da mentoria de Java', data=2026-01-27}]
--
Conteúdos Inscritos Kelvya:[]
Conteúdos Concluídos Kelvya:[Curso{...}, Mentoria{...}]
XP:100

Dev{nome='Lucas', conteudosInscritos=0, conteudosConcluidos=3, XP Total=140}
```

## Exemplo de Código

```java
// Criar conteúdos
Curso curso = new Curso();
curso.setTitulo("Java Fundamentals");
curso.setDescricao("Aprenda os fundamentos de Java");
curso.setCargaHoraria(10);

Mentoria mentoria = new Mentoria();
mentoria.setTitulo("Mentoria de Java");
mentoria.setData(LocalDate.now());

// Criar bootcamp
Bootcamp bootcamp = new Bootcamp();
bootcamp.setNome("Bootcamp Java Developer");
bootcamp.getConteudos().add(curso);
bootcamp.getConteudos().add(mentoria);

// Inscrever dev
Dev dev = new Dev();
dev.setNome("João Silva");
dev.inscreverBootcamp(bootcamp);

// Progredir
dev.progredir(); // Conclui primeiro conteúdo
System.out.println("XP Total: " + dev.calcularTotalXp()); // 80

// Ver resumo
System.out.println(dev); // Dev{nome='João Silva', ...}
```

## Conceitos Principais

### Classe Abstrata `Conteudo`
- Define contrato para todos os conteúdos
- Força implementação de `calcularXp()`
- Agrupa comportamento comum (título, descrição)

### Classe `Curso`
- Herda de `Conteudo`
- XP = `cargaHoraria × 10`
- Exemplo: Curso de 8 horas = 80 XP

### Classe `Mentoria`
- Herda de `Conteudo`
- XP = `10 + 20 = 30` (bônus fixo)
- Armazena data de realização

### Classe `Dev`
- Gerencia inscrições e progresso
- Implementa `equals()` e `hashCode()` para comparação
- Calcula XP total através de Streams

### Classe `Bootcamp`
- Agrupa conteúdos e devs
- Define período fixo de 45 dias
- Utiliza `LinkedHashSet` para manter ordem

## Melhorias Implementadas

- ✅ **Validação de entrada** em todos os setters
- ✅ **Javadoc completo** em classes e métodos
- ✅ **toString()** para debugging melhorado
- ✅ **Constantes nomeadas** (ex: `DIAS_DURACAO_PADRAO`)
- ✅ **Tratamento de nulos** e verificações de estado
- ✅ **Uso de Streams API** para operações funcionais

## Tecnologias Utilizadas

- **Linguagem**: Java 8+
- **Paradigma**: Programação Orientada a Objetos (POO)
- **API**: Java Collections, java.time.LocalDate, Streams

## Conceitos Aplicados

| Tópico | Detalhes |
|--------|----------|
| **Abstração** | Classe abstrata com método abstrato |
| **Encapsulamento** | Atributos private com getters/setters validados |
| **Herança** | Herança single com `extends` |
| **Polimorfismo** | Sobrescrita de métodos (override) |
| **Coleções** | HashSet, LinkedHashSet, Optional |
| **Streams** | map(), filter(), findFirst(), sum() |
| **Imutabilidade** | Campos `final` (dataInicial, dataFinal) |
| **Comparação** | implements equals() e hashCode() |

## O Que Aprendi

- ✅ Abstrair e modelar domínios de negócio
- ✅ Projetar hierarquias de classes eficientes
- ✅ Implementar validação de dados
- ✅ Usar coleções apropriadas (Set vs List)
- ✅ Aplicar padrões de design simples
- ✅ Documentar código com Javadoc
- ✅ Programação funcional com Streams

## Licença

Projeto educacional baseado no desafio da Digital Innovation One.

## Autor

Desenvolvido como exercício de aprendizagem em POO com Java.
