import java.util.ArrayList;

public class PruebaMinHeap {
    // Atributos
    private ArrayList<NodoMinHeap> minHeap;
    int index = 0;

    //Métodos
    //Constructor
    public PruebaMinHeap() {
        minHeap = new ArrayList<>();
    }

    //Operaciones
    private boolean estaVacio() {
        return minHeap.isEmpty();

    }

        public void insertar (String nombre, String especie, String raza, int llave){
            // Recorrer la estructura y hacer la inserción en el lugar adecuado.
            NodoMinHeap Animal = new NodoMinHeap(nombre, especie, raza, llave);
            int i;
            minHeap.add(Animal);
            upHeapify(minHeap.size() - 1);
        }

    private void upHeapify(int i) {
        while(i > 0) {
            int pad = padre(i);
            if (minHeap.get(i).getLlave() < minHeap.get(pad).getLlave()) {
                    NodoMinHeap hoja = minHeap.get(i);
                    minHeap.set(i, minHeap.get(pad));
                    minHeap.set(pad, hoja);

                    i = pad;
            } else {
                break;
            }
        }
    }

    public int hijoIzq (int i){
            return ((2*i) + 1);
    }

    public int hijoDer (int i){
        return ((2*i) + 2);
    }

    public int padre(int i){
        return ((i-1) / 2);
    }

        public void heapify (int i) {
            int sonIzq = hijoIzq(i);
            int sonDer = hijoDer(i);
            int dad = i;

            if (sonIzq < minHeap.size() && minHeap.get(sonIzq).getLlave() < minHeap.get(dad).getLlave()) {
                dad = sonIzq;

            } else if (sonDer < minHeap.size() && minHeap.get(sonDer).getLlave() < minHeap.get(dad).getLlave()) {
                dad = sonDer;
            }

            if( dad != i) {
                NodoMinHeap hoja = minHeap.get(i);
                minHeap.set(i, minHeap.get(dad));
                minHeap.set(dad, hoja);
                heapify(dad);
            }
        }

    public NodoMinHeap eliminarMin(){
        if(estaVacio()){
            System.out.println("El monticulo está vacío. \n");
            return null;
        }
        NodoMinHeap ultimo = minHeap.get(0);
        NodoMinHeap out = minHeap.remove(minHeap.size() - 1);
        if (!minHeap.isEmpty()){
                minHeap.set(0, out);
                downHeapify(0);
            }
        return ultimo;
    }

        private void downHeapify(int i){
        while(true){
            int ladoIzq = hijoIzq(i);
            int ladoDer = hijoDer(i);
            int menor = i;

            if (ladoIzq < minHeap.size() && minHeap.get(ladoIzq).getLlave() < minHeap.get(menor).getLlave()){
                    menor = ladoIzq;
            }
            if (ladoDer < minHeap.size() && minHeap.get(ladoDer).getLlave() < minHeap.get(menor).getLlave()){
                menor = ladoDer;
            }
            if ( menor != i) {
                    NodoMinHeap hoja = minHeap.get(i);
                    minHeap.set(i, minHeap.get(menor));
                    minHeap.set(menor, hoja);
                    i = menor;
            } else{
                break;
            }
            }

        }

    public NodoMinHeap peek(){
        if (estaVacio()){
            System.out.println("El monticulo está vacía.\n");
            return null;
        }
        return minHeap.get(0);
    }

    public NodoMinHeap pop(){
        if (estaVacio()){
            System.out.println("El monticulo está vacío.\n");
            return null;
        }
        return eliminarMin();
    }

}
