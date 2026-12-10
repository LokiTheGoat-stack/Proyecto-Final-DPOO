package Interfaz;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import Logica.Controladora;
import Logica.Estadio;
import Logica.Partido;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.Box;
import java.awt.Component;

public class TabPartidos extends JPanel {

	ListaEditable listaPartidos;
	ArrayList<Partido> partidos;
	TarjetaPartido tarjetaPartido;
	private JPanel panel;
	private JPanel panel_1;
	private Box verticalBox;
	private JButton btnAutoGenerarPartidos;
	private JButton btnTerminarTodos;
	private Component verticalStrut;
	ElementoAgregadoListener listener;

	public TabPartidos(ElementoAgregadoListener listenerIn) {
		this.listener = listenerIn;
		
		setLayout(new BorderLayout(0, 0));

		JSplitPane splitPane = new JSplitPane();
		add(splitPane);

		tarjetaPartido = new TarjetaPartido(listener);
		splitPane.setRightComponent(tarjetaPartido);

		panel = new JPanel();
		splitPane.setLeftComponent(panel);
		panel.setLayout(new BorderLayout(0, 0));

		listaPartidos = new ListaEditable();
		listaPartidos.quitarBotones();
		
		panel.add(listaPartidos);

		listaPartidos.setTitulo(" Partidos");

		listaPartidos.btnAnnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {

				VentanaAddPartido VentanaAddPartido = new VentanaAddPartido();
				VentanaAddPartido.setBounds(500, 200, 520, 350);
				VentanaAddPartido.show();

			}
		});

		listaPartidos.lista.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent evento) {
				if(!evento.getValueIsAdjusting()){
					int index = listaPartidos.lista.getSelectedIndex();
					if (index != -1){
						System.out.println("Valor cambiado");
						tarjetaPartido.refrescarTarjetaPartido(partidos.get(index));
					}
				}
			}
		});

		panel_1 = new JPanel();
		panel.add(panel_1, BorderLayout.SOUTH);

		verticalBox = Box.createVerticalBox();
		panel_1.add(verticalBox);

		btnAutoGenerarPartidos = new JButton("Auto generar Partidos");
		btnAutoGenerarPartidos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				Controladora.serie.getFaseActual().inicializarPartidos();
				refrescarLista();
			}
		});
		btnAutoGenerarPartidos.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(btnAutoGenerarPartidos);

		verticalStrut = Box.createVerticalStrut(10);
		verticalBox.add(verticalStrut);

		btnTerminarTodos = new JButton("Terminar los Partidos");
		btnTerminarTodos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				for (Partido partido : Controladora.serie.getFaseActual().getPartidos()){
					if (!partido.getTerminado()){
						partido.setTerminado(true);
					}
					refrescarLista();
					listener.elementoAgregado();
				}
			}
		});
		btnTerminarTodos.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(btnTerminarTodos);

		refrescarLista();
	}
	public void refrescarLista(){
		partidos = Controladora.serie.getFaseActual().getPartidos();
		listaPartidos.clear();
		for (Partido partido : partidos){
			listaPartidos.add("" + partido.getId());
		}
		listaPartidos.lista.setSelectedIndex(0);

	}

}
