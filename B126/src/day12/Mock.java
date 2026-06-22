package day12;

public class Mock {

    public static void main(String[] args) {
        
       int sum = 0;
       for(int xVal=1; xVal<=5; xVal++) {
           sum=sum + xVal;
       }
//       System.out.print("The sum of" +xVal + "number is" + sum);

    }
}




//Q16
//        String [] strs = {"A", "B"};
//        int idx = 0;
//        for (String s: strs) {
//            strs[idx].concat("and" + idx);
//            idx++;
//        }
//        for (idx = 0; idx < strs.length; idx++){
//            System.out.println(strs[idx]);
//        }

//Q14
//        String[][] arr = {{"A", "B", "C"}, {"D", "E"}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr.length; j++) {
//                System.out.println(arr[i][j] + " ");
//                if (arr[i][j].equals("B")) {
//                    continue;
//                }
//
//            }
//            continue;
//        }

//Q13
//        char colorCode = 'y';
//        switch (colorCode) {
//            case 'r' :
//                int color = 100;
//                break;
//            case'b':
//                color =10;
//                break;
//            case 'y' :
//                color = 1;
//                break;
//        }
//        System.out.println(color);
//Q11
//        int x = 10;
//        int y = ++x;
//        int z = 0;
//        if (y>=10 | y<=++x) {
//            z = x;
//        } else {
//            z = x++;
//        }
//        System.out.println(z);
//Q7
//            float var1 = (12_345.01 <=123_45.00)? 12_456 : 12_456.02f;
//        float var2 = var1 + 1024;
//        System.out.println(var2);
//    
//Q4
//   public static void main(String[] args) {
//        int x = 100;
//        int a = x++;
//        int b = ++x;
//        int c = x++;
//        int d = (a<b) ? (a<c) ? a: (b<c) ? b: c: x;
//        System.out.println(d);
//    }
//Q1
//    private char var;
//    public static void main(String[] args) {
//        char var1 = 'a';
//        char var2 = var1;
//        var2 = 'e';
//        
//        Mock obj1 = new Mock();
//        Mock obj2=obj1;
//        obj1.var = 'o';
//        obj2.var =  'i';
//        
//        System.out.println(var1 +"," + var2);
//        System.out.println(obj1.var + "," + obj2.var);
//        
//    }
//    
