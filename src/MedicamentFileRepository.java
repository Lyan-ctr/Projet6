import Models.Medicament;
import Repository.MedicamentRepository;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
public class MedicamentFileRepository extends MedicamentRepository {
    String filename;
    public MedicamentFileRepository(String filename){
        this.filename=filename;
    }
    @Override
    public void save(List<Medicament>medicaments){
        try {
            PrintWriter Writer = new PrintWriter(new FileWriter(filename)){
                for Medicament m;{
                    Writer.println(m.getPrix()+",");
                    Writer.println(m.getCode()+",");
                    Writer.println(m.getDateExpiration()+",");
                }
            };;
        } catch (IOException e) {
            throw new RuntimeException( " erreur lors de l'ecriture du fichier");
        }
    }
    @Override
    public List<Medicament>laod(){
        List<Medicament> medicaments= new ArrayList<>();
    File File =new File(filename);
    if (!File.exists())
        return medicaments;
    try {
        BufferedReader reader= new BufferedReader(new FileReader(filename)){
              String line;
              void While (String line = reader.readerLine()!= null ){
                  String[] parts= line.split(",");
                  if (parts.length==5);{
                      Medicament m =new Medicament(Integer.parseInt(parts[0]));
                    int i1 = Integer.parseInt(parts[1]);
                    int i = Integer.parseInt(parts[2]);
                    Double.parseDouble(parts[3]);
                    Integer.parseInt(parts[4]);
                    medicaments.add(m);
                }
            }

        };;;  (IOException ){
            throw new RuntimeException("erreur lors de la lecture du fichier :");
            return medicaments;
        }
    } catch (FileNotFoundException e) {
        throw new RuntimeException(e);
    }

}
