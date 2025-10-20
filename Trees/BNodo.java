package Trees;
public class BNodo implements Nodo {

    protected String[] key;
    protected Nodo[] children;
    protected int childrenQuantity;
    protected int size;
    protected static final int MAX_CHILDREN = 2;
    protected static final int ORDEN = 4;
    protected static final int DEEPEST = 2;   

    public BNodo(String key) {
        this.key = new String[ORDEN];
        this.key[0] = key;
        this.size = 0;
        this.children = new Nodo[MAX_CHILDREN];
        this.childrenQuantity = 0;
    }

    public BNodo() {
        this.key = new String[ORDEN];
        this.children = new Nodo[MAX_CHILDREN];
        this.childrenQuantity = 0;
    }


    public String[] getKeys() {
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

 
    public boolean add(String key) {
        if (this.size < ORDEN) {
            this.key[this.size++] = key;
            return true;
        }
        else {
            BNodo newNodo = new BNodo(key);
            if (childrenQuantity < MAX_CHILDREN) {
                children[childrenQuantity] = newNodo;
                return true;
        }
        return false;
        }
    
    }

    @Override
    public String getKey() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getKey'");
    }

    @Override
    public boolean add(Nodo child) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'add'");
    }
}
