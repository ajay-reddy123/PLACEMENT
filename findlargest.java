public class findlargest {
    public static void main(String[] args) {
     int [] arr={15,223,93,34,90,60};
     int max=arr[0];
     for(int i=1;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
        }
        System.out.println("largest:"+max);

     }
    }
    
}
