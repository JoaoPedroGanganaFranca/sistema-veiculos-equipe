package projeto;

import projeto.modelo.Veiculo;

public class Main {
    public static void main(String[] args) {
        Veiculo veiculoGenerico = new Veiculo("Genérica", 2024);
        veiculoGenerico.exibirInformacoes();
        veiculoGenerico.acelerar();
    }
}