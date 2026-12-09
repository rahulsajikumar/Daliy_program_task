// 3. Create a method that accepts a number and returns whether it is prime or not

class PrimeNumberss{
static boolean isPrime(int num){
if(num<=1){
return false;
}
for(int i=2;i<num;i++){
if(num%i==0){
return false;
}
}
return true;
}
public static void main(String[] args){
int num=10;
if(isPrime(num)){
System.out.println(num + " is a prime number");
}else{
System.out.println(num + " is not a prime number");
}
}         
}
