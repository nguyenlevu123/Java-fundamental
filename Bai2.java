import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> map = new HashMap<>();

        System.out.println("nhap chuoi: ");
        String n = sc.nextLine();

        String[] word = n.split(",");

        for (String w : word){
            String words =w.trim();
            if (map.containsKey(words)) {

                map.put(words, map.get(words)+1);
            }else {
                map.put(words,1);
            }
}
        for (Map.Entry<String, Integer>  entry: map.entrySet()){
            System.out.println(entry.getKey() +" - "+ entry.getValue());
        }

        // chuc nang tim kiem
        System.out.println("nhap ten tim kiem: ");
        String search = sc.nextLine();

        for (String w: word){
            if (search == w){
                search = w;
                break;
            }
        }
// hien thi ket qua
        for (Map.Entry<String, Integer>  entry: map.entrySet()){
            System.out.println(search +" - "+ entry.getValue());
            break;
        }
    }
}
