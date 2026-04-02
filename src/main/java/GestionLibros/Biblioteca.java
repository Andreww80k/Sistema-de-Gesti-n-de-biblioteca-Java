/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionLibros;
import java.util.ArrayList;
import java.util.Queue; //Colas
import java.util.LinkedList;

/**
 *
 * @author ASUS
 */
public class Biblioteca {
    //Arraylists
    private ArrayList<Usuario> listaUsuarios;
    private ArrayList<Libros> listaLibros;
    //Colas
    private Queue<Libros> colaPrestamos;
    
    
    
    
    
    public Biblioteca(){
        listaLibros= new ArrayList<>();
        listaUsuarios=new ArrayList<>();
        colaPrestamos= new LinkedList<>();
    }
    
   
  
    //metodo de crear Usuario
    public void agregarUsuario(Usuario usuario){
    listaUsuarios.add(usuario);
    }
    
    
    
    // Prestar libro con colas
    public void prestarLibro(int indice){
    if(indice>=0 && indice<listaLibros.size()){
    Libros libro = listaLibros.remove(indice);
    colaPrestamos.add(libro);
    System.out.println("Libro prestado sin novedad");
    }else{
    System.out.println("Indice no valido");
    }
    }
    
    
    //Devolución del Libro--poll
    
    public void devolverLibro(){
    if(!colaPrestamos.isEmpty()){
    Libros libro = colaPrestamos.poll();
    listaLibros.add(libro);
    System.out.println("Libro devuelto sin novedad");
    }else{
    System.out.println("No tenemos libros en flujo de prestamo");
    }
    }
    
  
    
    
    
    //Listar usuarios
    
    public void listarUsuarios(){
    if(listaUsuarios.isEmpty()){
    System.out.println("No existen usuarios registrados");
    }else{
    for(int i = 0; i<listaUsuarios.size();i++){
    System.out.println(i+ "." +listaUsuarios.get(i));
    }
    }
    
    }
    
    //Eliminar Usuarios
    
    public void eliminarUsuario(int indice){
    if(indice >= 0 && indice <listaUsuarios.size()){
    listaUsuarios.remove(indice);
    }else{
    System.out.println("Indice invalido");
    }
    
    
    }
    
    
    
    
    
    
    //Metodo de crear libro
    
    public void agregarLibro(Libros libro){
    listaLibros.add(libro);
    }
    
    //Metodo para Listar libros
    
    public void listaLibros(){
    if(listaLibros.isEmpty()){
    System.out.println("No hay libros registrados");
    }
    else{
    for(int i =0; i<listaLibros.size(); i++){
    System.out.println(i + "." + listaLibros.get(i));
        }
     }
    
    }
    
    
    //Metodo de Actualización 
    
    
    public void actualizarLibro(int indice, String nuevoTitulo, String nuevoAutor, String nuevaDescripcion){
    if(indice>=0 && indice< listaLibros.size()){
    Libros libro = listaLibros.get(indice);
    libro.setTitulo(nuevoTitulo);
    libro.setAutor(nuevoAutor);
    libro.setDescripcion(nuevaDescripcion);
           
  } else{
    System.out.println("Indice invalido, no se puede actualizar el libro");
    }
    }
    
    
    
    //Metodo de eliminar
    public void eliminarLibro(int indice){
    if (indice >=0 && indice< listaLibros.size()){
    listaLibros.remove(indice);
    }
    else{
    System.out.println("Error al Eliminar");
    }
    }
    
    
    
    // Buscar Libro
    
    public void buscarLibro(String titulo){
    boolean localizado = false;
    
    for(Libros libro: listaLibros){
    if(libro.getTitulo().equalsIgnoreCase(titulo)){
    System.out.println("Encontramos tu libro"+ libro);
    localizado= true;
    }
    }
    if(!localizado){
    System.out.println("Libro no encontrado");
    }
    }
}
