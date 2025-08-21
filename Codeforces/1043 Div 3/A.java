import java.util.*;

public class A {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int n = scanner.nextInt();
            String a = scanner.next();
            int m = scanner.nextInt();
            String b = scanner.next();
            String c = scanner.next();
            
            StringBuilder sbr = new StringBuilder(a);
            
            
            for (int i = 0; i < m; i++) {
                char chradd = b.charAt(i);
                char ops = c.charAt(i);
                
                if (ops == 'V') {
              
                    sbr.insert(0, chradd);
                } else {
              
                    sbr.append(chradd);
                }
            }
            
            System.out.println(sbr.toString());
        }
        
        scanner.close();
    }
}