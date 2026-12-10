package Interfaz;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import Logica.Estadio;
import Logica.Controladora;
import Logica.Pelotero;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class TabEstadios extends JPanel implements ElementoAgregadoListener {
	
	ListaEditable listaEditable = new ListaEditable();
	ArrayList<Estadio> estadios;
	TarjetaEstadio tarjetaEstadio;
	
	public TabEstadios() {
		this.estadios = Controladora.serie.getEstadios();
		
		setLayout(new BorderLayout(0, 0));
		
		JSplitPane splitPane = new JSplitPane();
		add(splitPane);
		
		listaEditable.setTitulo(" Estadios");
		splitPane.setLeftComponent(listaEditable);
		
		tarjetaEstadio = new TarjetaEstadio();
		splitPane.setRightComponent(tarjetaEstadio);
		
		listaEditable.btnEliminar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				if(listaEditable.lista.getSelectedIndex() != -1){
					estadios.remove(listaEditable.lista.getSelectedIndex());
					refrescarLista();
					tarjetaEstadio.vaciarTarjetaEstadio();;
				}
			}
		});
		
		listaEditable.btnAnnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				
				VentanaAddEstadio ventanaAddEstadio = new VentanaAddEstadio(TabEstadios.this);
				ventanaAddEstadio.setBounds(500, 200, 520, 350);
				ventanaAddEstadio.show();
				
			}
		});
		
		listaEditable.lista.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent evento) {
				if(!evento.getValueIsAdjusting()){
					int index = listaEditable.lista.getSelectedIndex();
					if (index != -1){
						System.out.println("Valor cambiado");
						tarjetaEstadio.refrescarTarjetaEstadio(estadios.get(index));
					}
				}
			}
		});
		
		refrescarLista();
	}
	
	public void refrescarLista(){
		listaEditable.clear();
		for (Estadio estadio : estadios){
			listaEditable.add(estadio.getNombre());
		}
	}

	@Override
	public void elementoAgregado() {
		refrescarLista();
	}

}
