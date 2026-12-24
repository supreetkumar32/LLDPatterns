package CompositePattern;

public class Main {
    public static void main(String[] args) {
        File file1 = new File(100);
        File file2 = new File(200);

        Folder folder = new Folder();
        folder.add(file1);
        folder.add(file2);

        System.out.println(folder.getSize());
    }
}
