/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DATOS;
import MODELO.Empleado;
/**
 *
 * @author cc_laboratorio
 */
public class ScriptSql {
    public static String insertarEmpleado(Empleado e){
    String sql="insert into empleado Values("+
                e.getIdEmpleado()+",'"
               +e.getNombre()+"','"
               +e.getApellido1()+"','"+
                e.getApellido2()+"','"+e.getPuesto()+"',"+e.getSueldo()+")";
    return sql;
}
public static String SelecionarTodos(){
    String sql="select*from empleado";
    return sql;
}
public static String actualizarEmpleados(int id,Empleado e){
    String sql="update empleado set Nombre='"+
    e.getNombre()+"', Apellido1='"+e.getApellido1()+"', "
                + "Apellido2='"+e.getApellido2()+"', "
                + "Puesto='"+e.getPuesto()+"', "
                + "Sueldo="+e.getSueldo()+" "
                + "Where IdEmpleado="+id;
    return sql;
}
public static String eliminarEmpleado(int id){
    String sql="delete from mpleado where IdEmpleado="+id;
    return sql;
}
public static String buscarEmpleado(int id){
    String sql="select*from empleado where IdEmpleado="+id;
return sql;
}
}
