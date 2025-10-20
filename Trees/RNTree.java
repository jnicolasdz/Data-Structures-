package Trees;

public class RNTree extends Tree {

    private RNNodo root;


    public RNTree(RNNodo root) {
        this.root = root;
    }

    public RNNodo getRoot() {
        return root;
    }

    public StringBuilder preOrden(RNNodo nodo, StringBuilder recorrido) {

    	if (nodo != null) {
            recorrido.append(nodo.getKey()).append(" ").append(nodo.isRed()).append(" ");
            for (int i = 0; i < nodo.size(); i++) {
                preOrden(nodo.children()[i], recorrido);
            }
        }
        return recorrido;
    }

    public StringBuilder postOrden(RNNodo nodo, StringBuilder recorrido) {
    	if (nodo != null) {
            for (int i = 0; i < nodo.size(); i++) {
                postOrden(nodo.children()[i], recorrido);
            }
            recorrido.append(nodo.getKey()).append(" ").append(nodo.isRed()).append(" ");
        }
        return recorrido;
    }
}
