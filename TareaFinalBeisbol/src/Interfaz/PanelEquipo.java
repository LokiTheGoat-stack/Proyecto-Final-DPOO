package Interfaz;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JLayeredPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import java.awt.BorderLayout;

import org.eclipse.wb.swing.FocusTraversalOnArray;

import Logica.Equipo;
import Logica.Pelotero;

import java.awt.Component;
import java.awt.CardLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeEvent;

public class PanelEquipo extends JPanel {
	
	Equipo equipo;
	
	ListaEditable listaIntegrantes;
	
	JPanel panelDerecho;
	CardLayout cardLayout;
	TarjetaJugador tarjetaJugador;
	TarjetaEquipo tarjetaEquipo;
	
	public PanelEquipo(final Equipo equipo) {
		
		this.equipo = equipo;
		setLayout(new BorderLayout(0, 0));
		
		JSplitPane panelPrincipal = new JSplitPane();
		add(panelPrincipal);
		
		listaIntegrantes = new ListaEditable();
		listaIntegrantes.setTitulo(" Integrantes");
		panelPrincipal.setLeftComponent(listaIntegrantes);
		
		cardLayout = new CardLayout();
		
		panelDerecho = new JPanel();
		panelPrincipal.setRightComponent(panelDerecho);
		panelDerecho.setLayout(cardLayout);
		
		tarjetaEquipo = new TarjetaEquipo(equipo);
		panelDerecho.add(tarjetaEquipo, "equipo");
		
		tarjetaJugador = new TarjetaJugador();
		panelDerecho.add(tarjetaJugador, "jugador");
		
		listaIntegrantes.btnAnnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				abrirVentanaAddIntegrante();
			}
		});
		
		listaIntegrantes.btnEliminar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				listaIntegrantes.modelo.removeElementAt(listaIntegrantes.lista.getSelectedIndex());
				equipo.removeIntegrante(listaIntegrantes.lista.getSelectedIndex());
			}
		});
		
		//  WORK IN PROGRESS  //
		listaIntegrantes.lista.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent arg0) {
				String seleccionado = listaIntegrantes.lista.getSelectedValue();
				if (seleccionado != null){
					System.out.println("beep");
			}
			}
		});
		
		refrescarLista();
	}
	
	public void refrescarLista(){
		listaIntegrantes.clear();
		for (Pelotero pelotero : equipo.getIntegrantes()){
			listaIntegrantes.add(pelotero.getNombre());
		}
	}
	
	public void abrirVentanaAddIntegrante(){
		VentanaAddIntegrante ventanaAddIntegrante = new VentanaAddIntegrante();
		ventanaAddIntegrante.setBounds(500, 200, 520, 350);
		ventanaAddIntegrante.show();
	}

}
