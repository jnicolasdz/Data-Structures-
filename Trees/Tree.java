package Trees;

public abstract class Tree {

    protected Nodo root;
 
    public Nodo getRoot() {
        return root;
    }
    
    public StringBuilder preOrden(Nodo nodo, StringBuilder recorrido) {
    	if (nodo != null) {
            recorrido.append(nodo.getKey()).append(" ");
            for (int i = 0; i < nodo.size(); i++) {
                preOrden(nodo.children()[i], recorrido);
            }
        }
        return recorrido;
    }

    public StringBuilder postOrden(Nodo nodo, StringBuilder recorrido) {
    	if (nodo != null) {
            for (int i = 0; i < nodo.size(); i++) {
                postOrden(nodo.children()[i], recorrido);
            }
            recorrido.append(nodo.getKey()).append(" ");
        }
        return recorrido;
    }

}
