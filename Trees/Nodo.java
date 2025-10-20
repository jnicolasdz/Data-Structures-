package Trees;

public interface Nodo {
	
    public String getKey();

    public int size();

    public Nodo[] children();

    public boolean add(Nodo child);
}
