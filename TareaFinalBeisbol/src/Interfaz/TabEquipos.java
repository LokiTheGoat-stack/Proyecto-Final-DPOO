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
import Logica.Controladora;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class TabEquipos extends JPanel {
	
	JTabbedPane tabs;
	ArrayList<PanelEquipo> paneles;
	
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
		for (Equipo equipo : Controladora.serie.getEquipos()){
			PanelEquipo panel = new PanelEquipo(equipo);
			tabs.addTab(equipo.getNombre(), null,panel , null);
		}
	}
	
	public void refrescarPaneles(){
		for (int i = 0; i < tabs.getTabCount(); i++){
			Component panel = tabs.getComponentAt(i);
			if (panel instanceof PanelEquipo){
				((PanelEquipo) panel).elementoAgregado();
			}
		}
	}
	
	public PanelEquipo getSelectedPanelEquipo(){
		PanelEquipo panel = (PanelEquipo) tabs.getSelectedComponent();
		return panel;
	}
}
