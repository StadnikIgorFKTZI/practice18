public class MyArrayList {
    private int[] data;
    private int size;

    public MyArrayList() {
        data = new int[10];
        size = 0;
    }

    // добавление в конец
    public void add(int value) {
        ensureCapacity();
        data[size++] = value;
    }

    // вставка по индексу
    public void add(int index, int value) {
        checkIndexForAdd(index);
        ensureCapacity();

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }

        data[index] = value;
        size++;
    }

    // удаление
    public void remove(int index) {
        checkIndex(index);

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        size--;
    }

    // получение
    public int get(int index) {
        checkIndex(index);
        return data[index];
    }

    // количество элементов
    public int size() {
        return size;
    }

    // буфер (capacity)
    public int capacity() {
        return data.length;
    }

    // расширение массива
    private void ensureCapacity() {
        if (size >= data.length) {
            int newCapacity = data.length * 2;
            int[] newData = new int[newCapacity];

            for (int i = 0; i < data.length; i++) {
                newData[i] = data[i];
            }

            data = newData;
        }
    }

    // проверка индекса (get/remove)
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Wrong index: " + index);
        }
    }

    // проверка индекса (insert)
    private void checkIndexForAdd(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Wrong insert index: " + index);
        }
    }
}