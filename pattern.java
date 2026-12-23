public class pattern {
    public static void main(String[] args) {
        int m = 5; // Number of column

        
        int n = 4; // Number of rows
        for (int i = 1; i <= n; i++) {
            
            for (int j = 1; j <= m; j++) {
                System.out.print("* "); 
            }
            System.out.println(); 
        }
    }
}