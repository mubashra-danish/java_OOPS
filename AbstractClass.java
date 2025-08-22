//abstract class A{
// abstract void m1();
// public static void main(String[] args){
//A a;
//new A();
//}
//} 
//AbstractClass.java:5: error: A is abstract; cannot //be instantiated
//-----------------------------------------


abstract class B{
 abstract void m1();
 void m2(){
System.out.println("m2 in B");
}
}
class C extends B{
 void m1(){
System.out.println("m1 in C");
}
}
class D extends B{
 void m1(){
System.out.println("m1 in D");
}
 void m2(){
System.out.println("m2 in D");
}
}
class Test{
public static void main(String[] args){
 B b = new C();
b.m2();
b.m1();
b= new D();
b.m1();
b.m2();
}
}

//--------------------------------------
abstract class F{
F(int i){
 System.out.println("F is executed");
}
}
class G extends F{
 G(){
super(10);
 System.out.println("Hello World");
}
}
class Test2{
public static void main(String[] args){
new G();
}
}
