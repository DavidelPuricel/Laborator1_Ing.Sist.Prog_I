import java.util.List;
import java.util.Random;
import java.util.Collections;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.Set;

public class Main{
    public static void main (String[] args){
        Student s = new Student(600, "David", "Vulcu", "ISM21/2");
        System.out.println(s);




        List<Integer> x = new ArrayList();
        List<Integer> y = new ArrayList();
        List<Integer> xPlusY = new ArrayList(); //a
        Set<Integer> zSet = new TreeSet(); //b
        List<Integer> xMinusY = new ArrayList();//c
        int p = 4;
        List<Integer> xPlusYLimitedByP = new ArrayList(); //d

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