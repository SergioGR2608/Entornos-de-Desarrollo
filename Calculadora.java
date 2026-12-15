package paquete;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Rectangle;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Calculadora {
	JFrame jfrFormulario = null;
	JPanel jpnPanel = null;
	JPanel jpnPanelBotones = null;
	JPanel jpnPanelVisor = null;
	
	//BOTONES
	JButton jbBoton0 = null;
	JButton jbBoton1 = null;
	JButton jbBoton2 = null;
	JButton jbBoton3 = null;
	JButton jbBoton4 = null;
	JButton jbBoton5 = null;
	JButton jbBoton6 = null;
	JButton jbBoton7 = null;
	JButton jbBoton8 = null;
	JButton jbBoton9 = null;
	JButton jbBotonMas = null;	
	JButton jbBotonMenos = null;
	JButton jbBotonX = null;
	JButton jbBotonDivision = null;
	JButton jbBotonRC = null;
	JButton jbBotonDer = null;
	JButton jbBotonComa = null;
	JButton jbBotonIzq = null;
	JButton jbBotonC = null;
	JButton jbBotonIgual = null;
	//PANEL DE TEXTO
	JTextField jtxCampoTexto = null;
	
	public Calculadora() {
		disenio();
		jfrFormulario.setVisible(true);
	}
	
	public void disenio()
	{
		//FORMULARIO
		jfrFormulario = new JFrame("Calculadora");
		jfrFormulario.setBounds(new Rectangle(210, 300));
		jfrFormulario.setDefaultCloseOperation(jfrFormulario.EXIT_ON_CLOSE);
		jfrFormulario.setLocationRelativeTo(null);
		
		//PANEL GENERAL
		jpnPanel = new JPanel();
		jpnPanel.setBounds(new Rectangle(400, 300));
		jpnPanel.setLayout(new BorderLayout());
		jpnPanel.setBackground(Color.LIGHT_GRAY);
		jfrFormulario.add(jpnPanel);
		
		//PANEL BOTONES
		jpnPanelBotones = new JPanel();
		jpnPanelBotones.setLayout(new GridLayout(5, 4, 0, 0));
		jpnPanelBotones.setBackground(Color.GRAY);
		jpnPanel.add(jpnPanelBotones, BorderLayout.CENTER);
		
		/*PANEL VISOR
		jpnPanelVisor = new JPanel();
		jpnPanel.add(jpnPanelVisor, BorderLayout.NORTH);*/
		
		//PANEL BOTONES
			//BOTONES
			//FILA 1
			jbBotonRC = new JButton("√");
			jpnPanelBotones.add(jbBotonRC);
			
			jbBotonComa = new JButton("'");
			jpnPanelBotones.add(jbBotonComa);
			
			jbBotonIzq = new JButton("◀");
			jpnPanelBotones.add(jbBotonIzq);
			
			jbBotonDer = new JButton("▶");
			jpnPanelBotones.add(jbBotonDer);
			
			//FILA 2
			jbBoton7 = new JButton("7");
			jpnPanelBotones.add(jbBoton7);
			
			jbBoton8 = new JButton("8");
			jpnPanelBotones.add(jbBoton8);
			
			jbBoton9 = new JButton("9");
			jpnPanelBotones.add(jbBoton9);
					
			jbBotonX = new JButton("x");
			jpnPanelBotones.add(jbBotonX);
	
			//FILA 3
			jbBoton4 = new JButton("4");
			jpnPanelBotones.add(jbBoton4);
			
			jbBoton5 = new JButton("5");
			jpnPanelBotones.add(jbBoton5);
			
			jbBoton6 = new JButton("6");
			jpnPanelBotones.add(jbBoton6);
			
			jbBotonMenos = new JButton("-");
			jpnPanelBotones.add(jbBotonMenos);
			
			//FILA 4
			jbBoton1 = new JButton("1");
			jpnPanelBotones.add(jbBoton1);
			
			jbBoton2 = new JButton("2");
			jpnPanelBotones.add(jbBoton2);
			
			jbBoton3 = new JButton("3");
			jpnPanelBotones.add(jbBoton3);
			
			jbBotonMas = new JButton("+");
			jpnPanelBotones.add(jbBotonMas);
			
			//FILA 5

			jbBotonC = new JButton("C");
			jpnPanelBotones.add(jbBotonC);
			
			jbBoton0 = new JButton("0");
			jpnPanelBotones.add(jbBoton0);
			
			jbBotonDivision = new JButton("÷");
			jpnPanelBotones.add(jbBotonDivision);
			
			jbBotonIgual = new JButton("=");
			jpnPanelBotones.add(jbBotonIgual);
		
		//PANEL VISOR
			//CAMPO DE TEXTO
			jtxCampoTexto = new JTextField();
			//jtxCampoTexto.setBounds(new Rectangle());
			//jpnPanelVisor.add(jtxCampoTexto);
			jtxCampoTexto.setPreferredSize(new Dimension(0, 60));
			jpnPanel.add(jtxCampoTexto, BorderLayout.NORTH);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Calculadora();
	}

}
