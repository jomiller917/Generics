public class Box<T> {
    private T type;
    public Box(){
        this.type = null;
    }

    public Box(T type){
        this.type = type;
    }

    public T getType(){
        return this.type;
    }

    public void setType(T type){
        this.type = type;
    }

    public String toString(){
        return "Box: " + this.type;
    }

}
