package martinez;

public class MaterialDigital{
	
 private double tamanoArchivo;

 protected MaterialDigital() {
	super();
 }

 protected MaterialDigital(double tamanoArchivo) {
	super();
	this.tamanoArchivo = tamanoArchivo;
 }

 public double getTamanoArchivo() {
	return tamanoArchivo;
 }

 public void setTamanoArchivo(double tamanoArchivo) {
	this.tamanoArchivo = tamanoArchivo;
 }


}
