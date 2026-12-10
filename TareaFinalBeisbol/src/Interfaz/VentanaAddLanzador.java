package Interfaz;

import javax.swing.JPanel;

import java.awt.BorderLayout;

import javax.swing.Box;

import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import Logica.Entrenador;
import Logica.Lanzador;
import Logica.Pelotero;

import java.awt.Dimension;

public class VentanaAddLanzador extends JPanel  implements CreadorDePeloteros{
	
	private JTextField nombre;
	private JTextField id;
	private JTextField numero;
	private JTextField posicion;
	private JTextField vecesAlBate;
	private JTextField hits;
	private JTextField homeruns;
	private JTextField entradas;
	private JTextField carreras;
	private JTextField promedioCarrerasLimpias;
	private JTextField annosEnEquipo;
	
	public VentanaAddLanzador() {
		setOpaque(false);
		setLayout(new BorderLayout(0, 0));
		
		Box raiz = Box.createHorizontalBox();
		add(raiz, BorderLayout.CENTER);
		
		Component horizontalGlue_1 = Box.createHorizontalGlue();
		raiz.add(horizontalGlue_1);
		
		Box columnaIzq = Box.createVerticalBox();
		raiz.add(columnaIzq);
		
		Component verticalGlue = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaIzq.add(lblNombre);
		
		nombre = new JTextField();
		nombre.setMaximumSize(new Dimension(100, 20));
		nombre.setHorizontalAlignment(SwingConstants.CENTER);
		nombre.setColumns(10);
		columnaIzq.add(nombre);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue_1);
		
		JLabel lblId = new JLabel("Id");
		lblId.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaIzq.add(lblId);
		
		id = new JTextField();
		id.setMaximumSize(new Dimension(100, 20));
		id.setHorizontalAlignment(SwingConstants.CENTER);
		id.setColumns(10);
		columnaIzq.add(id);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue_2);
		
		JLabel lblNumero = new JLabel("Numero");
		lblNumero.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaIzq.add(lblNumero);
		
		numero = new JTextField();
		numero.setMaximumSize(new Dimension(100, 20));
		numero.setHorizontalAlignment(SwingConstants.CENTER);
		numero.setColumns(10);
		columnaIzq.add(numero);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue_3);
		
		JLabel label = new JLabel("A\u00F1os en el Equipo");
		label.setAlignmentX(0.5f);
		columnaIzq.add(label);
		
		annosEnEquipo = new JTextField();
		annosEnEquipo.setMaximumSize(new Dimension(100, 20));
		annosEnEquipo.setHorizontalAlignment(SwingConstants.CENTER);
		annosEnEquipo.setColumns(10);
		columnaIzq.add(annosEnEquipo);
		
		Component verticalGlue_12 = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue_12);
		
		JLabel lblPosicion = new JLabel("Posicion");
		lblPosicion.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaIzq.add(lblPosicion);
		
		posicion = new JTextField();
		posicion.setMaximumSize(new Dimension(100, 20));
		posicion.setHorizontalAlignment(SwingConstants.CENTER);
		posicion.setColumns(10);
		columnaIzq.add(posicion);
		
		Component verticalGlue_5 = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue_5);
		
		JLabel lblVecesAlBate = new JLabel("Veces al Bate");
		lblVecesAlBate.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaIzq.add(lblVecesAlBate);
		
		vecesAlBate = new JTextField();
		vecesAlBate.setMaximumSize(new Dimension(100, 20));
		vecesAlBate.setHorizontalAlignment(SwingConstants.CENTER);
		vecesAlBate.setColumns(10);
		columnaIzq.add(vecesAlBate);
		
		Component verticalGlue_6 = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue_6);
		
		JLabel lblHits = new JLabel("Hits");
		lblHits.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaIzq.add(lblHits);
		
		hits = new JTextField();
		hits.setMaximumSize(new Dimension(100, 20));
		hits.setHorizontalAlignment(SwingConstants.CENTER);
		hits.setColumns(10);
		columnaIzq.add(hits);
		
		Component verticalGlue_7 = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue_7);
		
		JLabel lblHomeruns = new JLabel("Homeruns");
		lblHomeruns.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaIzq.add(lblHomeruns);
		
		homeruns = new JTextField();
		homeruns.setMaximumSize(new Dimension(100, 20));
		homeruns.setHorizontalAlignment(SwingConstants.CENTER);
		homeruns.setColumns(10);
		columnaIzq.add(homeruns);
		
		Component verticalGlue_4 = Box.createVerticalGlue();
		columnaIzq.add(verticalGlue_4);
		
		Component horizontalGlue_2 = Box.createHorizontalGlue();
		raiz.add(horizontalGlue_2);
		
		Box columnaDer = Box.createVerticalBox();
		raiz.add(columnaDer);
		
		Component verticalGlue_11 = Box.createVerticalGlue();
		columnaDer.add(verticalGlue_11);
		
		JLabel lblEntradasLanzadas = new JLabel("Entradas Lanzadas");
		columnaDer.add(lblEntradasLanzadas);
		lblEntradasLanzadas.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		entradas = new JTextField();
		columnaDer.add(entradas);
		entradas.setMaximumSize(new Dimension(100, 20));
		entradas.setHorizontalAlignment(SwingConstants.CENTER);
		entradas.setColumns(10);
		
		Component verticalGlue_8 = Box.createVerticalGlue();
		columnaDer.add(verticalGlue_8);
		
		JLabel lblCarrerasPermitidas = new JLabel("Carreras Permitidas");
		columnaDer.add(lblCarrerasPermitidas);
		lblCarrerasPermitidas.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		carreras = new JTextField();
		columnaDer.add(carreras);
		carreras.setMaximumSize(new Dimension(100, 20));
		carreras.setHorizontalAlignment(SwingConstants.CENTER);
		carreras.setColumns(10);
		
		Component verticalGlue_9 = Box.createVerticalGlue();
		columnaDer.add(verticalGlue_9);
		
		JLabel lblPromedioDeCarreras = new JLabel("Promedio de Carreras Limpias");
		columnaDer.add(lblPromedioDeCarreras);
		lblPromedioDeCarreras.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		promedioCarrerasLimpias = new JTextField();
		columnaDer.add(promedioCarrerasLimpias);
		promedioCarrerasLimpias.setMaximumSize(new Dimension(100, 20));
		promedioCarrerasLimpias.setHorizontalAlignment(SwingConstants.CENTER);
		promedioCarrerasLimpias.setColumns(10);
		
		Component verticalGlue_10 = Box.createVerticalGlue();
		columnaDer.add(verticalGlue_10);
		
		Component horizontalGlue = Box.createHorizontalGlue();
		raiz.add(horizontalGlue);
	}
	
	@Override
	public Lanzador crearPelotero(){
		Lanzador lanzador = new Lanzador(this.id.getText(),
										 this.nombre.getText(),
										 Integer.parseInt(this.numero.getText()),
										 Integer.parseInt(this.annosEnEquipo.getText()),
								   	     this.posicion.getText(),
										 Integer.parseInt(this.vecesAlBate.getText()),
									     Integer.parseInt(this.hits.getText()),
									     Integer.parseInt(this.homeruns.getText()),
									     Integer.parseInt(this.entradas.getText()),
									     Integer.parseInt(this.carreras.getText()),
									     Integer.parseInt(this.promedioCarrerasLimpias.getText())
										 );
		return lanzador;
	}


}
