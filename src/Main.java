import com.eventos.DiaDaSemana;
import com.eventos.Evento;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Main {

    public static void main(String[] args) {

        LocalDateTime agora = LocalDateTime.now();

        Evento evento = new Evento("Feira", agora, DiaDaSemana.SEGUNDA);

        evento.exibirEvento();

        LocalDateTime novaData = agora.plusDays(5);
        System.out.println("Nova data após 5 dias: " + novaData.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));

        ZoneId sp = ZoneId.of("America/Sao_Paulo");
        ZonedDateTime spDateTime = novaData.atZone(ZoneId.systemDefault()).withZoneSameInstant(sp);
        System.out.println("Data/Hora em São Paulo: " + spDateTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));

        ZoneId gmt = ZoneId.of("GMT");
        ZonedDateTime gmtDateTime = novaData.atZone(ZoneId.systemDefault()).withZoneSameInstant(gmt);
        System.out.println("Data/Hora em GMT: " + gmtDateTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
    }
}
