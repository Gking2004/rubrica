import java.io.*;
class Contatto implements Serializable{
  private String nome;
  private String cognome;
  private String telefono;
  private int id;
  public Contatto(int id){
    nome=MieFunzioni.leggiString("Inserisci nome contatto : ");
    cognome=MieFunzioni.leggiString("Inserisci congnome contatto : ");
    telefono=MieFunzioni.leggiString("Inserisci numero contatto : ");
    this.id=id;
  }
  public String toString(){
    String s="Nome : "+nome+"\nCognome : "+cognome+"\nTelefono : "+telefono+"\nID : "+id;
    return s;
  }
public String getNome() {
	return nome;
}
public void setNome(String nome) {
	this.nome = nome;
}
public String getCognome() {
	return cognome;
}
public void setCognome(String cognome) {
	this.cognome = cognome;
}
public String getTelefono() {
	return telefono;
}
public void setTelefono(String telefono) {
	this.telefono = telefono;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
  
}