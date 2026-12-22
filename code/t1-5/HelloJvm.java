// [NOTE] Save as HelloJvm.java, then:
// [NOTE] javac HelloJvm.java    -> JDK's compiler produces HelloJvm.class (bytecode)
// [NOTE] java HelloJvm          -> JRE/JVM loads the class, verifies it, interprets/JIT-compiles it
public class HelloJvm {
    public static void main(String[] args) {
        System.out.println("Hello from the JVM!");
        // [NOTE] These properties are the same on every OS because the bytecode is platform independent.
        // [NOTE] (Only the JVM that runs it is platform specific.)
        Object o = new Object();               // [NOTE] allocated on the HEAP
        int local = 42;                        // [NOTE] lives in this method's STACK frame
        System.out.println("class loader of this class is not null: " + (HelloJvm.class.getClassLoader() != null));
        System.out.println("local = " + local + ", object created = " + (o != null));
    }
}
