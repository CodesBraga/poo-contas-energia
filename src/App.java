public class App {
    public static void main(String[] args) {
        Imovel casa = new Imovel(21);
        casa.cadastrarConta(new ContaEnergia(12, 2025, 850, 930));
        casa.cadastrarConta(new ContaEnergia(1, 2026, 930, 1019));
        casa.cadastrarConta(new ContaEnergia(2, 2026, 1019, 1109));
        casa.cadastrarConta(new ContaEnergia(3, 2026, 1109, 1244));
        casa.cadastrarConta(new ContaEnergia(4, 2026, 1244, 1354));
        casa.cadastrarConta(new ContaEnergia(5, 2026, 1354, 1440));
        casa.cadastrarConta(new ContaEnergia(6, 2026, 1440, 1567));
        casa.cadastrarConta(new ContaEnergia(7, 2026, 1567, 1681));
        casa.cadastrarConta(new ContaEnergia(8, 2026, 1681, 1783));
        casa.cadastrarConta(new ContaEnergia(9, 2026, 1783, 1867));
        casa.cadastrarConta(new ContaEnergia(10, 2026, 1867, 1998));
        casa.cadastrarConta(new ContaEnergia(11, 2026, 1998, 2150));

        Imovel apartamento = new Imovel(34);
        apartamento.cadastrarConta(new ContaEnergia(9, 2026, 460, 537));
        apartamento.cadastrarConta(new ContaEnergia(10, 2026, 537, 627));
        apartamento.cadastrarConta(new ContaEnergia(11, 2026, 627, 710));
        apartamento.cadastrarConta(new ContaEnergia(12, 2026, 710, 808));

        casa.relatorioAnual();
        casa.relatorioAcimaDaMedia();
        System.out.println();
        apartamento.relatorioAnual();
        apartamento.relatorioAcimaDaMedia();
    }
}
