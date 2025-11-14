import java.util.Arrays;
import java.util.Random;

public class InterpolationSearchImplementation {

    public static int search (int[] arr, int key ){
        int response = -1;
        int low = 0;
        int high = arr.length - 1;

        while(low < high && (key >= arr[low] && key <= arr[high])){
            int pos = low + ((( high - low ) * ( key  - arr[low])) / (arr[high] - arr[low]));

            if(arr[pos] == key){
                response = pos;
                break;
            }else if(key < arr[pos]){
                high = pos - 1;
            }else{
                low = pos + 1;
            }
        }
        return response;
    }

    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,70};
        for (int i = 0; i < 80; i++) {

            int index = search(arr, i);
            System.out.println("index = " + index +" -> for key = " + i);
        }
        int[][] arrays = arrays();

        for (int[] array : arrays) {
            int key =  (int) (Math.random() * 100);
            int index = search(array,key);
            System.out.println(Arrays.toString(array));
            System.out.println("key = " + key);
            System.out.println("index = " + index);
            System.out.println("-".repeat(80));
        }
    }
    public static int[][] arrays(){
        int[][] response = new int[10][] ;
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            int[] temp = new int[random.nextInt(15)];
            for (int j = 0; j < temp.length; j++) {
                temp[j] = random.nextInt(1000);
            }
            Arrays.sort(temp);
            response[i] = temp;
        }
        return response;
    }
}
