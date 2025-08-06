import java . util.*;
public class ReverseNumber {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
if(n<0){
    n=n*-1; //convert to +ve
    
}

while(n>0){
int lastdig=n%10; //remove the digit from end 
System.out.println(lastdig);
n=n/10;//updation of digit

}




}












}    













