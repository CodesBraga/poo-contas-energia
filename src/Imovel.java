import java.util.ArrayList;
import java.util.List;

public class Imovel {
    private int codigo;
    private int ultimoMes;
    private List<ContaEnergia> contas = new ArrayList<>();

    public Imovel(int codigo) {
        this.codigo = codigo;
    }

    private int numeroMes(ContaEnergia conta) {
        return conta.getAno() * 12 + conta.getMes();
    }

    public void cadastrarConta(ContaEnergia conta) {
        if (conta.getMes() < 1 || conta.getMes() > 12 || conta.getAno() < 1) {
            System.out.println("Mês ou ano inválido.");
            return;
        }
        if (!conta.leiturasValidas()) {
            System.out.println("Leituras inválidas.");
            return;
        }

        int mes = numeroMes(conta);
        if (mes < ultimoMes - 11) {
            System.out.println("Conta fora do período de 12 meses.");
            return;
        }
        for (ContaEnergia cadastrada : contas) {
            if (numeroMes(cadastrada) == mes) {
                System.out.println("Esse mês já tem uma conta cadastrada.");
                return;
            }
        }

        if (mes > ultimoMes) {
            ultimoMes = mes;
        }

        List<ContaEnergia> contasDoPeriodo = new ArrayList<>();
        for (ContaEnergia cadastrada : contas) {
            if (numeroMes(cadastrada) >= ultimoMes - 11) {
                contasDoPeriodo.add(cadastrada);
            }
        }
        contasDoPeriodo.add(conta);
        contas = contasDoPeriodo;
    }

    public float media() {
        if (contas.isEmpty()) {
            return 0;
        }

        float total = 0;
        for (ContaEnergia conta : contas) {
            total = total + conta.calcularValor();
        }
        return total / contas.size();
    }

    public ContaEnergia contaMaisCara() {
        if (contas.isEmpty()) {
            return null;
        }

        ContaEnergia maior = contas.get(0);
        for (int i = 1; i < contas.size(); i++) {
            maior = maior.maisCara(contas.get(i));
        }
        return maior;
    }

    public void relatorioAnual() {
        System.out.println("Contas dos últimos 12 meses do imóvel " + codigo);
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }

        for (ContaEnergia conta : contas) {
            System.out.println(conta.resumo());
        }
        System.out.println("Conta mais cara: " + contaMaisCara().resumo());
    }

    public void relatorioAcimaDaMedia() {
        float valorMedio = media();
        System.out.println("Média do imóvel " + codigo + ": R$ " + valorMedio);
        System.out.println("Contas acima da média");

        boolean encontrou = false;
        for (ContaEnergia conta : contas) {
            if (conta.calcularValor() > valorMedio) {
                System.out.println(conta.resumo());
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhuma conta acima da média.");
        }
    }
}
