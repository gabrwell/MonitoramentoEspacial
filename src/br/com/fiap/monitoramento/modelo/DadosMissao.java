package br.com.fiap.monitoramento.modelo;

public class DadosMissao {
    private String coordenadas;
    private String codigoAcesso;
    private double nivelCombustivel;
    private int numeroTripulantes;
    private String trajetoria; // Novo atributo exigido no PDF

    public DadosMissao(String codigoAcesso, int numeroTripulantes) {
        this.codigoAcesso = codigoAcesso;
        this.setNumeroTripulantes(numeroTripulantes);
        this.nivelCombustivel = 100.0;
        this.trajetoria = "Aguardando definição"; // Valor inicial
        this.coordenadas = "Aguardando sincronização de GPS";
    }

    public String getCoordenadas(String tentativaSenha) {
        if (this.codigoAcesso.equals(tentativaSenha)) {
            return coordenadas;
        } else {
            return "Acesso Negado: Senha incorreta.";
        }
    }

    public void setCoordenadas(String coordenadas, String tentativaSenha) {
        if (this.codigoAcesso.equals(tentativaSenha)) {
            this.coordenadas = coordenadas;
            System.out.println("Coordenadas atualizadas com sucesso.");
        } else {
            System.out.println("Acesso Negado: Senha incorreta. As coordenadas não foram alteradas.");
        }
    }

    public String getTrajetoria() {
        return trajetoria;
    }

    public void setTrajetoria(String trajetoria) {
        this.trajetoria = trajetoria;
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    public void setNivelCombustivel(double nivelCombustivel) {
        if (nivelCombustivel >= 0 && nivelCombustivel <= 100) {
            this.nivelCombustivel = nivelCombustivel;
            if (this.nivelCombustivel < 20) {
                System.out.println("ALERTA CRÍTICO: Combustível abaixo de 20%!");
            }
        } else {
            System.out.println("Erro: Nível de combustível inválido. Deve estar entre 0 e 100.");
        }
    }

    public int getNumeroTripulantes() {
        return numeroTripulantes;
    }

    public void setNumeroTripulantes(int numeroTripulantes) {
        if (numeroTripulantes > 0) {
            this.numeroTripulantes = numeroTripulantes;
        } else {
            System.out.println("Erro: O número de tripulantes não pode ser zero ou negativo.");
        }
    }

    public void exibirStatusGeral(String tentativaSenha) {
        System.out.println("\n=== STATUS DA MISSÃO ===");
        System.out.println("Tripulantes: " + this.numeroTripulantes);
        System.out.println("Trajetória: " + this.trajetoria);
        System.out.println("Combustível: " + this.nivelCombustivel + "%");

        if (this.codigoAcesso.equals(tentativaSenha)) {
            System.out.println("Coordenadas Atuais: " + this.coordenadas);
        } else {
            System.out.println("Coordenadas Atuais: [ACESSO RESTRITO]");
        }
        System.out.println("========================\n");
    }
}