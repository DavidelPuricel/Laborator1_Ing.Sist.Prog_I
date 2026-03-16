import java.util.*;

public class Main{
    public boolean esteStudent(List<Student> lista, Student cautat){
        for(Student student : lista){
            if(student.getPrenume().equals(cautat.getPrenume())&&student.getNume().equals(cautat.getNume())&&student.getFormatieDeStudiu().equals(cautat.getFormatieDeStudiu())){
                return true;
            }

        }
        return false;
    }
    public static void main (String[] args){

        Student s = new Student(600, "David", "Vulcu", "ISM21/2");
        Student s1 = new Student(120, "Alis", "Popa", "TI21/2");
        Student s2 = new Student (112, "Maria", "Popa", "TI21/2");
        Student s3 = new Student (113, "Petrica", "Petronel", "TI22/1");
        List<Student> lista = new ArrayList<>();
        lista.add(s);
        lista.add(s1);
        lista.add(s2);
        lista.add(s3);
        for(Student student : lista){
            System.out.println(student);
        }
//        Student cautat1 = new Student(120, "Alis", "Popa", "TI21/2");
//        Student cautat2 = new Student(112, "Maria", "Popa", "TI21/1");
//
//        Main aplicatie = new Main();
//
//        System.out.println("Student 1 exista: " + aplicatie.esteStudent(lista, cautat1));
//        System.out.println("Student 2 exista: " + aplicatie.esteStudent(lista, cautat2));

        Set<Student> setStudenti = new HashSet<>();
        setStudenti.addAll(lista);

        Student cautat1 = new Student(120, "Alis", "Popa", "T21/2");
        Student cautat2 = new Student(112, "Maria", "Popa", "TI21/2");
        boolean prezent1 = setStudenti.contains(cautat1);
        boolean prezent2 = setStudenti.contains(cautat2);
        System.out.println("Studentul 1 este prezent: " + prezent1);
        System.out.println("Studentul 2 este prezent: " + prezent2);


        List<Integer> x = new ArrayList();
        List<Integer> y = new ArrayList();
        List<Integer> xPlusY = new ArrayList();
        Set<Integer> zSet = new TreeSet();
        List<Integer> xMinusY = new ArrayList();
        int p = 4;
        List<Integer> xPlusYLimitedByP = new ArrayList();

        Random rand = new Random();

        for (int i = 0; i < 5; i++) {
            x.add(rand.nextInt(10));

        }
        for (int i = 0; i < 7; i++) {
            y.add(rand.nextInt(10));
        }
        Collections.sort(x);
        Collections.sort(y);

        xPlusY.addAll(x);
        xPlusY.addAll(y);
        Collections.sort(xPlusY);
        for(Integer i : x){
            if(y.contains(i)){
                zSet.add(i);
            }
        }
        for(Integer i : x){
            if(!y.contains(i)){
                xMinusY.add(i);
            }
        }
        for(Integer i : xPlusY){
            if(i<=p){
                xPlusYLimitedByP.add(i);
            }
        }




    }
}