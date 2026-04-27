import javax.swing.JFrame;

public class ProgramaPrincipal {
    int x;
    int y;
    int talla;

    public ProgramaPrincipal() {
    }

    public static void main(String[] var0) {
        JFrame var1 = new JFrame("Dibujo de Paisaje");
        var1.setSize(600, 600);
        var1.setDefaultCloseOperation(3);
        var1.add(new DibujoPaisaje());
        var1.setVisible(true);
    }
}

