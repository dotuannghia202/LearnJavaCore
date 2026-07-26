package datastructures;

import java.util.ArrayList;
import java.util.List;

public class ListJos {
    public ListJos(){};

    public void printList(){
        List jos = new ArrayList<>();

        jos.add(1);
        jos.add(2);
        jos.add(3);

        System.out.print("List: ");
        for(int i = 0; i < jos.size(); i++){
            System.out.print(jos.get(i) + " ");
        }

    }
}
