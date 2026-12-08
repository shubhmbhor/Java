import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Stream_Basic_Examples{

    public static void main(String[] args) {

        List<Integer> l1= Arrays.asList(3,2,6,89,98);

        //even no and squares

        List<Integer> evenProduct = l1.stream().filter(n->n%2==0).map(n->n*n).toList();
        System.out.println("Even numbers and squares :" + evenProduct);
    }
}