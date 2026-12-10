package Interfaz;

import javax.swing.JPanel;

import java.awt.BorderLayout;

import javax.swing.Box;

import java.awt.Color;

import javax.swing.border.LineBorder;

import java.awt.Component;

import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import java.awt.Rectangle;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;

import javax.swing.JList;
import javax.swing.AbstractListModel;

import Logica.Equipo;
import Logica.Controladora;
import Logica.SerieNacional;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TabResumen extends JPanel {
	
	JLabel lblFechaDeInicio = new JLabel("Fecha de Inicio");
	JLabel lblFechaInicioDate = new JLabel("fechaInicioDate");
	
	JLabel lblSerieNacionalDe = new JLabel("SERIE NACIONAL DE BEISBOL");
	JLabel lblFaseActual = new JLabel("Fase Actual");
	JLabel lblFaseActualNombre = new JLabel("faseActualNombre");
	JLabel lblEquiposActivos = new JLabel("Equipos Activos");
	JButton btnPasarDeFase = new JButton("Pasar de Fase");
	@SuppressWarnings("rawtypes")
	private JList<String> listaIzq;
	private DefaultListModel<String> modeloIzq;
	@SuppressWarnings("rawtypes")
	private JList<String> listaDer;
	private DefaultListModel<String> modeloDer;
	
	JLabel lblFechaDelFinal = new JLabel("Fecha del Final");
	JLabel lblFechaFinalDate = new JLabel("fechaFinalDate");
	ElementoAgregadoListener listener;
	
	@SuppressWarnings({ "rawtypes", "unchecked", "serial" })
	public TabResumen(ElementoAgregadoListener listenerIn) {
		this.listener = listenerIn;
		
		modeloDer = new DefaultListModel<>();
		modeloIzq = new DefaultListModel<>();
		listaDer = new JList<String>(modeloDer);
		listaIzq = new JList<String>(modeloIzq);
		
		setLayout(new BorderLayout(0, 0));
		
		//Declaracion de la raiz / 3 columnas principales
		
		//Paneles para margenes
		JPanel panel = new JPanel();
		add(panel, BorderLayout.NORTH);
		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.SOUTH);
		JPanel panel_2 = new JPanel();
		add(panel_2, BorderLayout.WEST);
		JPanel panel_3 = new JPanel();
		
		//Panel Principal
		add(panel_3, BorderLayout.CENTER);
		panel_3.setLayout(new BorderLayout(0, 0));
		
		//Raiz
		Box raiz = Box.createHorizontalBox();
		panel_3.add(raiz);

		//Columna Izquierda
		Box columnaIzq = Box.createVerticalBox();
		raiz.add(columnaIzq);
		
		Component verticalGlue_5 = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue_5);
		
		columnaIzq.add(lblFechaDeInicio);
		lblFechaDeInicio.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Component verticalStrut_1 = Box.createVerticalStrut(5);
		columnaIzq.add(verticalStrut_1);
		
		columnaIzq.add(lblFechaInicioDate);
		lblFechaInicioDate.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Component verticalStrut_5 = Box.createVerticalStrut(5);
		columnaIzq.add(verticalStrut_5);
		
		//Columna Central
		Box columnaCentral = Box.createVerticalBox();
		raiz.add(columnaCentral);
		columnaCentral.setOpaque(true);
		columnaCentral.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		columnaCentral.setBackground(new Color(255, 255, 255));
		
		Component verticalStrut = Box.createVerticalStrut(20);
		columnaCentral.add(verticalStrut);
		
		lblSerieNacionalDe.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaCentral.add(lblSerieNacionalDe);
		
		Component verticalStrut_6 = Box.createVerticalStrut(20);
		columnaCentral.add(verticalStrut_6);
		
		lblFaseActual.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaCentral.add(lblFaseActual);
		
		Component verticalStrut_2 = Box.createVerticalStrut(5);
		columnaCentral.add(verticalStrut_2);
		
		lblFaseActualNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaCentral.add(lblFaseActualNombre);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		columnaCentral.add(verticalGlue_1);
		
		lblEquiposActivos.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaCentral.add(lblEquiposActivos);
		
		Component verticalStrut_7 = Box.createVerticalStrut(5);
		columnaCentral.add(verticalStrut_7);
		
		Box filaEquipos = Box.createHorizontalBox();
		columnaCentral.add(filaEquipos);
		
		filaEquipos.add(listaIzq);
		
		Component horizontalStrut = Box.createHorizontalStrut(40);
		filaEquipos.add(horizontalStrut);
		
		filaEquipos.add(listaDer);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		columnaCentral.add(verticalGlue_2);
		btnPasarDeFase.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				try{
					Controladora.serie.pasarDeFase();
					listener.elementoAgregado();
					refrescarResumen();
				} catch (IllegalArgumentException error){
					mostrarError(error.getMessage());
				}
			}
		});
		
		btnPasarDeFase.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaCentral.add(btnPasarDeFase);
		
		
		//Columna Derecha
		Box columnaDer = Box.createVerticalBox();
		raiz.add(columnaDer);
		
		Component verticalGlue_6 = Box.createVerticalGlue();
		columnaDer.add(verticalGlue_6);
		
		columnaDer.add(lblFechaDelFinal);
		lblFechaDelFinal.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Component verticalStrut_3 = Box.createVerticalStrut(5);
		columnaDer.add(verticalStrut_3);
		
		columnaDer.add(lblFechaFinalDate);
		lblFechaFinalDate.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Component verticalStrut_4 = Box.createVerticalStrut(5);
		columnaDer.add(verticalStrut_4);
		
		JPanel panel_4 = new JPanel();
		add(panel_4, BorderLayout.EAST);

		
		refrescarResumen();
		}

	@SuppressWarnings({ "unchecked", "rawtypes", "serial" })
	public void refrescarResumen(){
		
		modeloIzq.clear();
		modeloDer.clear();
		
		boolean izq = true;
		for (Equipo equipo : Controladora.serie.getEquiposActivos()){
			if (izq){
				modeloIzq.addElement(equipo.getNombre());
				izq = false;
			}
			else {
				modeloDer.addElement(equipo.getNombre());
				izq = true;
			}

		}
		this.lblFechaFinalDate.setText(Controladora.serie.getFaseActual().getFechaFinal().toString());
		this.lblFechaInicioDate.setText(Controladora.serie.getFaseActual().getFechaComienzo().toString());
		System.out.println(Controladora.serie.getFaseActual().getFechaComienzo().toString());
		this.lblFaseActualNombre.setText(Controladora.serie.getFaseActual().getNombre());
	}
	
	public void mostrarError(String error){
		JOptionPane.showMessageDialog(
				TabResumen.this,
				error,
				"Fallo al pasar de Fase",
				JOptionPane.ERROR_MESSAGE);
	}
}
