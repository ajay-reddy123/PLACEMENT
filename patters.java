public class patters {
    public static void main(String[] args) {
        int n = 5;
        int m =n/2+1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i==1 || i==m || i==n || (j==n && i<=m) || (j==1 && i>=m) ){
                    System.out.print("* ");

                }else{
                    System.out.print("  ");
                }

                
            }
            System.out.println();
          
        }
          
for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i==1 || j==n || i==m || i==n){
                    System.out.print("* ");

                }else{
                    System.out.print("  ");
                }

                
            }
            System.out.println();
          
    }
    for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (j==m || i==m || (j==1 && i<=m)){
                    System.out.print("* ");

                }else{
                    System.out.print("  ");
                }

                
            }
            System.out.println();
          
}
for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i==1 ||i==n||i==m || (j==1 && i<=m )||(j==n && i>=m)){
                    System.out.print("* ");

                }else{
                    System.out.print("  ");
                }

                
            }
            System.out.println();
}
for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i==1 || i==m || i==n || j==1 || (j==n && i>m)){
                    System.out.print("* ");

                }else{
                    System.out.print("  ");
                }

                
            }
            System.out.println();
}
}
}