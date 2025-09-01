package tablasenpestanas_23a;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class VentanaTablas extends JFrame {
    // Campos
    private JTabbedPane jtpTablas;
    // Tabla 1
    private JPanel jpnlTabla1;
    private JTable jtblTabla1;
    // Tabla 2
    private JPanel jpnlTabla2;
    private JTable jtblTabla2;
    private DefaultTableModel dtmTabla2;
    // Tabla 3
    private JPanel jpnlTabla3;
    private JTable jtblTabla3;
    
    // Nombres de columnas de las tablas
    String[] nombreCols = {"Nombre", "Apellido", "Pasatiempo", 
        "Años de Práctica", "Soltero(a)"};
    
    // Datos de las tablas
    Object[][] datos = {
        {"María", "Campos", "Esquiar", 5, false}, 
        {"Juan", "López", "Patinar", 3, true}, 
        {"Carmen", "Martínez", "Escalar", 2, false}, 
        {"Marcos", "Andrade", "Correr", 7, true}, 
        {"Angela", "Pérez", "Nadar", 4, false}
    };
    
    // Constructor
    public VentanaTablas() {
        super("Ejemplos de tablas");
        
        this.setBounds(0, 0, 600, 200);
        
        // Administrador de esquemas por omisión: BorderLayout
        
        // Tabla 1
        
        // Crear panel para la tabla 1
        jpnlTabla1 = new JPanel(new BorderLayout());
        
        // Crear tabla 1 a partir de los datos y nombres de columnas
        jtblTabla1 = new JTable(datos, nombreCols);
        
        // Agregar tabla al panel dentro de un panel de desplazamiento
        jpnlTabla1.add(new JScrollPane(jtblTabla1));
        

        // Tabla 2
        
        // Crear panel para la tabla 2
        jpnlTabla2 = new JPanel(new BorderLayout());
        
        // Crear modelo a partir de los datos y nombres de columnas
        dtmTabla2 = new DefaultTableModel(datos, nombreCols);
        
        // Crear tabla a partir del modelo
        jtblTabla2 = new JTable(dtmTabla2);
        
        // Agregar tabla al panel dentro de un panel de desplazamiento
        jpnlTabla2.add(new JScrollPane(jtblTabla2));
                
        // Una vez creada la tabla con su modelo se pueden agregar columnas
        String[] nuevaCol= {"Flan", "Pastel", "Helado", "Barquillo", 
            "Manzana" };

        // Agregar una nueva columna al lado derecho de la tabla
        dtmTabla2.addColumn("Postre", nuevaCol);
        
        // También se pueden agregar filas dinámicamente
        Object[] nuevaFila={"Pepe", "Grillo", "Tenis", 5, false, "Pera"}; 
        dtmTabla2.addRow(nuevaFila);
        
        // Borrar la segunda fila
        dtmTabla2.removeRow(1);
        
        // Modificar segunda fila tercera columna
        dtmTabla2.setValueAt("Motañismo", 1, 2);

        // Tabla 3
        
        // Crear panel para la tabla 3
        jpnlTabla3 = new JPanel(new BorderLayout());
        
        // Crear objeto del modelo propio
        ModeloTablaCUCEA mtc = new ModeloTablaCUCEA();
        
        // Crear tabla a partir del modelo
        jtblTabla3 = new JTable(mtc);
        
        // Agregar tabla al panel dentro de un panel de desplazamiento
        jpnlTabla3.add(new JScrollPane(jtblTabla3));
        
        // Crear JTabbedPane y agregar los paneles a las pestañas
        
        jtpTablas = new JTabbedPane();
        
        jtpTablas.addTab("Tabla 1", jpnlTabla1);
        jtpTablas.addTab("Tabla 2", jpnlTabla2);
        jtpTablas.addTab("Tabla 3", jpnlTabla3);
        
        // Agregar el objeto JTabbedPane a la región central del BorderLayout
        // de la ventana
        
        this.add(jtpTablas); // == this.add(jtpTablas, BorderLayout.CENTER);
        
        this.setVisible(true);
    }
    
}
