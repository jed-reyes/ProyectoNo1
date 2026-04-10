public class tablero {
        private char[][] matriz;
        public char[][] getMatriz() {
                return matriz;
        }
        public void setMatriz(char[][] nuevaMatriz) {
                this.matriz = nuevaMatriz;
        }
        //constructor
        public tablero() {
            matriz = new char[10][10];
                inicializar();
        }
        //llenar el tablero con espacios vacios
        public void inicializar(){
                for(int i = 0; i < 10; i++){
                        for(int j = 0; j < 10; j++){
                                matriz[i][j] = '-';
                        }
                }
        }
        //Mostrar tablero
        public void mostrar(){
                for (int i = 0; i < 10; i++){
                        for (int j = 0; j < 10; j++){
                                System.out.print(matriz[i][j] + " ");

                        }
                        System.out.println();
                }
        System.out.println("Josue Emanuel David Reyes Yumán");
                System.out.println("Carnet: 7690-25-10867");
        }
        //colocar ficha en el tablero}
        public boolean colocarFicha(int fila, int columna, char simbolo){
        //Verficar limites de la matriz
        if (fila < 0 || fila >= 10 || columna < 0 || columna >= 10){
            System.out.println("Esa posicion no existe en el tablero");
            return false;
        }
           //verificar si la casilla esta llibre
        if (matriz[fila][columna] == '-'){
                matriz[fila][columna] = simbolo;
        return true;
        }else {
                System.out.println("Casilla ocupada");
                return false;
        }
        }
        public boolean verificarGanador(char simbolo){
                for(int i = 0; i < 10; i++){
                        for(int j = 0; j < 8; j++){
                           if (matriz[i][j] == simbolo && matriz[i][j+1] == simbolo && matriz[i][j+2] == simbolo){




                                   return true;

                           }
                        }
                }
        return false;
        }
        public boolean verificarGanador(int fila, int columna, char simbolo){
                int[][] direcciones = {
                        {0,1}, // horizontal
                        {1,0}, // vertical
                        {1,1}, //Diagonal principal
                        {1,-1} //Diagonal secundaria





                };
                for (int[] dir : direcciones){
                int contador = 1;
                int f = fila + dir[0];
                int c = columna + dir[1];

                while (f >= 0 && f < 10 && c >= 0 && c < 10 && matriz[f][c] == simbolo){
                contador++;
                f += dir[0];
                c += dir[1];
                }
                f = fila  - dir[0];
                c = columna - dir[1];
                while (f >= 0 && f < 10 && c >= 0 && c < 10 && matriz[f][c] == simbolo){
                contador++;
                f -= dir[0];
                c -= dir[1];
                }
                if  (contador >= 3){
                        return true;
                }
                }
        return false;
        }
        public boolean hayEmpate() {
                for(int i = 0; i < 10; i++){
                        for(int j = 0; j < 10; j++){
                                if(matriz[i][j] == '-'){
                                        return false; // aun hay espacios
                                }
                        }
                }
                return true; // tablero lleno
        }
}
/*       Josue Emanuel David Reyes Yuman
   Carnet 7690-25-10867 y chat gpt 👍                */