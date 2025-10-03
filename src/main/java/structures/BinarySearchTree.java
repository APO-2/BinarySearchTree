package structures;

public class BinarySearchTree<T extends Comparable<T>> {

    private Node root;

    public BinarySearchTree() {

    }

    public Node getRoot() {
        return root;
    }

    public void setRoot(Node root) {
        this.root = root;
    }

    /**Problemas a solucionar: 2. como hacerlo recursivo
     */
    public boolean addNode(Node<T> current, Node<T> node){
        //Caso Base: El árbol está vacío
        if(root==null){
            root=node;
            return true;
        }
        //Caso recursivo
        else{
            //Caso 1: El nodo a insertar es mayor que la raíz
            if(node.getValue().compareTo(current.getValue()) > 0){
                if(current.getRightChild() == null){
                    current.setRightChild(node);
                    node.setParent(current);
                    return true;
                }
                else{
                   addNode(current.getRightChild(),node);
                }
            }
            //Caso 2: El nodo a insertar es menor que la raíz
            else if(node.getValue().compareTo(current.getValue()) <0 ){
                if(current.getLeftChild() == null) {
                    current.setLeftChild(node);
                    node.setParent(current);
                    return true;
                }
                else{
                   addNode(current.getLeftChild(),node);
                }
            }
        }
        return false;
    }

    public Node searchNode(Node<T> current, Node<T> node){
        //Caso base: el nodo buscado es la raíz
        if(root.equals(node)){
            return root;
        }
        else{
            //Caso 1: El nodo a buscar está en la derecha
            if(node.getValue().compareTo(current.getValue()) > 0){
                if(current.getRightChild() != null && current.getRightChild().equals(node)){
                    return current.getRightChild();
                }
                else{
                    searchNode(current.getRightChild(), node);
                }
            }
            //Caso 2: El nodo a buscar está en la izquierda
            else if(node.getValue().compareTo(current.getValue()) <0 ){
                if(current.getLeftChild() != null && current.getLeftChild().equals(node)){
                    return current.getLeftChild();
                }
                else{
                    searchNode(current.getLeftChild(), node);
                }
            }
        }
        return null;
    }

    /**
     * 1. El nodo a eliminar es una hoja
     * 2. El nodo a eliminar tiene un hijo izq
     * 3. El nodo a eliminar tiene un hijo der
     * 4. El nodo a eliminar tiene dos hijos
     * 5. El nodo a eliminar es la raíz
     * */
    public boolean removeNode(Node<T> node){
        //Caso base: El nodo a eliminar es una hoja
        if(node.getLeftChild() == null && node.getRightChild() == null){
            Node parent = node.getParent();
            node.setParent(null);
            if(parent.getLeftChild().equals(node)){
                parent.setLeftChild(null);
            }
            else{
                parent.setRightChild(null);
            }
            return true;
        }
        //Caso base: El nodo a eliminar tiene un hijo izquierdo
        else if(node.getLeftChild() != null && node.getRightChild() == null){
            Node parent = node.getParent();
            node.setParent(null);
            Node temp = parent.getLeftChild();
            temp.setParent(parent);
            parent.setLeftChild(temp);
            return true;
        }
        //Caso base: El nodo a eliminar tiene un hijo derecho
        else if(node.getLeftChild() == null && node.getRightChild() != null){
            Node parent = node.getParent();
            node.setParent(null);
            Node temp = parent.getLeftChild();
            temp.setParent(parent);
            parent.setRightChild(temp);
            return true;
        }
        return true;
    }

    public void findMinimum(){

    }

    public void findMaximum(){

    }

    public void weight(){

    }

    public void height(){

    }

    public void balanced(){

    }

    public void ascendents(){

    }

    public void descendants(){

    }

    public void succesor(){

    }

    public void presuccesor(){

    }

    public void preOrder(){

    }

    public void inOrder(){

    }

    public void posOrder(){

    }

    public void traverseLevels(){

    }

}
