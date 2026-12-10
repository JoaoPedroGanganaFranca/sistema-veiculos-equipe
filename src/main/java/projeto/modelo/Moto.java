package projeto.modelo;

public class Moto extends Veiculo {

    private int cilindradas;

    public Moto(String marca, int ano, int cilindradas) {
        super(marca, ano);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    @Override
    public void acelerar() {
        System.out.println("A moto " + getMarca() + " (" + cilindradas + "cc) está cortando giro e acelerando rápido!");
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Moto -> Marca: " + getMarca() + " | Ano: " + getAno() + " | Cilindradas: " + cilindradas + "cc");
    }

    @Override
    public String toString() {
        return "Moto{marca='" + getMarca() + "', ano=" + getAno() + ", cilindradas=" + cilindradas + "}";
    }
}
