package Interfaz;

import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JSplitPane;
import javax.swing.JLayeredPane;

import java.awt.CardLayout;
import java.awt.BorderLayout;

import javax.swing.JList;

import java.awt.Dimension;
import java.awt.Component;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JSeparator;
import javax.swing.JLabel;

import Logica.Equipo;
import Logica.Inicializadora;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TabEquipos extends JPanel {
	
	JTabbedPane tabs;
	
	public TabEquipos() {
		setLayout(new BorderLayout(0, 0));
		
		tabs = new JTabbedPane(JTabbedPane.TOP);
		tabs.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				getSelectedPanelEquipo().mostrarTarjetaEquipo();
			}
		});
		tabs.setBorder(null);
		add(tabs);
		
		inicializarTabs();
	;
	}
	
	public void inicializarTabs(){
		for (Equipo equipo : Inicializadora.serie.getEquipos()){
			tabs.addTab(equipo.getNombre(), null, new PanelEquipo(equipo), null);
		}
	}
	
	public PanelEquipo getSelectedPanelEquipo(){
		PanelEquipo panel = (PanelEquipo) tabs.getSelectedComponent();
		return panel;
	}
}
