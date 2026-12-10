package Interfaz;

import javax.swing.JFrame;
import javax.swing.Box;

import java.awt.BorderLayout;

import javax.swing.JSplitPane;
import javax.swing.JButton;

import java.awt.Component;

import javax.swing.JPanel;
import javax.swing.JList;

import java.awt.FlowLayout;

import javax.swing.border.LineBorder;

import java.awt.Color;

import javax.swing.border.MatteBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.JTabbedPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.border.EtchedBorder;
import javax.swing.JTree;
import javax.swing.JScrollPane;
import javax.swing.BoxLayout;

import java.awt.GridLayout;

import javax.swing.SpringLayout;

import net.miginfocom.swing.MigLayout;

import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.DefaultMutableTreeNode;

import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JLayeredPane;

import Logica.Controladora;
import Logica.SerieNacional;

public class VentanaPrincipal extends JFrame implements ElementoAgregadoListener{
	TabResumen tabResumen;
	TabPartidos tabPartidos;
	TabEstadios tabEstadios;
	TabEquipos tabEquipos;
	
	public VentanaPrincipal() {
		setTitle("Gestor de Serie Nacional de Beisbol");
		setBounds(300, 100, 920, 500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		Box raiz = Box.createVerticalBox();
		getContentPane().add(raiz, BorderLayout.CENTER);
		
		Box tabs = Box.createHorizontalBox();
		tabs.setAlignmentY(Component.CENTER_ALIGNMENT);
		raiz.add(tabs);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabs.add(tabbedPane);
		
		tabResumen = new TabResumen(VentanaPrincipal.this);
		tabbedPane.addTab("Resumen", null, tabResumen, null);
		
		tabPartidos = new TabPartidos(VentanaPrincipal.this);
		tabbedPane.addTab("Partidos", null, tabPartidos, null);
		
		tabEstadios = new TabEstadios();
		tabbedPane.addTab("Estadios", null, tabEstadios, null);
		
		tabEquipos = new TabEquipos();
		tabbedPane.addTab("Equipos", null, tabEquipos, null);
	}

	@Override
	public void elementoAgregado() {
		tabEquipos.refrescarPaneles();
		tabPartidos.refrescarLista();
	}

}
