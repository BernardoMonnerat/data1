package program;

import entities.Eventos;
import enums.DiaDaSemana;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Program {

    static void main(String[] args) {

        LocalDateTime agora = LocalDateTime.now();

        Eventos e1 = new Eventos("Casamento", agora, DiaDaSemana.Terça);

        System.out.println(e1.exibirEvento());

        Eventos e2 = new Eventos("Casamento", agora.plusDays(5), DiaDaSemana.Domingo);
        System.out.println(e2.exibirEvento());

        ZonedDateTime agoraLocal = agora.atZone(ZoneId.systemDefault());
        ZonedDateTime spZone = agoraLocal.withZoneSameInstant(ZoneId.of("America/Sao_Paulo"));

        Eventos e1Modificado = new Eventos("Casamento", agora, DiaDaSemana.Terça);
        System.out.println(e1Modificado.exibirEvento());

        LocalDateTime dataSp = agora.plusDays(5)
                .atZone(ZoneId.systemDefault())
                .withZoneSameInstant(ZoneId.of("America/Sao_Paulo"))
                .toLocalDateTime();

        Eventos e2Modificado = new Eventos("Casamento", dataSp, DiaDaSemana.Domingo);
        System.out.println(e2Modificado.exibirEvento());
    }
}
