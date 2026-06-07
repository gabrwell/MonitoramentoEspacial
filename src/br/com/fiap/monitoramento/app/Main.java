package br.com.fiap.monitoramento.app;

import br.com.fiap.monitoramento.modelo.DadosMissao;
import br.com.fiap.monitoramento.modelo.propulsao.PropulsaoQuimica;
import br.com.fiap.monitoramento.modelo.sensores.SensorTemperatura;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        DadosMissao dados = new DadosMissao("1234", 5);
        dados.setTrajetoria("Terra -> Marte");
        dados.setCoordenadas("X: 145.22, Y: 89.11, Z: -12.4", "1234");

        SensorTemperatura sensorTemp = new SensorTemperatura();
        PropulsaoQuimica motorPrincipal = new PropulsaoQuimica(100.0);

        boolean executando = true;

        while (executando) {
            System.out.println("\n=== PLATAFORMA DE MONITORAMENTO ESPACIAL ===");
            System.out.println("1. Verificar Sensores");
            System.out.println("2. Controlar Propulsão");
            System.out.println("3. Gerenciar Dados da Missão");
            System.out.println("4. Exibir Status Completo");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("\n--- Lendo Sensores ---");
                    sensorTemp.lerValor();
                    break;

                case 2:
                    System.out.println("\n--- Controle de Propulsão ---");
                    System.out.print("Deseja ligar o motor? (S/N): ");
                    String ligar = scanner.nextLine();
                    if (ligar.equalsIgnoreCase("S")) {
                        motorPrincipal.ligarMotor();
                        System.out.print("Digite a potência (0 a 100): ");
                        double potencia = scanner.nextDouble();
                        motorPrincipal.acelerar(potencia);
                    } else {
                        motorPrincipal.desligarMotor();
                    }
                    break;

                case 3:
                    System.out.println("\n--- Dados da Missão ---");
                    System.out.print("Digite o nível atual de combustível (0 a 100): ");
                    double combustivel = scanner.nextDouble();
                    // O setter já cuida do alerta de combustível < 20%
                    dados.setNivelCombustivel(combustivel);
                    break;

                case 4:
                    System.out.print("\nDigite a senha de acesso (Dica: 1234): ");
                    String senha = scanner.nextLine();
                    dados.exibirStatusGeral(senha);
                    break;

                case 0:
                    executando = false;
                    System.out.println("Encerrando sistemas... Boa viagem espacial! [cite: 184]");
                    break;

                default:
                    System.out.println("Opção invál ida!");
            }
        }
        scanner.close();
    }
}

