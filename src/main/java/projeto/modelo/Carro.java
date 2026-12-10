package projeto.modelo;

public class Carro extends Veiculo {

    private int quantidadePortas;

    public Carro(String marca, int ano, int quantidadePortas) {
        super(marca, ano);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    @Override
    public void acelerar() {
        System.out.println("O carro " + getMarca() + " está acelerando suavemente no asfalto!");
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Carro -> Marca: " + getMarca() + " | Ano: " + getAno() + " | Portas: " + quantidadePortas);
    }

    @Override
    public String toString() {
        return "Carro{marca='" + getMarca() + "', ano=" + getAno() + ", quantidadePortas=" + quantidadePortas + "}";
    }
}
