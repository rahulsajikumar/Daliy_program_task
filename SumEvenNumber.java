// 2)WAJP To Find Sum Of First 10 Even Number?

class SumEvenNumber{
public static void main(String[] args){
int sum=0;
for(int i=0;i<=10;i++){
if(i%2==0){
sum=sum+i;
}
}
System.out.println(sum);
}
}
