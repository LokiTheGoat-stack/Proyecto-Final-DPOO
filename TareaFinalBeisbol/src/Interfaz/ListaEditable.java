package Interfaz;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JSplitPane;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Dimension;
import javax.swing.JList;

public class ListaEditable extends JPanel {
	
	JLabel lblTitulo = new JLabel("Titulo");
	JSplitPane panelBotones = new JSplitPane();
	JButton btnAnnadir = new JButton("A\u00F1adir");
	JButton btnEliminar = new JButton("Eliminar");
	JList<String> lista = new JList<String>();
	
	public ListaEditable() {
		setLayout(new BorderLayout(0, 0));
		
		lblTitulo.setPreferredSize(new Dimension(57, 25));
		lblTitulo.setMinimumSize(new Dimension(57, 25));
		lblTitulo.setAlignmentX(0.5f);
		add(lblTitulo, BorderLayout.NORTH);
		
		panelBotones.setAlignmentY(1.0f);
		add(panelBotones, BorderLayout.SOUTH);
		
		panelBotones.setLeftComponent(btnAnnadir);
		panelBotones.setRightComponent(btnEliminar);
		
		add(lista, BorderLayout.CENTER);
	}
	
	public void setTitulo(String titulo){
		lblTitulo.setText(titulo);
	}
}
