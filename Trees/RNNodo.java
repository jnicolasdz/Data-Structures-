package Trees;


public class RNNodo extends BinaryNodo {

    private boolean color;
    // red = true, black = false

    public RNNodo(String key) {
        super(key);
        this.color = true;
    }

    public boolean isRed() {
        return this.color;
    }
    public void setColor(boolean color) {
        this.color = color;
    }
 
    public boolean add(RNNodo child) {

        if(isRed() == true && child.isRed() == true) {
            this.color = false;
        }
        if (this.size < MAX_CHILDREN) {
            this.children[this.size++] = child;
            return true;
        }
        return false;
    }
    
}
