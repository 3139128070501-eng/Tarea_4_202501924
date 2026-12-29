package tarea4;

/**
 *
 * @author 50253
 */
import java.util.Random;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Tarea4 extends Thread {

    public JLabel competidor;
    public String piloto;
    public int coordenadaMeta;
    public GUI ventana;
    public Random azar = new Random();

    public Tarea4(JLabel competidor, String piloto, int coordenadaMeta, GUI ventana) {
        this.competidor = competidor;
        this.piloto = piloto;
        this.coordenadaMeta = coordenadaMeta;
        this.ventana = ventana;
    }

    @Override
    public void run() {
        while (competidor.getX() + competidor.getWidth() < coordenadaMeta) {
            int salto = azar.nextInt(11) + 2;
            int actualX = competidor.getX();
            int siguienteX = actualX + salto;

            if (siguienteX > coordenadaMeta - competidor.getWidth()) {
                siguienteX = coordenadaMeta - competidor.getWidth();
            }

            final int xFinal = siguienteX;
            SwingUtilities.invokeLater(() -> competidor.setLocation(xFinal, competidor.getY()));

            try {
                int pausa = azar.nextInt(51) + 30;
                Thread.sleep(pausa);
            } catch (InterruptedException ex) {
                return;
            }
        }

        if (ventana.registrarGanador(piloto)) {
            SwingUtilities.invokeLater(() ->
                JOptionPane.showMessageDialog(ventana, "¡El ganador es " + piloto + "!")
            );
        }
    }
}