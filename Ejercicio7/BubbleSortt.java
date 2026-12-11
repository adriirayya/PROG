


public class BubbleSortt {
    public static void main(String[] args) {
        int[] in ={5,2,4,1,3};

       for (int i = 0; i < in.length-1 ; i++) {
        System.out.print("PASADA " + (i + 1) + "\t");
        System.out.print("[");
            for (int j = 0; j < in.length; j++) {
                System.out.print(in[j]);

                if (j == in.length -2 - i) {
                System.out.print("|");
                } else  if (j < in.length-1) {
                    System.out.print(",");
                }
                
           }
             System.out.println("]");
            }
        }
     
    }


    
    


