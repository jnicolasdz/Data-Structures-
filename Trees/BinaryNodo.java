package Trees;

public class BinaryNodo implements Nodo {


    protected String key;
    protected Nodo[] children;
    protected int size;
    protected static final int MAX_CHILDREN = 2; 

    public BinaryNodo(String key) {
        this.key = key;
        this.children = new Nodo[MAX_CHILDREN];
        this.size = 0;
    }

    @Override
    public String getKey() {
        return this.key;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public Nodo[] children() {
        return this.children;
    }

    @Override
    public boolean add(Nodo child) {
        if (this.size < MAX_CHILDREN) {
            this.children[this.size++] = child;
            return true;
        }
        return false;
    }
    
}
