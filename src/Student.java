import java.util.LinkedList;
import java.util.Queue;

public class Student {
    private int numarMatricol;
    private String prenume;
    private String nume;
    private String formatieDeStudiu;

    public Student(int numarMatricol, String prenume, String nume, String formatieDeStudiu){
        this.numarMatricol=numarMatricol;
        this.prenume = prenume;
        this.nume = nume;
        this.formatieDeStudiu = formatieDeStudiu;
    }
    public String getPrenume() {
        return prenume;
    }
    public String getNume() {
        return nume;
    }
    public String getFormatieDeStudiu() {
        return formatieDeStudiu;
    }
    @Override
    public String toString(){
        return "Student: "+ nume + " " + prenume + "\n" + "Numarul Matricol: " + numarMatricol + "\n" + "Formatia de studiu: " + formatieDeStudiu;
    }

}
