package utils.list;


import java.util.ArrayList;

public interface ListInterface<T> {
    void addItem(T item);
    T getItemFromPos(int index);
    String toString();
    void removeItem(T item);
    public ArrayList<T> getAll();

}
