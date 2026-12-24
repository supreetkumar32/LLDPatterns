package SingletonPattern.Eager;

class Singleton {
    private static final Singleton obj = new Singleton();

    private Singleton() {
        System.out.println("Object Created");
    }

    public static Singleton getInstance() {
        return obj;
    }
}
