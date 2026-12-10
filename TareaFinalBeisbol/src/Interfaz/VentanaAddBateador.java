package Interfaz;

import javax.swing.JPanel;

import java.awt.BorderLayout;

import javax.swing.Box;

import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import Logica.Bateador;
import Logica.Lanzador;
import Logica.Pelotero;

import java.awt.Dimension;

public class VentanaAddBateador extends JPanel implements CreadorDePeloteros {
	
	private JTextField nombre;
	private JTextField id;
	private JTextField numero;
	private JTextField posicion;
	private JTextField vecesAlBate;
	private JTextField hits;
	private JTextField homeruns;
	private JTextField aniosEnEquipo;
	
	public VentanaAddBateador() {
		setOpaque(false);
		setLayout(new BorderLayout(0, 0));
		
		Box raiz = Box.createVerticalBox();
		add(raiz, BorderLayout.CENTER);
		
		Component verticalGlue = Box.createVerticalGlue();
		raiz.add(verticalGlue);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblNombre);
		
		nombre = new JTextField();
		nombre.setMaximumSize(new Dimension(100, 20));
		nombre.setHorizontalAlignment(SwingConstants.CENTER);
		nombre.setColumns(10);
		raiz.add(nombre);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		raiz.add(verticalGlue_1);
		
		JLabel lblId = new JLabel("Id");
		lblId.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblId);
		
		id = new JTextField();
		id.setMaximumSize(new Dimension(100, 20));
		id.setHorizontalAlignment(SwingConstants.CENTER);
		id.setColumns(10);
		raiz.add(id);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		raiz.add(verticalGlue_2);
		
		JLabel lblNumero = new JLabel("Numero");
		lblNumero.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblNumero);
		
		numero = new JTextField();
		numero.setMaximumSize(new Dimension(100, 20));
		numero.setHorizontalAlignment(SwingConstants.CENTER);
		numero.setColumns(10);
		raiz.add(numero);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		raiz.add(verticalGlue_3);
		
		JLabel lblAosEnEl = new JLabel("A\u00F1os en el Equipo");
		lblAosEnEl.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblAosEnEl);
		
		aniosEnEquipo = new JTextField();
		aniosEnEquipo.setMaximumSize(new Dimension(100, 20));
		aniosEnEquipo.setHorizontalAlignment(SwingConstants.CENTER);
		aniosEnEquipo.setColumns(10);
		raiz.add(aniosEnEquipo);
		
		Component verticalGlue_8 = Box.createVerticalGlue();
		raiz.add(verticalGlue_8);
		
		JLabel lblPosicion = new JLabel("Posicion");
		lblPosicion.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblPosicion);
		
		posicion = new JTextField();
		posicion.setMaximumSize(new Dimension(100, 20));
		posicion.setHorizontalAlignment(SwingConstants.CENTER);
		posicion.setColumns(10);
		raiz.add(posicion);
		
		Component verticalGlue_5 = Box.createVerticalGlue();
		raiz.add(verticalGlue_5);
		
		JLabel lblVecesAlBate = new JLabel("Veces al Bate");
		lblVecesAlBate.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblVecesAlBate);
		
		vecesAlBate = new JTextField();
		vecesAlBate.setMaximumSize(new Dimension(100, 20));
		vecesAlBate.setHorizontalAlignment(SwingConstants.CENTER);
		vecesAlBate.setColumns(10);
		raiz.add(vecesAlBate);
		
		Component verticalGlue_6 = Box.createVerticalGlue();
		raiz.add(verticalGlue_6);
		
		JLabel lblHits = new JLabel("Hits");
		lblHits.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblHits);
		
		hits = new JTextField();
		hits.setMaximumSize(new Dimension(100, 20));
		hits.setHorizontalAlignment(SwingConstants.CENTER);
		hits.setColumns(10);
		raiz.add(hits);
		
		Component verticalGlue_7 = Box.createVerticalGlue();
		raiz.add(verticalGlue_7);
		
		JLabel lblHomeruns = new JLabel("Homeruns");
		lblHomeruns.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblHomeruns);
		
		homeruns = new JTextField();
		homeruns.setMaximumSize(new Dimension(100, 20));
		homeruns.setHorizontalAlignment(SwingConstants.CENTER);
		homeruns.setColumns(10);
		raiz.add(homeruns);
		
		Component verticalGlue_4 = Box.createVerticalGlue();
		raiz.add(verticalGlue_4);
	}

	@Override
	public Bateador crearPelotero(){
		Bateador bateador = new Bateador(this.id.getText(),
										 this.nombre.getText(),
										 Integer.parseInt(this.numero.getText()),
										 Integer.parseInt(this.aniosEnEquipo.getText()),
								   	     this.posicion.getText(),
										 Integer.parseInt(this.vecesAlBate.getText()),
									     Integer.parseInt(this.hits.getText()),
									     Integer.parseInt(this.homeruns.getText())
										 );
		return bateador;
	}

}
