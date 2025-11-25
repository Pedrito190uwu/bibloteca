import model.*;
import repository.*;
import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static LibroRepo lr = new LibroRepo();
    static SocioRepo sr = new SocioRepo();
    static PrestamoRepo pr = new PrestamoRepo();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Libros  2.Socios  3.Prestamos  0.Salir");
            switch (sc.next()) {
                case "1": libros(); break;
                case "2": socios(); break;
                case "3": prestamos(); break;
                case "0": return;
            }
        }
    }

    static void libros() {
        System.out.println("1.Agregar 2.Buscar 3.Listar 4.Modificar 5.Eliminar");
        switch (sc.next()) {
            case "1":
                Libro l = new Libro();
                System.out.print("ISBN: "); l.isbn = sc.next();
                System.out.print("Titulo: "); l.titulo = sc.next();
                lr.insertar(l);
                break;
            case "2":
                System.out.print("ISBN/Titulo: ");
                System.out.println(lr.buscar(sc.next()));
                break;
            case "3":
                lr.listar().forEach(x -> System.out.println(x.isbn + " - " + x.titulo + " (" + (x.disponible?"Disp":"No") + ")"));
                break;
            case "4":
                System.out.print("ISBN: "); Libro m = lr.buscar(sc.next());
                if (m!=null){ System.out.print("Nuevo titulo: "); m.titulo=sc.next(); lr.actualizar(m);}
                break;
            case "5":
                System.out.print("ISBN: "); System.out.println(lr.eliminar(sc.next())?"Eliminado":"No se puede");
        }
    }

    static void socios() {
        System.out.println("1.Registrar 2.Buscar 3.Listar 4.Modificar 5.Baja");
        switch (sc.next()) {
            case "1":
                Socio s=new Socio();
                System.out.print("DNI: "); s.dni=sc.next();
                System.out.print("Nombre: "); s.nombre=sc.next();
                sr.insertar(s);
                break;
            case "2":
                System.out.print("DNI: "); System.out.println(sr.buscar(sc.next()));
                break;
            case "3":
                sr.listar().forEach(x-> System.out.println(x.dni+" - "+x.nombre));
                break;
            case "4":
                System.out.print("DNI: "); Socio m=sr.buscar(sc.next());
                if (m!=null){ System.out.print("Nuevo nombre: "); m.nombre=sc.next(); sr.actualizar(m);}
                break;
            case "5":
                System.out.print("DNI: "); System.out.println(sr.eliminar(sc.next())?"Eliminado":"No se puede");
        }
    }

    static void prestamos() {
        System.out.println("1.Prestar 2.Devolver");
        switch (sc.next()) {
            case "1":
                System.out.print("ISBN: "); String i=sc.next();
                System.out.print("DNI: "); String d=sc.next();
                System.out.println(pr.prestar(i,d)?"Prestado":"No disponible");
                break;
            case "2":
                System.out.print("ISBN: "); System.out.println(pr.devolver(sc.next())?"Devuelto":"Error");
        }
    }
}
