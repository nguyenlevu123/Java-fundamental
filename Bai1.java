import java.util.*;

public class Bai1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List<Double> arr = new ArrayList<>();
        Set<Double> set = new HashSet<>();

        System.out.println("nhap so luong don: ");
        int n = sc.nextInt();


        for(int i =0 ; i<n;i++){
            System.out.println("nhap gia tri don thu " + i +": ");
            double input = sc.nextDouble();
            arr.add(input);
        }

        System.out.println(arr);

        double max = arr.get(0);
        double min = arr.get(0);


        // tim don cao nhat
        for (double s: arr){
            if (max < s){
                max =s;
            }
        }
        System.out.println("Don co gia cao nhat la:" +max);

        // tim don nho nhat
        for (double s: arr){
            if (min > s){
                min =s;
            }
        }
        System.out.println("Don co gia thap nhat la:" +min);


        double sum =0;
        // tinh trung binh
        for (double s: arr){
            sum +=s;
        }

        double avg = sum/arr.size();
        System.out.println("tong gia don hom nay: "+sum);
        System.out.println("gia trung cua don"+avg);

        //xap sep giam dan (khong trung)
        for (Double i: arr){
            set.add(i);
        }
        System.out.println(set);

        List<Double> ars =new ArrayList<>(set);
        Collections.sort(ars,Collections.reverseOrder());

        System.out.println(ars);


        //xap sep giam dan (co trung)
        for (int i = 0; i < arr.size() -1; i++){
            for (int j = 0; j <arr.size() -i -1 ; j++) {
                if (arr.get(j) < arr.get(j+1)){
                    double temp = arr.get(j);
                    arr.set(j, arr.get(j+1));
                    arr.set(j+1, temp);
                }
            }
        }
        System.out.println(arr);




        // kiem tra co hoa don nao tren 50
        int a=0;
        for (double s: arr){
            if (s>=50){
                a++;
            }
        }

        System.out.println("Hoa toc : "+a);

    }
}
