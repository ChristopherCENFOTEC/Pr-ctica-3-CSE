public class NodoMinHeap {
        //Atributos
        private String nombre;
        private String especie;
        private String raza;
        private int llave;

        //Métodos
        //Constructor
        public NodoMinHeap(String nombre, String especie, String raza, int llave) {
            this.nombre = nombre;
            this.especie = especie;
            this.raza = raza;
            this.llave = llave;
        }

        //Getters
        public String getNombre() {
            return nombre;
        }

        public String getEspecie() {
            return especie;
        }

        public String getRaza() {
            return raza;
        }

        public int getLlave() {
            return llave;
        }

        //Setters
        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setEspecie(String especie) {
            this.especie = especie;
        }

        public void setRaza(String raza) {
            this.raza = raza;
        }

        //toString
        public String toString(){
            return "Llave " + llave +
                    "\n Nombre " + nombre +
                    "\n Especie " + especie +
                    "\n Raza " + raza + "\n";
        }
}
