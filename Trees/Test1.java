package Trees;

public class Test1 {

    public static void main(String[] args) {

        StringBuilder recorrido = new StringBuilder();

        RNNodo nodo1 = new RNNodo("100");
        RNNodo nodo2 = new RNNodo("60");
        RNNodo nodo3 = new RNNodo("145");

        RNNodo nodo4 = new RNNodo("21");
        RNNodo nodo5 = new RNNodo("76");
        RNNodo nodo6 = new RNNodo("32");

        RNNodo nodo7 = new RNNodo("110");
        RNNodo nodo8 = new RNNodo("150");

        RNTree rnTree = new RNTree(nodo1);
        nodo1.add(nodo2);
        nodo1.add(nodo3);
        nodo2.add(nodo4);
        nodo2.add(nodo5);
        nodo4.add(nodo6);
        nodo5.add(nodo7);
        nodo5.add(nodo8);

        System.out.println(rnTree.preOrden(nodo1, recorrido));




    }
    
}
