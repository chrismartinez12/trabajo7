package martinez;

 final class AudioLibro extends libro {

    private int duracion;
    private String narrador;

    protected AudioLibro(String titulo, String autor, int ejemplares, int prestados, int duracion, String narrador) {
		super(titulo, autor, ejemplares, prestados);
		this.duracion = duracion;
		this.narrador = narrador;
	}
    
    protected AudioLibro(AudioLibro copia) {
		this.duracion = copia.duracion;
		this.narrador = copia.narrador;
	}

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getNarrador() {
        return narrador;
    }

    public void setNarrador(String narrador) {
        this.narrador = narrador;
    }

    @Override
    public String toString() {
        return "[AUDIOLIBRO] " + super.toString() +
                ", Duración: " + duracion + " min" +
                ", Narrador: " + narrador;
    }
}
