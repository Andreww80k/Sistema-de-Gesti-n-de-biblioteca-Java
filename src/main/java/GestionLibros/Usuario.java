/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionLibros;

/**
 *
 * @author ASUS
 */
public class Usuario {
    
    private String nombre;
    private int cedula;
    
    
    //Constrctor del usuario
    
    public Usuario(String nombre, int cedula){
    this.nombre=nombre;
    this.cedula=cedula;
    }
    
    
    //Metodos getter y setters
    
    public String getNombre(){
    return nombre;
    
     }
    
    public void setNombre(String nombre){
    this.nombre=nombre;
    }
    
    public int getCedula(){
        return cedula;   
    }
    
    public void setCedula(int id){
    this.cedula=cedula;
    }
    
    
    //Metodo de Overrride
    
    
    @Override
    public String toString(){
    return "Usuario"+ nombre+ "Cedula de ciudadania"+ cedula;
    }
    
}
