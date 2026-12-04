package p105_PuntoTriangulo;

public class Triangulo {
	private Punto V1;
	private Punto V2;
	private Punto V3;

	public Triangulo() {
	}

	public Triangulo(Punto v1, Punto v2, Punto v3) {
		V1 = v1;
		V2 = v2;
		V3 = v3;
	}

	public Punto getV1() {
		return V1;
	}

	public void setV1(Punto v1) {
		V1 = v1;
	}

	public Punto getV2() {
		return V2;
	}

	public void setV2(Punto v2) {
		V2 = v2;
	}

	public Punto getV3() {
		return V3;
	}

	public void setV3(Punto v3) {
		V3 = v3;
	}

	public double getPerimetro() {
		return V1.getDistancia(V2) + V2.getDistancia(V3) + V3.getDistancia(V1);
	}

	public String getTipo() {
		double distancia12 = V1.getDistancia(V2);
		double distancia23 = V2.getDistancia(V3);
		double distancia31 = V3.getDistancia(V1);
		boolean iguales12y23 = Math.abs(distancia12 - distancia23) < 1e-9;
		boolean iguales23y31 = Math.abs(distancia23 - distancia31) < 1e-9;
		boolean iguales31y12 = Math.abs(distancia31 - distancia12) < 1e-9;

		if (iguales12y23 && iguales23y31) {
			return "Equilatero";
		}
		if (iguales12y23 || iguales23y31 || iguales31y12) {
			return "Isoseles";
		}
		return "Escaleno";
	}

	@Override
	public String toString() {
		return "Triangulo [V1=" + V1 + ", V2=" + V2 + ", V3=" + V3 + "]";
	}
}
