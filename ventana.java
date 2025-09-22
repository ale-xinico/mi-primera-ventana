import javax.swing.*;

class ventana{
    public static void main(String[] args){
        JFrame frame = new JFrame("Mi_primera_ventana");
        frame.setSize(700, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JButton boton = new JButton("Saludar");
        boton.setBounds(270, 120, 200, 50);
        frame.add(boton);

        boton.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "¡Hola!");
        });

        frame.setVisible(true);
    }

}