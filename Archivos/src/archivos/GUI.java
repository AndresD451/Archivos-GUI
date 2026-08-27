/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package archivos;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author user
 */
public class GUI extends JFrame {
   
    private JTextField campoRuta;
    private JTextField campoBusqueda;
    private JTextArea areaResultados;
    private AnalizarFiles analizador;
    
    public GUI(){
        analizador = new AnalizarFiles();
        construirVentana();
    }
    
    
    private void construirVentana(){
        setTitle("ARCHIVOS");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JPanel panelEntradas = new JPanel (new FlowLayout(FlowLayout.LEFT));
        
        panelEntradas.add(new JLabel("Ruta:"));
        campoRuta = new JTextField(20);
        panelEntradas.add(campoRuta);
        
        panelEntradas.add(new JLabel ("Buscar:"));
        campoBusqueda = new JTextField(20);
        panelEntradas.add(campoBusqueda);
        
        JButton btnAnalizar = new JButton ("Analizar");
        JButton btnBuscar = new JButton ("Buscar");
        panelEntradas.add(btnAnalizar);
        panelEntradas.add(btnBuscar);
        
        
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED,Font.PLAIN,12));
        
        add(panelEntradas, BorderLayout.NORTH);
        add (new JScrollPane(areaResultados), BorderLayout.CENTER);
        
        btnAnalizar.addActionListener(e -> ejecutarAnalisis());
        btnBuscar.addActionListener(e -> ejecutarBusqueda());
        
    }
    
    
    
private void ejecutarAnalisis(){
    String ruta = campoRuta.getText().trim();
    
    if (!analizador.Valido(ruta)){
        JOptionPane.showMessageDialog(this, "Ruta ingresada no existe o no es valido", "ERROR", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    ContadorFiles contador = new ContadorFiles();
    analizador.analisis(new File(ruta), contador);
    
    areaResultados.setText("TXT: " +contador.getContadorTxt() + "archivos\n"
     + "JAVA: " +contador.getContadorJava() + "archivos\n"
     + "PDF: " + contador.getContadorPdf() + "archivos\n"
     + "OTROS: " +contador.getContadorOtros() + "archivos\n"
    );
}

private void ejecutarBusqueda(){
    String ruta = campoRuta.getText().trim();
    String texto = campoBusqueda.getText().trim();
    
    if (!analizador.Valido(ruta)){
        JOptionPane.showMessageDialog(this, "Ruta ingresada no existe o no es valido", "ERROR", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    List<String> resultados = new ArrayList<>();
    analizador.buscar(new File(ruta), texto, resultados);
    
    if (resultados.isEmpty())
        areaResultados.setText("Archivos no encontados");
    else{
        StringBuilder sb = new StringBuilder();
        for (String r : resultados){
            sb.append(r).append("\n");
        }
        areaResultados.setText(sb.toString());
    }
    
}


    
    
}
