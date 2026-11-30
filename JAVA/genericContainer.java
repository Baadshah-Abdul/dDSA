import java.util.ArrayList;

class Container<T> {
    private ArrayList<T> items;

    public Container() {
        this.items = new ArrayList<>();
    }

    public void add(T item) {
        items.add(item);
    }

    public T get(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        return items.get(index);
    }

    public int size() {
        return items.size();
    }

    public void display() {
        for (int i = 0; i < items.size(); i++) {
            System.out.println("  [" + i + "] " + items.get(i));
        }
    }
}

public class genericContainer {
    public static void main(String[] args) {
        
        Container<String> course = new Container<>();
        course.add("Java Programming");
        course.add("Operating Systems");
        course.add("Database Systems");

        System.out.println("Courses: ");
        course.display();
        System.out.println(); 

        Container<Integer> mark = new Container<>();
        mark.add(85);
        mark.add(70);
        mark.add(92);

        System.out.println("Marks:");
        mark.display();
        
    }
}