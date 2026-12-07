public class ContaEnergia {
    private int mes;
    private int ano;
    private int leituraAnterior;
    private int leituraAtual;

    public ContaEnergia(int mes, int ano, int leituraAnterior, int leituraAtual) {
        this.mes = mes;
        this.ano = ano;
        this.leituraAnterior = leituraAnterior;
        this.leituraAtual = leituraAtual;
    }

    public int getMes() {
        return mes;
    }

    public int getAno() {
        return ano;
    }

    public boolean leiturasValidas() {
        return leituraAnterior >= 0 && leituraAtual >= leituraAnterior;
    }

    public int consumo() {
        return leituraAtual - leituraAnterior;
    }

    public float calcularValor() {
        float valorConsumo = consumo() * 0.92f;
        if (consumo() < 90) {
            return valorConsumo;
        }

        float iluminacao = valorConsumo * 0.025f;
        float subtotal = valorConsumo + iluminacao;
        float icms = subtotal * 0.22f;
        return subtotal + icms;
    }

    public ContaEnergia maisCara(ContaEnergia outra) {
        if (outra.calcularValor() > calcularValor()) {
            return outra;
        }
        return this;
    }

    public String resumo() {
        return mes + "/" + ano + " | " + consumo() + " kWh | R$ " + calcularValor();
    }
}
