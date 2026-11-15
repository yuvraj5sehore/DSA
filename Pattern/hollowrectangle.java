// Online Java Compiler (Editor)
// Write and run Java online using this editor.

// *****
// *   *
// *   *    
// *****    

// i = 2 and j = 2 , 3 , 4
// i = 3 and j = 2 , 3 , 4
    
class hollowrectangle {
    public static void main(String[] args) {
        
        int n = 4;
        for(int i = 1;i<=n;i++){
            for(int j = 0 ; j<=n+1; j++){
                if(i == 2 && j == 1||i == 2 && j == 2||i == 2 && j == 3 || i== 2 && j == 4||
                   i == 3 && j == 1 || i == 3 && j == 2 || i == 3 && j == 3 || i == 3 && j == 4){
                    System.out.print(" ");
                  }else{
                    System.out.print("*");
                  }
            }
              System.out.println();
        }
    }
}