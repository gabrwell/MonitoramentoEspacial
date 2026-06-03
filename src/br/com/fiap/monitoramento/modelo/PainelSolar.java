package br.com.fiap.monitoramento.modelo;

public class PainelSolar extends ComponenteEspacial{
    private double nivelEficiencia;

    public PainelSolar(int id, String nome, String status, double temperatura, double nivelEficiencia) {
        super(id, nome, status, temperatura);
        this.nivelEficiencia = nivelEficiencia;
    }


    @Override
    public void realizarManutenção() {
        System.out.println("Iniciando manutenção no " + this.nome + "...");

        this.temperatura = 20.0;
        this.status = "Em manutenção";

        this.nivelEficiencia = 100.0; // Restaura o painel

        System.out.println("Manutenção concluída. Temperatura estabilizada e eficiência em 100%.");
        this.status = "Ligado";
    }

    public double getNivelEficiencia() {
        return nivelEficiencia;
    }
}

