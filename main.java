package martinez;

public class main {

	public static void main(String[] args) {

		        Manga manga1 = new Manga("Naruto", "Masashi Kishimoto", 5, 1, 2, "Masashi Kishimoto");

		        Manga manga2 = new Manga("One Piece", "Eiichiro Oda", 3, 105, 3, "Eiichiro Oda");

		        AudioLibro audio1 = new AudioLibro("El Principito", "Antoine de Saint-Exupéry", 4, 120, 60, "Juan Pérez");

		        AudioLibro audio2 = new AudioLibro("1984", "George Orwell",2, 600, 120, "Carlos Gómez");

		        Manga mangacopia = new Manga (manga1); 
		        
		        
		        // prestamos
		        manga1.prestamo();
		        manga1.prestamo();
		        manga1.devolucion();
		        
		        manga2.prestamo();
		        manga2.prestamo();
		        manga2.devolucion();

		        audio1.prestamo();
		        audio1.prestamo();
		        audio1.devolucion();
		        
		        audio2.prestamo();
		        audio2.prestamo();
		        audio2.devolucion();

		        //narrador
		        audio2.setNarrador("Leandro Ortega");

		        System.out.println("\n=== ESTADO FINAL ===");
		        System.out.println(manga1);
		        System.out.println(manga2);
		        System.out.println(audio1);
		        System.out.println(audio2);
		    }
		}
