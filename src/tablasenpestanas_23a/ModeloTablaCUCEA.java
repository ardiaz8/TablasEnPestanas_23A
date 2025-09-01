package tablasenpestanas_23a;

import javax.swing.table.AbstractTableModel;

public class ModeloTablaCUCEA extends AbstractTableModel {
    // Campos
    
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
    

    @Override
    public int getRowCount() {
        return datos.length; // Número de filas del arreglo bidimensional
    }

    @Override
    public int getColumnCount() {
        return nombreCols.length; // Número de columnas
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return datos[rowIndex][columnIndex];
    }
    
    @Override
    public String getColumnName(int col) {
        return nombreCols[col];
    }
    
    @Override
    public boolean isCellEditable(int fila, int col) {
        if(col > 1) {
            return true;
        } else {
            return false;
        }
    }
    
    @Override
    public void setValueAt(Object nuevoValor, int fila, int col) {
        // Cambiar valor en el arreglo
        datos[fila][col] = nuevoValor;
        // Forzar a que se actualice la celda de la tabla
        this.fireTableCellUpdated(fila, col);
    }
    
    @Override
    public Class getColumnClass(int col) {
        Class clase = null;
        
        // Verificar que la tabla no esté vacía
        if(datos.length > 0) {
            // Regresar la clase de la columna de la primera fila
            return datos[0][col].getClass();
        }
        
        return clase;
    }
    
}
