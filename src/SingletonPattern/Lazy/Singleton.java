package SingletonPattern.Lazy;

class Singleton {
    private static Singleton obj;

    private Singleton() {
        System.out.println("Object Created");
    }

    public static Singleton getInstance() {
        if (obj == null) {
            obj = new Singleton();
        }

        return obj;
    }
}
