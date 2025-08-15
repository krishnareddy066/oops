public class Sample {
void test()
{
System.out.println("no parameter");
}
void test(int a){
System.out.println("a="+a);
}
class Load{
public static void main(String args[]){
Overload obj=new Overload();
obj.test();
obj.test(10);
}
}
