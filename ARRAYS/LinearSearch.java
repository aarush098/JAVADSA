package ARRAYS;

public class LinearSearch {
    public static void main(String[] args) {
        int [] arr = {2, 3, 5, 7, 11, 13, 17,23, 29};
        int x = 27;
        boolean flag = false; // nahi mila
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){ 
            flag = true; // mil gya
            break;
            }
        }
        if(flag == false)
        System.out.println("Nahi mila");
        else System.out.println("mil gaya");
    }
}
