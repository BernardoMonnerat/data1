package entities;

import enums.DiaDaSemana;

import java.time.LocalDateTime;

public class Eventos {

    private String name;
    private LocalDateTime dataHora;
    private DiaDaSemana diaDaSemana;


    public Eventos(String name, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.name = name;
        this.dataHora = dataHora;
        this.diaDaSemana = diaDaSemana;
    }

    public String exibirEvento(){
        return "Evento: " + name + "\nData do evento: " +dataHora+ "\nDia: " + diaDaSemana;


    }

}

