package CompositePattern;

class File implements FileSystem {
    private int size;

    File(int size) {
        this.size = size;
    }

    @Override
    public int getSize() {
        return size;
    }
}
