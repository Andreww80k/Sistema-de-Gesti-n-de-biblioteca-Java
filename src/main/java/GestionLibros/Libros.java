/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionLibros;

/**
 *
 * @author ASUS
 */
public class Libros{
    private String titulo;
    private String autor;
    private String descripcion;
    
    
    // Constructores
    
    public Libros(String titulo,String autor,String descripcion){
        this.titulo=titulo;
        this.autor=autor;
        this.descripcion=descripcion;
    }
    
    //Metodos de Getters y Setters

public String getTitulo(){return titulo;}
public void setTitulo(String titulo){this.titulo =titulo;}

public String getAutor(){return autor;}
public void setAutor(String autor){this.autor =autor;}

public String getDescripcion(){return descripcion;}
public void setDescripcion(String descripcion){this.descripcion= descripcion;}

@Override
public String toString(){
return "Titulo:"+ titulo +",Autor"+ autor+ ",Descripción"+descripcion; 
}
}




