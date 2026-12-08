package Interfaz;

import javax.swing.JPanel;
import javax.swing.JSplitPane;

import Logica.Estadio;
import Logica.Partido;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class TabPartidos extends JPanel {

	ListaEditable listaPartidos;
	ArrayList<Partido> partidos;

	public TabPartidos() {

		listaPartidos = new ListaEditable();
		partidos = new ArrayList<Partido>();

		setLayout(new BorderLayout(0, 0));

		JSplitPane splitPane = new JSplitPane();
		add(splitPane);

		listaPartidos.setTitulo(" Partidos");
		splitPane.setLeftComponent(listaPartidos);

		TarjetaPartido tarjetaPartido = new TarjetaPartido();
		splitPane.setRightComponent(tarjetaPartido);

		listaPartidos.btnAnnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {

				VentanaAddPartido VentanaAddPartido = new VentanaAddPartido();
				VentanaAddPartido.setBounds(500, 200, 520, 350);
				VentanaAddPartido.show();

			}
		});
	}
	public void refrescarLista(){
		listaPartidos.clear();
		for (Partido estadio : partidos){
			listaPartidos.add("" + estadio.getFecha());
		}

	}

}
