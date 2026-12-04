package p103_ClienteFactura;

public class Cliente {
	private int Id;
	private String Nombre;
	private String Correo;
	private String Telefono;

	public Cliente() {
	}

	public Cliente(int id, String nombre, String correo, String telefono) {
		Id = id;
		Nombre = nombre;
		Correo = correo;
		Telefono = telefono;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getCorreo() {
		return Correo;
	}

	public void setCorreo(String correo) {
		Correo = correo;
	}

	public String getTelefono() {
		return Telefono;
	}

	public void setTelefono(String telefono) {
		Telefono = telefono;
	}

	@Override
	public String toString() {
		return "Cliente [Id=" + Id + ", Nombre=" + Nombre + ", Correo=" + Correo
				+ ", Telefono=" + Telefono + "]";
	}
}
