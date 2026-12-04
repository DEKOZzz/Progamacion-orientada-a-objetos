package p103_ClienteFactura;

public class Factura {
	private String Folio;
	private String Fecha;
	private Cliente Cliente;
	private double Total;

	public Factura() {
	}

	public Factura(String folio, String fecha, Cliente cliente, double total) {
		Folio = folio;
		Fecha = fecha;
		Cliente = cliente;
		Total = total;
	}

	public String getFolio() {
		return Folio;
	}

	public void setFolio(String folio) {
		Folio = folio;
	}

	public String getFecha() {
		return Fecha;
	}

	public void setFecha(String fecha) {
		Fecha = fecha;
	}

	public Cliente getCliente() {
		return Cliente;
	}

	public void setCliente(Cliente cliente) {
		Cliente = cliente;
	}

	public double getTotal() {
		return Total;
	}

	public void setTotal(double total) {
		Total = total;
	}

	@Override
	public String toString() {
		return "Factura [Folio=" + Folio + ", Fecha=" + Fecha + ", Cliente=" + Cliente
				+ ", Total=" + Total + "]";
	}
}
