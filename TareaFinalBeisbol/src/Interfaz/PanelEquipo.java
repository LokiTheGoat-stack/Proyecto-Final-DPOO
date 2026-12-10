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

public class PanelEquipo extends JPanel implements ElementoAgregadoListener {
	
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
		
		tarjetaJugador = new TarjetaJugador(PanelEquipo.this);
		panelDerecho.add(tarjetaJugador, "jugador");
		
		// Cambiar entre tarjetas jugador y equipo
		listaIntegrantes.lista.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent evento) {
				if(!evento.getValueIsAdjusting()){
					int index = listaIntegrantes.lista.getSelectedIndex();
					if (index != -1){
						System.out.println("Valor cambiado");
						tarjetaJugador.refrescarTarjeta(equipo.getPelotero(index));
						mostrarTarjetaJugador();
					}
				}
			}
		});
		
		// Annadir / Elminar jugadores
		listaIntegrantes.btnAnnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				abrirVentanaAddIntegrante();
			}
		});
		
		listaIntegrantes.btnEliminar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				if(listaIntegrantes.lista.getSelectedIndex() != -1){
					equipo.removePelotero(listaIntegrantes.lista.getSelectedIndex());
					refrescarLista();
					tarjetaEquipo.refrescarTarjetaEquipo();
					mostrarTarjetaEquipo();
				}
			}
		});
		
		refrescarLista();
	}
	
	public void refrescarLista(){
		listaIntegrantes.clear();
		for (Pelotero pelotero : equipo.getPeloteros()){
			listaIntegrantes.add(pelotero.getNombre());
		}
	}
	
	public void abrirVentanaAddIntegrante(){
		VentanaAddIntegrante ventanaAddIntegrante = new VentanaAddIntegrante(equipo, PanelEquipo.this);
		ventanaAddIntegrante.setBounds(500, 200, 520, 450);
		ventanaAddIntegrante.show();
	}
	
	public void mostrarTarjetaEquipo(){
		cardLayout.show(panelDerecho, "equipo");
	}
	public void mostrarTarjetaJugador(){
		cardLayout.show(panelDerecho, "jugador");
	}

	@Override
	public void elementoAgregado() {
		refrescarLista();
		this.tarjetaEquipo.refrescarTarjetaEquipo();
	}

}
