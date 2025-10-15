import java.io.*;
import java.util.Vector;
class Rubrica implements Serializable{
  private Vector<Contatto> rubrica;
  private int contatoreID;
  public Rubrica(){
    contatoreID=0;
    rubrica=new Vector<Contatto>();
  }
  public void add(){
    Contatto c= new Contatto(contatoreID);
    rubrica.addElement(c);
    contatoreID++;
  }
  public void cercaByName(String nome){
    int size=rubrica.size();
    boolean x=true;
    for(int i=0;i<size;i++){
      if(rubrica.elementAt(i).getNome().equals(nome)){
        System.out.println("Contatto eliminato :\n"+rubrica.elementAt(i).toString());
        x=false;
      }
    }
    if(x){
      System.out.println("Contatto non trovato!");
    }
  }
  public void cercaBySurname(String cognome){
    int size=rubrica.size();
    boolean x=true;
    for(int i=0;i<size;i++){
      if(rubrica.elementAt(i).getCognome().equals(cognome)){
        System.out.println("Contatto eliminato :\n"+rubrica.elementAt(i).toString());
        x=false;
      }
    }
    if(x){
      System.out.println("Contatto non trovato!");
    }
  }
 /* public void cercaByID(int id){
    int size=rubrica.size();
    boolean x=true;
    for(int i=0;i<size;i++){
      if(rubrica.elementAt(i).getId()==id){
        System.out.println("Contatto eliminato :\n"+rubrica.elementAt(i).toString());
        x=false;
      }
    }
    if(x){
      System.out.println("Contatto non trovato!");
    }
  }*/
 /* public void deleteByName(String nome){
    int size=rubrica.size();
    boolean x=true;
    for(int i=0;i<size;i++){
      if(rubrica.elementAt(i).getNome().equals(nome)){
        System.out.println("Contatto eliminato :\n"+rubrica.elementAt(i).toString());
        rubrica.removeElementAt(i);
        x=false;
      }
    }
    if(x){
      System.out.println("Contatto non trovato!");
    }
  }
  public void deleteBySurname(String cognome){
    int size=rubrica.size();
    boolean x=true;
    for(int i=0;i<size;i++){
      if(rubrica.elementAt(i).getCognome().equals(cognome)){
        System.out.println("Contatto eliminato :\n"+rubrica.elementAt(i).toString());
        rubrica.removeElementAt(i);
        x=false;
      }
    }
    if(x){
      System.out.println("Contatto non trovato!");
    }
  }*/
  public void deleteByID(int id){
    int size=rubrica.size();
    boolean x=true;
    for(int i=0;i<size;i++){
      if(rubrica.elementAt(i).getId()==id){
        System.out.println("Contatto eliminato :\n"+rubrica.elementAt(i).toString());
        rubrica.removeElementAt(i);
        x=false;
      }
    }
    if(x){
      System.out.println("Contatto non trovato!");
    }
  }
  public String toString(){
    String s="Rubrica :  \n\n";
    int size=rubrica.size();
    for(int i=0;i<size;i++){
      s=s+(i+1)+")\n"+rubrica.elementAt(i).toString()+"\n";
    }
    return s;
  }
}