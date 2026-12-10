package projeto;

import java.util.ArrayList;
import java.util.List;
import projeto.modelo.Carro;
import projeto.modelo.Moto;
import projeto.modelo.Veiculo;

public class Main {
    public static void main(String[] args) {
        List<Veiculo> frota = new ArrayList<>();

        Carro carro1 = new Carro("Honda City", 2023, 4);
        Moto moto1 = new Moto("Yamaha MT-07", 2024, 689);

        frota.add(carro1);
        frota.add(moto1);

        System.out.println("=== DEMONSTRAÇÃO DE POLIMORFISMO ===\n");

        for (Veiculo veiculo : frota) {
            veiculo.exibirInformacoes();
            veiculo.acelerar();
            System.out.println("Representação toString: " + veiculo);
            System.out.println("--------------------------------------------------");
        }
    }
}
