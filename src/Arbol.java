import java.awt.*;

public class Arbol {
    private int X;
    private int Y;
    private int tamano;

    public Arbol(int X, int Y, int tamano){
        this.X = X;
        this.Y = Y;
        this.tamano = tamano;
    }

    public void dibujar(Graphics g){
        Graphics2D g2d = (Graphics2D) g;


        g2d.setColor(Color.GREEN);
        g2d.drawOval(X, Y, tamano, tamano);
        g2d.drawOval(X-20, Y+20, tamano, tamano);
        g2d.drawOval(X-20, Y-20, tamano, tamano);
        g2d.drawOval(X-30, Y, tamano, tamano);


        Color cafe = new Color(177, 120, 84);
        g2d.setColor(cafe);
        g2d.drawRect(X-5, Y+10, tamano-40, tamano+50);
    }
}