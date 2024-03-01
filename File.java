import java.util.ArrayList;
import java.util.List;

public class File extends Entity implements Cloneable {
    private int id;
    private List<Object> values;
    private int currentIndex;

    public File(int id) {
        this.id = id;
        this.values = new ArrayList<>();
    }

    
    public void addValue(int index, Object value) {
        if (index < 0 || index > currentIndex) {
            throw new IllegalArgumentException("Invalid index");
        }
        if (index == currentIndex) {
            currentIndex++;
        }
        values.add(index, value);
    }

    public Object getValue(int index) {
        if (index < 0 || index >= currentIndex) {
            throw new IllegalArgumentException("Invalid index");
        }
        return values.get(index);
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public void setCurrentIndex(int currentIndex) {
        this.currentIndex = currentIndex;
    }

    public int getId() {
        return id;
    }

    public int size() {
        return values.size();
    }

    public List<Object> getValues() {
        return values;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof File)) return false;
        File file = (File) o;
        return id == file.id && values.equals(file.values);
    }

    @Override
    public int hashCode() {
        int result = id;
        for (Object value : values) {
            result = 23 * result + value.hashCode();
        }
        return result;
    }

    char getRepresentation() { //affichage terminal
        return 'F';
    }
}

