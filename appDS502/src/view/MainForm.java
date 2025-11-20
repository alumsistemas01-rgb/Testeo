package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JSeparator;

public class MainForm extends JFrame implements ActionListener {

    private JDesktopPane main_panel;
    private JMenuBar main_menu;
    private JMenu menu_1;
    private JMenuItem opc_1, opc_2, opc_3;
    private JSeparator sep;
    
    public MainForm() {
        super();

        ConfigurarFormulario();
        ConfigurarControles();
    }

    private void ConfigurarFormulario() {
        this.setTitle("Ventana Principal");
        this.setSize(800, 700);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void ConfigurarControles() {
        main_panel = new JDesktopPane();

        main_menu = new JMenuBar();

        menu_1 = new JMenu("Mantenimiento");

        opc_1 = new JMenuItem("Personal");
        opc_1.addActionListener(this);

        opc_2 = new JMenuItem("Cargo");
        opc_2.addActionListener(this);
        
        sep = new JSeparator();
        
        opc_3 = new JMenuItem("Salir");
        opc_3.addActionListener(this);
        
        menu_1.add(opc_1);
        menu_1.add(opc_2);
        menu_1.add(sep);
        menu_1.add(opc_3);

        main_menu.add(menu_1);
        setJMenuBar(main_menu);

        this.add(main_panel);
    }
    
    public void AbrirFrm(JInternalFrame frm) {
        if (!frm.isVisible()) {
            main_panel.add(frm);
            frm.setLocation((main_panel.getWidth() - frm.getWidth()) / 2, (main_panel.getHeight() - frm.getHeight()) / 2);
            frm.setVisible(true);
        } else {
            frm.toFront();
            frm.requestFocus();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == opc_1) {
            PersonalForm app_personal = PersonalForm.getInstancia();
            AbrirFrm(app_personal);
        } else if (e.getSource() == opc_2) {
            
        } else if (e.getSource() == opc_3) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        MainForm app_menu = new MainForm();
        app_menu.setVisible(true);
    }
}

