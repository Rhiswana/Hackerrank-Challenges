// 1) Diagonal Difference  


class Result {

    /*
     * Complete the 'diagonalDifference' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts 2D_INTEGER_ARRAY arr as parameter.
     */

    public static int diagonalDifference(List<List<Integer>> arr) {
    // Write your code here
        int n = arr.size();
        int m= arr.get(0).size();
        int left_diagonal = 0;
        int right_diagonal =0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i==j){
                    left_diagonal += arr.get(i).get(j);
                    
                }
                if(i+j==arr.size()-1){
                    right_diagonal += arr.get(i).get(j);
                }
            }
        }
        int diff = Math.abs(left_diagonal-right_diagonal);
        return diff;

    }

}



 //2)Staircase

 
class Result {

    /*
     * Complete the 'staircase' function below.
     *
     * The function accepts INTEGER n as parameter.
     */

    public static void staircase(int n) {
    //
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
                
            }
            for(int k=1;k<=i;k++){
                System.out.print("#");
            }
            System.out.println();
        }
    }

}

//3)Time Conversion

class Result {
    public static String timeConversion(String s) {
    // Write your code here
        String meridiem = s.substring(8);
         String hr = s.substring(0,2);
         String min = s.substring(3,5);
         String  sec = s.substring(6,8);
         int hour = Integer.parseInt(hr);
        
            if(meridiem.equals("AM")){
                if(hour==12){
                    hour =0;
                }
            }
        else{
            if(hour!=12){
                hour +=12;
            }
        }
        String convertHr = String.format("%02d",hour);
        String ans = convertHr+":"+min+":"+sec;
        return ans;
    }

}
