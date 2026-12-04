package p099_Rectangulo;

public class Rectangulo {
    private float largo;
    private float ancho;

    public Rectangulo() {
    }

    public Rectangulo(float largo, float ancho) {
        this.largo = largo;
        this.ancho = ancho;
    }

    public float getLargo() {
        return largo;
    }

    public void setLargo(float largo) {
        this.largo = largo;
    }

    public float getAncho() {
        return ancho;
    }

    public void setAncho(float ancho) {
        this.ancho = ancho;
    }

    public float calcularArea() {
        return largo * ancho;
    }

    public float calcularPerimetro() {
        return 2 * (largo + ancho);
    }

    @Override
    public String toString() {
        return String.format("Rectangulo [Largo=%.2f, Ancho=%.2f]", largo, ancho);
    }
}
