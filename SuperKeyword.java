class Parentclass{
int num=10;
}
class Childclass extends Parentclass{
int num=20;
void ShowData(){
System.out.println("in schild class");
System.out.println("in schild classnum="+num);
System.out.println("in schild class="+Super.num);
}
}
public class SuperKeyword{
public static void main(String args[])
{
Childclass c=new Childclass();
c.ShowData();
System.out.println("inside non  schild class");
System.out.println("in schild class num="+c.num);
}
}