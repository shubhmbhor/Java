import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.*;

import static java.util.stream.Collectors.partitioningBy;
import static java.util.stream.Collectors.summingInt;

class Stream_Basic_Examples{

    public static void main(String[] args) {

        List<Integer> l1= Arrays.asList(3,2,6,89,98);

        //even no and squares

        List<Integer> evenProduct = l1.stream().filter(n->n%2==0).map(n->n*n).toList();
        System.out.println("Even numbers and squares :" + evenProduct);


        Map<Boolean, Integer> sums = l1.stream()
                .collect(partitioningBy(n -> n % 2 == 0, summingInt(Integer::intValue)));
// sums.get(true) = even sum, sums.get(false) = odd sum
    }
}