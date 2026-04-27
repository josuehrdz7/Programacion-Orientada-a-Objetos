import javax.swing.*;
import java.awt.*;

public class DibujoPaisaje extends JPanel {

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Arbol arbol1 = new Arbol(100, 100, 50);
        Arbol arbol2 = new Arbol(400, 50, 50);

        arbol1.dibujar(g);
        arbol2.dibujar(g);
    }
}