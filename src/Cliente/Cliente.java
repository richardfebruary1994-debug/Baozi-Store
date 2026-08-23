package Cliente;

import java.util.Objects;

//Pojo
public class Cliente {
	private string nome;
	private int desde;
	
	}
	
	
// construtor
public Cliente(string nome, int desde) {
	super();
	this.nome = nome;
	this.desde = desde;
	
}public Cliente() {
	super();

}

// Getters and Setters
// Metodos de captura e configuração
public string getNome() {
	return nome;
}
public void setNome(string nome) {
	this.nome = nome;
}
public int getDesde() {
	return desde;
}
public void setDesde(int desde) {
	this.desde = desde;
}
@Override
public String toString() {
	return "Cliente [desde=" + desde + "]";
}
@Override
public int hashCode() {
	return Objects.hash(Integer.valueOf(desde));
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Cliente other = (Cliente) obj;
	return desde == other.desde;
}



