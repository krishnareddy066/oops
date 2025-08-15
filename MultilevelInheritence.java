class Animal {
    void eat(){
        System.out.println("eating..");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("barking..");
    }
}
class Babydog extends Dog{
    void weep(){
        System.out.println("weeping..");
    }
}
class MultilevelInheritence{
    public static void main(String args[]){
        Babydog bd=new Babydog();
        bd.eat();
        bd.bark();
        bd.weep();
    }
}