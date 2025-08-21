class A{
void m1(){
System.out.println("m1 in A");
}
}
class B extends A{
void m1(){
System.out.println("m1 in B");
}
}

class C extends A{
void m1(){
System.out.println("m1 in C");
}
}

class Test{
public static void main(String[] args){
A a = new B();
a.m1();
a=new C();
a.m1();
}
}
//Reference type = the declared type of variable //(e.g., A1 a).
//Object type = the actual object created at runtime //(e.g., new B1()).
//Rule:
//Which methods you can call = decided by reference //type (compile-time check).
//Which implementation runs = decided by object type //(runtime check, only for overridden methods).
//--------------------------------------------
//class A1{
//void m1(){
//System.out.println("m1 in A1");
//}
//}
//class B1 extends A1{
//void m2(){
//System.out.println("m1 in B1");
//}
//}
//
//class C1 extends A1{
//void m3(){
//System.out.println("m1 in C1");
//}
//}
//
//class Test2{
//public static void main(String[] args){
//A1 a = new B1();
//a.m2();
//a.m1();
//a=new C1();
//a.m3();
//}
//}

//errorss
//Reference is A1.
//Compiler looks at A1 class to check if m2() exists.
//A1 does NOT have m2().compile-time error, even //though object is B1 which has m2().
//---------------------------------------------
class A3{
int i=10;
}
class B3 extends A3{
int i=20;
}
class C3 extends A3{
int i=30;
}
class Test3{
public static void main(String[] args){
A3 a = new B3();
System.out.println(a.i);
a=new C3();
System.out.println(a.i);
}}
//Overriding works only for methods.
//Variables are shadowed/hidden, not overridden.
//Reference type decides which variable is used.
//------------------------------------------------
class A4{
static void m1(){
System.out.println("static of A");
}
}
class B4 extends A4{
static void m1(){
System.out.println("static of B");
}
}
class C4 extends A4{
static void m1(){
System.out.println("static of C");
}
}
class Test4{
public static void main(String[] args){
A4 a = new B4();
a.m1();
a = new C4();
a.m1();
}}

//a is of reference type A4. For static calls,
//Java decides the target at compile time using the reference type, not the object.
//So a.m1() is treated as A4.m1(), not B4.m1() or C4.m1().
//-------------------------------------------------------------
class Car{
void start(){
}
void stop(){
}
void run(){
}
}
class BMW extends Car{
void start(){
  System.out.println("BMW started");
}
void stop(){
  System.out.println("BMW stopped");
}
void run(){
  System.out.println("BMW running");
}
}
class Lamb extends Car{
void start(){
  System.out.println("Lamb started");
}
void stop(){
  System.out.println("Lamb stopped");
}
void run(){
  System.out.println("Lamb running");
}
}
class Driver{
void drive(Car c){
    c.start();
    c.run();
    c.stop();
}
}
class Test5{
public static void main(String[] args){
   Driver d = new Driver();
   d.drive(new BMW());
   d.drive(new Lamb());
}
}