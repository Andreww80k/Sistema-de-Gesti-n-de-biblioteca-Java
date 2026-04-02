/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionLibros;

import java.util.Scanner;


/**
 *
 * @author ASUS
 */
public class Main {
   
    public static void main(String[]args){
       Scanner sc = new Scanner(System.in);
       Biblioteca biblioteca = new Biblioteca();
       
       int option;
       
       do{
       System.out.println("== Biblioteca Virtual Numpaque´s ==");
       System.out.println("Por favor escoge una de las opciones");
       System.out.println("1/Agregar un libro");
       System.out.println("2/Visualizar Libros");
       System.out.println("3/Actualizar Libros");
       System.out.println("4/Eliminar Libro");
       System.out.println("5/Registrar Usuarios");
       System.out.println("6/Mostrar usuarios");
       System.out.println("7/Prestar Libros");
       System.out.println("8/Devolución de Libros");
       System.out.println("9/Busqcar Libros");
      System.out.println("10/Salir");
       option= sc.nextInt();
       sc.nextLine();
       
       
       switch (option){
       
           case 1: 
           System.out.print("Titulo");
           String titulo = sc.nextLine();

           System.out.print("Autor");
           String autor = sc.nextLine();
           
           System.out.print("Descripción");
           String descripcion = sc.nextLine();
           
           biblioteca.agregarLibro(new Libros(titulo,autor,descripcion));
          
           break;
           
           
           case 2:
           biblioteca.listaLibros();
           break;
           
           
           
           case 3:
           biblioteca.listaLibros();
           System.out.print("Ingrese el indice de la lista  a editar");
           int idEditar= sc.nextInt();
           sc.nextLine();
           
           System.out.print("Nuevo titulo");
           String nuevoTitulo=sc.nextLine();
           
           System.out.print("Nuevo autor");
           String nuevoAutor=sc.nextLine();
           
           System.out.print("Nueva Descripcion");
           String nuevaDescripcion=sc.nextLine();
           
 
           
           biblioteca.actualizarLibro(idEditar,nuevoTitulo,nuevoAutor,nuevaDescripcion);
           break;

           
           case 4:
           biblioteca.listaLibros();
           System.out.print("Ingresa el indice de la lista a eliminar");
           int idEliminar=sc.nextInt();
           sc.nextLine();
           
           
           biblioteca.eliminarLibro(idEliminar);
           break;
     
       
           case 5:   
          System.out.print("Nombre del usuario");
          String nombre = sc.nextLine();
          
          
          System.out.print("Cedula del usuario");
          int cedula= sc.nextInt();
          sc.nextLine();
          
          biblioteca.agregarUsuario(new Usuario(nombre,cedula));
          break;
          
          
           case 6:
               biblioteca.listarUsuarios();
               break;
               
               
               
           case 7:
               biblioteca.listaLibros();
               System.out.print("Ingresa un libro para prestar");
               int indicePrestamo = sc.nextInt();
               sc.nextLine();
               biblioteca.prestarLibro(indicePrestamo);
               break;
               
               
           case 8:
            biblioteca.devolverLibro();
            break;
             
           
            
           case 9: 
               
               System.out.print("Ingresa el Titulo del libro que deseas buscar");
               String tituloBuscar= sc.nextLine();
                
               biblioteca.buscarLibro(tituloBuscar);
               break;
            
            
       }
       
             
       } while(option !=10);
               System.out.println("Vuelva pronto!");
               
               
               
               
          
        }
        
   
    
}
