public class StringReverse
{
public static void main(String args[])
{
String string="hello world";
String Revstr="";
for(int i=string.length()-1;i>=0;i--){
Revstr+=string.charAt(i);

}
System.out.println("original string :"+string);
System.out.println("reversed string: "+Revstr);
}
}