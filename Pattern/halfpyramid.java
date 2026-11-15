// Online Java Compiler (Editor)
// Write and run Java online using this editor. 

//half pyramid


//    *
//   **
//  ***
// ****

// outer loop will run from  t4o 1;
// inner loop run from 1 to i ;

    
class halfpyramid {
    public static void main(String[] args) {
        int n = 4;
        for(int i = 1; i<=n; i++){
            for(int j = 1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j = 1; j<=i; j++){
                System.out.print("*");
            }
                System.out.println();
        }
    }
}