public final class Container<T> {

    private T value;

    public Container(T value) {
        this.value = value;
    }

    public T getValue(){
        return this.value;
    }

    public void replaceValue(T value) {
        this.value = value;
    }

}
