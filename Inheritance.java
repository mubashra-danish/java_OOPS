//class A{
//int regnum=10;
//A(){
//super();
//System.out.println("A class executed");
//}
//}
//class B extends A{
//int j=0;
//B(){
//super();
//System.out.println("B class executed");
//}
//}
//class Inheritance{
//public static void main(String[] args){
//B b1=new B();
//}
//}
//-------------------------------------------
//How super works 
//super(); calls the parent’s constructor.
//It must be the first statement inside a constructor.

//If you don’t write it, Java adds it for you only if //the parent has a no-arg constructor.

//If the parent has no no-arg constructor, you must //call one of the parent’s constructors yourself, e.g. //super(10, "x").
//Otherwise you get a compile error.

//In a constructor, you can start with either //this(...) (call another constructor in the same //class) or super(...), not both.

//super.someMethod() / super.someField lets you access //the parent’s version when it’s hidden/overridden.
//-----------------------------------------------
class A {
    static int i;
    A() {
        i += 11;
        System.out.println("A class executed");
    }
}

class B extends A {
    int j;
    B() {
        j = 20;
        System.out.println("B class executed");
    }

    public static void main(String[] args) {
        new B();  // object created directly here
        System.out.println(new B().i);
        System.out.println(new B().j);
    }
}