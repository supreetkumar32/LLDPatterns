package CompositePattern;

import java.util.ArrayList;
import java.util.List;

class Folder implements FileSystem {
    private List<FileSystem> children = new ArrayList<>();

    public void add(FileSystem item) {
        children.add(item);
    }

    @Override
    public int getSize() {
        int total = 0;

        for (FileSystem item : children) {
            total += item.getSize();
        }

        return total;
    }
}
