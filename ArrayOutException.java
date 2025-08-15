class ArrayOutException{
public static void main(String [] args)
{
try{
int c[]={1};
c[42]=100;
}
catch(ArrayIndexOutOfBoundsException e)
{
System.out.println("Array index obb:"+e);
}
System.out.println("try catch block");
}
}