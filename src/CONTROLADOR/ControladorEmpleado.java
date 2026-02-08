/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CONTROLADOR;
import MODELO.Empleado;
import VISTA.RegistroEmpleado;
import DATOS.ScriptSql;
import DATOS.conexionMySQL;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author CC_Laboratorio
 */
public class ControladorEmpleado implements ActionListener{
Empleado emp;
RegistroEmpleado re;
    conexionMySQL mic;
    Statement t;
    public ControladorEmpleado(Empleado emp, RegistroEmpleado re) throws SQLException {
        this.emp = emp;
        this.re = re;
        mic=new conexionMySQL("empresa");
        mic.conectar();
    }
public void inicio(){
    re.setTitle("REGISTO DE EMPLEADOS");
    re.setLocationRelativeTo(null);
    re.btnlimpiar.addActionListener(this);
    re.btninsertar.addActionListener(this);
    
}
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getActionCommand().equals("Limpiar")){
            re.jTextField1.setText(null);
            re.jTextField2.setText(null);
            re.jTextField3.setText(null);
            re.jTextField4.setText(null);
            re.jTextField5.setText(null);
            re.jTextField6.setText(null);
            re.jTextField1.requestFocus();
        }
        if(e.getActionCommand().equals("Insertar")){
            try {
                t=null;
                emp.setIdEmpleado(Integer.parseInt(re.jTextField1.getText()));
                emp.setNombre(re.jTextField2.getText());
                emp.setApellido1(re.jTextField3.getText());
                emp.setApellido2(re.jTextField4.getText());
                emp.setPuesto(re.jTextField5.getText());
                emp.setSueldo(Integer.parseInt(re.jTextField6.getText()));
                t=mic.getConexion().createStatement();
                String sql=ScriptSql.insertarEmpleado(emp);
                t.executeUpdate(sql);
            } catch (SQLException ex) {
                Logger.getLogger(ControladorEmpleado.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
}
