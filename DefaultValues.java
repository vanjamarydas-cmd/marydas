public class DefaultValues{
//Primitive datatypes as instance variables
  byte bt;
  short st;
  int it;
  long lg;
  float ft;
  double db;
  char ch;
  boolean bl;
public void displayDefault(){
System.out.println("Default byte:"+bt);
System.out.println("Default short:"+st);
System.out.println("Default int:"+it);
System.out.println("Default long:"+lg);
System.out.println("Default double:"+db);
System.out.println("Default char:"+(int)ch);
System.out.println("Default boolean:"+bl);
}
public static void main(String[] args){
DefaultValues obj=new DefaultValues();
obj.displayDefault();
}
}