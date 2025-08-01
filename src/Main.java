import java.util.*;
public class Main {
    public static void main(String[] args){

        ArrayList<Integer> list = new ArrayList<>();
        // add element
        list.add(0);
        list.add(2);
        list.add(3);
        System.out.println(list);

        // get element
        System.out.println(list.get(2));

        list.add(1,1);
        System.out.println(list);

        // set element
        list.set(0,5);
        System.out.println(list);

        //remove element
        list.remove(1);
        System.out.println(list);

        //size
        //System.out.println(list.size());

        //loops
        for(int i = 0;i<list.size();i++){
            System.out.println(list.get(i));
        }

        //sorting
        Collections.sort(list);
        System.out.println(list );


    }
}

