# Diagrama de classes

```mermaid
classDiagram
    class ContaEnergia {
        -int mes
        -int ano
        -int leituraAnterior
        -int leituraAtual
        +ContaEnergia(int mes, int ano, int leituraAnterior, int leituraAtual)
        +getMes() int
        +getAno() int
        +leiturasValidas() boolean
        +consumo() int
        +calcularValor() float
        +maisCara(ContaEnergia outra) ContaEnergia
        +resumo() String
    }

    class Imovel {
        -int codigo
        -int ultimoMes
        -List~ContaEnergia~ contas
        +Imovel(int codigo)
        -numeroMes(ContaEnergia conta) int
        +cadastrarConta(ContaEnergia conta) void
        +media() float
        +contaMaisCara() ContaEnergia
        +relatorioAnual() void
        +relatorioAcimaDaMedia() void
    }

    class App {
        +main(String[] args) void$
    }

    Imovel "1" o-- "0..12" ContaEnergia
    App ..> Imovel
    App ..> ContaEnergia
```
