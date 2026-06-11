package GUI;

import java.awt.BorderLayout;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Arreglo.Control_Ahorro;
import Clase.Ahorro;
import Clase.MetaAhoro;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.ResourceBundle.Control;
import java.awt.event.ActionEvent;
import java.time.LocalTime;

public class Ventana extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JTextField txtMonto;
	private JTextField txtfecha;
	private JLabel lblNewLabel_4;
	private JTextField txtnota;
	private JTextField txtMetaAhrr;
	private JButton btnAgregar;
	private JButton btnEliminar;
	private JButton btnReportar;
	private JLabel lblNewLabel_5;
	private JLabel lblNewLabel_6;
	private JProgressBar progressBar;
	private JTextField txtTextoMoti;
	private JTextArea txtS;
	private JButton btnBuscar;
	private JButton btnModificar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ventana frame = new Ventana();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Ventana() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 731, 555);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			lblNewLabel = new JLabel("SIMULADOR DE AHORROS");
			lblNewLabel.setFont(new Font("Arial Black", Font.BOLD, 20));
			lblNewLabel.setBounds(210, 11, 321, 52);
			contentPane.add(lblNewLabel);
		}
		{
			lblNewLabel_1 = new JLabel("Ingrese monto: ");
			lblNewLabel_1.setFont(new Font("Arial Narrow", Font.BOLD, 14));
			lblNewLabel_1.setBounds(220, 75, 111, 20);
			contentPane.add(lblNewLabel_1);
		}
		{
			lblNewLabel_2 = new JLabel("Ingrese Fecha:");
			lblNewLabel_2.setFont(new Font("Arial Narrow", Font.BOLD, 14));
			lblNewLabel_2.setBounds(10, 75, 87, 20);
			contentPane.add(lblNewLabel_2);
		}
		{
			lblNewLabel_3 = new JLabel("Ingrese meta de ahorro:");
			lblNewLabel_3.setFont(new Font("Arial Narrow", Font.BOLD, 14));
			lblNewLabel_3.setBounds(338, 211, 143, 17);
			contentPane.add(lblNewLabel_3);
		}
		{
			txtMonto = new JTextField();
			txtMonto.setBounds(314, 77, 86, 20);
			contentPane.add(txtMonto);
			txtMonto.setColumns(10);
		}
		{
			txtfecha = new JTextField();
			txtfecha.setBounds(96, 77, 86, 20);
			contentPane.add(txtfecha);
			txtfecha.setColumns(10);
		}
		{
			lblNewLabel_4 = new JLabel("Nota: ");
			lblNewLabel_4.setFont(new Font("Arial Narrow", Font.BOLD, 14));
			lblNewLabel_4.setBounds(454, 78, 46, 14);
			contentPane.add(lblNewLabel_4);
		}
		{
			txtnota = new JTextField();
			txtnota.setBounds(503, 77, 179, 20);
			contentPane.add(txtnota);
			txtnota.setColumns(10);
		}
		{
			txtMetaAhrr = new JTextField();
			txtMetaAhrr.setBounds(503, 211, 154, 20);
			contentPane.add(txtMetaAhrr);
			txtMetaAhrr.setColumns(10);
		}
		{
			btnAgregar = new JButton("Agregar");
			btnAgregar.addActionListener(this);
			btnAgregar.setBounds(470, 124, 89, 23);
			contentPane.add(btnAgregar);
		}
		{
			btnEliminar = new JButton("Eliminar");
			btnEliminar.addActionListener(this);
			btnEliminar.setBounds(539, 158, 89, 23);
			contentPane.add(btnEliminar);
		}
		{
			btnReportar = new JButton("Reportar");
			btnReportar.addActionListener(this);
			btnReportar.setBounds(338, 124, 89, 23);
			contentPane.add(btnReportar);
		}
		{
			lblNewLabel_5 = new JLabel("Progreso: ");
			lblNewLabel_5.setFont(new Font("Arial Black", Font.BOLD, 14));
			lblNewLabel_5.setBounds(338, 311, 113, 17);
			contentPane.add(lblNewLabel_5);
		}
		{
			lblNewLabel_6 = new JLabel("Total Ahorrado: S/.");
			lblNewLabel_6.setBounds(338, 386, 113, 14);
			contentPane.add(lblNewLabel_6);
		}
		{
			progressBar = new JProgressBar();
			progressBar.setBounds(338, 425, 344, 20);
			contentPane.add(progressBar);
		}
		{
			txtTextoMoti = new JTextField();
			txtTextoMoti.setEditable(false);
			txtTextoMoti.setBounds(338, 339, 344, 20);
			contentPane.add(txtTextoMoti);
			txtTextoMoti.setColumns(10);
		}
		{
			txtS = new JTextArea();
			txtS.setEditable(false);
			txtS.setBounds(10, 123, 311, 381);
			contentPane.add(txtS);
		}
		{
			btnBuscar = new JButton("Buscar");
			btnBuscar.addActionListener(this);
			btnBuscar.setBounds(604, 124, 89, 23);
			contentPane.add(btnBuscar);
		}
		{
			btnModificar = new JButton("Modificar");
			btnModificar.addActionListener(this);
			btnModificar.setBounds(392, 158, 89, 23);
			contentPane.add(btnModificar);
		}
		{
			lblNewLabel_7 = new JLabel("Ingresa motivo de ahorro: ");
			lblNewLabel_7.setFont(new Font("Arial Narrow", Font.BOLD, 14));
			lblNewLabel_7.setBounds(338, 249, 162, 17);
			contentPane.add(lblNewLabel_7);
		}
		{
			txtMotAhorr = new JTextField();
			txtMotAhorr.setColumns(10);
			txtMotAhorr.setBounds(503, 249, 154, 20);
			contentPane.add(txtMotAhorr);
		}
		{
			btnAñadir = new JButton("Añadir");
			btnAñadir.addActionListener(this);
			btnAñadir.setBounds(374, 277, 89, 23);
			contentPane.add(btnAñadir);
		}
		{
			btnModificar1 = new JButton("Modificar");
			btnModificar1.addActionListener(this);
			btnModificar1.setBounds(545, 280, 89, 23);
			contentPane.add(btnModificar1);
		}
		{
			txtTotalahorradi = new JTextField();
			txtTotalahorradi.setEditable(false);
			txtTotalahorradi.setBounds(441, 383, 127, 20);
			contentPane.add(txtTotalahorradi);
			txtTotalahorradi.setColumns(10);
		}
		{
			txtProgreso = new JTextField();
			txtProgreso.setEditable(false);
			txtProgreso.setBounds(338, 456, 344, 20);
			contentPane.add(txtProgreso);
			txtProgreso.setColumns(10);
		}

	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnModificar1) {
			do_btnModificar1_actionPerformed(e);
		}
		if (e.getSource() == btnAñadir) {
			do_btnAñadir_actionPerformed(e);
		}
		if (e.getSource() == btnModificar) {
			do_btnModificar_actionPerformed(e);
		}
		if (e.getSource() == btnBuscar) {
			do_btnBuscar_actionPerformed(e);
		}
		if (e.getSource() == btnAgregar) {
			do_btnAgregar_actionPerformed(e);
		}
		if (e.getSource() == btnReportar) {
			do_btnReportar_actionPerformed(e);
		}
		if (e.getSource() == btnEliminar) {
			do_btnEliminar_actionPerformed(e);
		}
	}
	Control_Ahorro control = new Control_Ahorro();
	private JLabel lblNewLabel_7;
	private JTextField txtMotAhorr;
	private JButton btnAñadir;
	private JButton btnModificar1;
	protected void do_btnEliminar_actionPerformed(ActionEvent e) {
		Ahorro a1 = control.buscar(LeerFecha());
		if (a1 != null) control.eliminar(a1);
		else JOptionPane.showMessageDialog(this, "La fecha no existe");
		txtfecha.setText("");
		txtS.setText("");
		Listado();
	}
	protected void do_btnReportar_actionPerformed(ActionEvent e) {
		Listado();
	 }
	void Imprimir(String s) {
		txtS.append(s+"\n");
	}
	void Listado() {
		txtS.setText("");
		Imprimir("Fecha\tHora\tMonto en S/.\tNota");
		for (int i = 0; i < control.tamaño(); i++) {
			Imprimir(""+control.obtener(i).getFecha() + "\t"+control.obtener(i).getHora().withNano(0)+"\t"+control.obtener(i).getMonto() + "\t"+control.obtener(i).getNota());
		}
	}
	
	protected void do_btnAgregar_actionPerformed(ActionEvent e) {
		
		LocalDate fecha = LeerFecha();
		if (fecha == null) return; 
		
		try {
			LocalTime horaActual = LocalTime.now();
			Ahorro a11 = new Ahorro(LeerFecha(), horaActual, LeerMonto(),LeerNota());
			control.Agregar(a11);
			Listado();
			
		   double total = control.totalAhorro();
		   txtTotalahorradi.setText("" + total);
		 
		   if (metaAhoro == null) {
	            txtProgreso.setText("Primero define la meta");
	            return;
	        }

	        double meta = metaAhoro.getMeta();

	        if (meta <= 0) {
	            txtProgreso.setText("Meta inválida");
	            return;
	        }
	        
	        int porcentaje = (int) ((total / meta) * 100);

	        if (porcentaje > 100) {
	            porcentaje = 100;
	        }

	        progressBar.setValue(porcentaje);

	        if (porcentaje >= 20 && porcentaje < 40) {
	            txtProgreso.setText("20% Vas bien");
	        }
	        else if (porcentaje >= 40 && porcentaje < 60) {
	            txtProgreso.setText("40% Buen avance");
	        }
	        else if (porcentaje >= 60 && porcentaje < 80) {
	            txtProgreso.setText("60% Excelente");
	        }
	        else if (porcentaje >= 80 && porcentaje < 100) {
	            txtProgreso.setText("80% Casi listo");
	        }
	        else if (porcentaje >= 100) {
	            txtProgreso.setText(" ¡Meta cumplida!");
	            progressBar.setValue(100);
	        }


			JOptionPane.showMessageDialog(this, "Ahorro agregado correctamente");
		}catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Error en los datos");
		
		}
	}
	LocalDate LeerFecha() {
		try {
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			return LocalDate.parse(txtfecha.getText(),formato);
		}catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Ingrese feccha en formato: dd/MM/yyyy");
		return null;
		}
	}
	double LeerMonto() {
		return Double.parseDouble(txtMonto.getText());
	}
	String LeerNota() {
		return txtnota.getText();
	}
	protected void do_btnBuscar_actionPerformed(ActionEvent e) {
		txtS.setText("");
		LocalDate fecha = LeerFecha();
		if (fecha == null) return; 
		ArrayList<Ahorro> resultados = control.buscarporFecha(fecha);
		if (resultados.size()>0) {
			
			Imprimir("Fecha\tHora\tMonto en S/.\tNota");
			for (int i = 0; i < resultados.size(); i++) {
				Ahorro ah = resultados.get(i);
				Imprimir( ah.getFecha()+"\t"+ah.getHora().withNano(0)+"\t"+ah.getMonto()+"\t"+ah.getNota());
			}
		}else JOptionPane.showMessageDialog(this, "No hay ahorros en esa fecha");
	}
	protected void do_btnModificar_actionPerformed(ActionEvent e) {
		Ahorro ah = control.buscar(LeerFecha());
		if ( ah != null) {
			ah.setFecha(LeerFecha());
			ah.setMonto(LeerMonto());
			ah.setNota(LeerNota());
			txtfecha.setText("");
			txtMonto.setText("");
			txtnota.setText("");
			txtS.setText("");
			Listado();
		}else JOptionPane.showMessageDialog(this, "El código no existe");
	}
	MetaAhoro metaAhoro = null;
	private JTextField txtTotalahorradi;
	private JTextField txtProgreso;
	protected void do_btnAñadir_actionPerformed(ActionEvent e) {
		if (txtMetaAhrr.getText().isEmpty() || txtMotAhorr.getText().isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Ingrese meta y motivación");
	        return;
	    }
    try {
		if ( metaAhoro == null) {
			metaAhoro = new MetaAhoro(Double.parseDouble(txtMetaAhrr.getText()), txtMotAhorr.getText());
	
		txtTextoMoti.setText("Tu meta es de S/. " + metaAhoro.getMeta() + " y tu motivación es para " + metaAhoro.getMotivo());
		txtMetaAhrr.setEditable(false);
		txtMotAhorr.setEditable(false);
	} else { JOptionPane.showMessageDialog(this, "La meta ya esta difinida!");}
	}catch (Exception ex) {
		JOptionPane.showMessageDialog(this, "Ingrese un valor numérico válido para la meta");
    }
	}
	protected void do_btnModificar1_actionPerformed(ActionEvent e) {
		 if (metaAhoro == null) {
		        JOptionPane.showMessageDialog(this, "Primero debe añadir una meta");
		        return;
		    }

		    try {
		        double nuevaMeta = Double.parseDouble(txtMetaAhrr.getText());
		        String nuevoMotivo = txtMotAhorr.getText();

		        metaAhoro.setMeta(nuevaMeta);
		        metaAhoro.setMotivo(nuevoMotivo);

		        txtTextoMoti.setText("Tu meta es de S/. " + metaAhoro.getMeta() +
		                             " y tu motivación es para " + metaAhoro.getMotivo());

		        txtMetaAhrr.setEditable(false);
		        txtMotAhorr.setEditable(false);

		        JOptionPane.showMessageDialog(this, "Meta modificada correctamente");

		    } catch (Exception ex) {
		        JOptionPane.showMessageDialog(this, "Datos inválidos");
		    }
	}
}

