import java.io.*;
class Main implements Serializable {
  public static void main(String[] args) {
    Rubrica rubrica = new Rubrica();
    String menu="1 - Aggiungi contatto\n2 - Elimina per ID\n3 - Cerca per nome\n4 - Carica dati\n5 - Salva dati\n6 - Salva ed esci\n7 - Stampa elenco\n8 - Esci\nSeleziona == ";
    int selezione;
    do{
    switch(selezione=MieFunzioni.leggiIntero(menu)){
      case 1:
        rubrica.add();
      break;
      case 2:
        rubrica.deleteByID(MieFunzioni.leggiIntero("Inserigi l'ID del contatto da eliminare == "));
        break;
      case 3:
          rubrica.cercaByName(MieFunzioni.leggiString("Inserigi nome del contatto da cercare == "));
        break;
      case 4:
        try
          {
        FileInputStream f =new FileInputStream("rubrica.dat");
        ObjectInputStream fIN=new ObjectInputStream(f);
            rubrica=(Rubrica) fIN.readObject();
            f.close();
        }catch(Exception e){
          System.out.println("Eccezione : "+e.getMessage());
        }
        System.out.println("Dati Caricati!");
        break;
      case 5:
          try
          {
        FileOutputStream f =new FileOutputStream("rubrica.dat");
        ObjectOutputStream fOUT=new ObjectOutputStream(f);
            fOUT.writeObject(rubrica);
            fOUT.flush();
            f.close();
        }catch(Exception e){
          System.out.println("Eccezione : "+e.getMessage());
        }
        System.out.println("Dati Salvati!");
        break;
      case 6:
         try
          {
        FileOutputStream f =new FileOutputStream("rubrica.dat");
        ObjectOutputStream fOUT=new ObjectOutputStream(f);
            fOUT.writeObject(rubrica);
            fOUT.flush();
            f.close();
        }catch(Exception e){
          System.out.println("Eccezione : "+e.getMessage());
        }
        selezione=8;
        System.out.println("Dati Salvati!\nGrazie ed arrivederci!");
        break;
      case 7:
         System.out.println(rubrica.toString());
        break;
      case 8:
         System.out.println("Grazie ed Arrivederci!");
        break;
      default:
        System.out.println("Selezione errata!");
        break;
    }
    }while(selezione!=8);
     
  }
}