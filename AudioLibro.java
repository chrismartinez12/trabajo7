package martinez;

public class Manga extends libro /*, MaterialDigital*/ {
	//el error es que una clase no puede extender más de una clase.
	// Se aplica la regla de herencia simple, que permite
	// tener una única superclase directa
	
	    private int numeroTomo;
	    private String ilustrador;
  
	    public Manga(String titulo, String autor, int ejemplares, int prestados, int numeroTomo, String ilustrador) {
			super(titulo, autor, ejemplares, prestados);
			this.numeroTomo = numeroTomo;
			this.ilustrador = ilustrador;
		}
		protected Manga(Manga copia) {
			this.numeroTomo = copia.numeroTomo;
			this.ilustrador = copia.ilustrador;
		}


		public int getNumeroTomo() {
	        return numeroTomo;
	    }

	    public void setNumeroTomo(int numeroTomo) {
	        this.numeroTomo = numeroTomo;
	    }

	    public String getIlustrador() {
	        return ilustrador;
	    }

	    public void setIlustrador(String ilustrador) {
	        this.ilustrador = ilustrador;
	    }

	    @Override
	    public String toString() {
	        return "[MANGA] " + super.toString() +
	                ", Tomo: " + numeroTomo +
	                ", Ilustrador: " + ilustrador;
	    }	   	
}
