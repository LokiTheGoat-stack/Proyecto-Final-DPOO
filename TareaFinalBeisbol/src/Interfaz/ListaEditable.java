package Interfaz;

import javax.swing.JPanel;

import java.awt.BorderLayout;

import javax.swing.DefaultListModel;
import javax.swing.JSplitPane;
import javax.swing.JButton;
import javax.swing.JLabel;

import java.awt.Dimension;

import javax.swing.JList;
import javax.swing.JScrollPane;

import java.awt.Rectangle;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.JScrollBar;
import javax.swing.ScrollPaneConstants;
import java.awt.ComponentOrientation;

public class ListaEditable extends JPanel {

	JLabel lblTitulo = new JLabel("Titulo");
	JButton btnAnnadir = new JButton("A\u00F1adir");
	JButton btnEliminar = new JButton("Eliminar");
	JList<String> lista;
	DefaultListModel<String> modelo;

	private final JPanel panelBotones = new JPanel();

	public ListaEditable() {
		setMaximumSize(new Dimension(10, 10));
		setLayout(new BorderLayout(0, 0));

		lblTitulo.setPreferredSize(new Dimension(57, 25));
		lblTitulo.setMinimumSize(new Dimension(57, 25));
		lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
		add(lblTitulo, BorderLayout.NORTH);

		modelo = new DefaultListModel<>();
		lista = new JList<String>(modelo);
		JScrollPane scrollPane = new JScrollPane(lista);
		scrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		
		add(scrollPane, BorderLayout.CENTER);

		//add(lista, BorderLayout.CENTER);

		add(panelBotones, BorderLayout.SOUTH);

		panelBotones.add(btnAnnadir);
		btnAnnadir.setAlignmentY(Component.BOTTOM_ALIGNMENT);

		panelBotones.add(btnEliminar);
		btnEliminar.setAlignmentY(Component.BOTTOM_ALIGNMENT);
		/*btnEliminar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				remove(lista.getSelectedIndex());
			}
		});*/
	}

	public void setTitulo(String titulo){
		lblTitulo.setText(titulo);
	}

	public void add(String x){
		modelo.addElement(x);
	}

	public void clear(){
		modelo.clear();
	}

	public void remove(int index){
		modelo.removeElementAt(index);
	}
	
	public void quitarBotones(){
		panelBotones.setVisible(false);
		revalidate();
		repaint();
	}
}
