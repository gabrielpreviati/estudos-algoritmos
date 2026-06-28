public class PesquisaBinaria {
    public static int[] criarLista(){
        int[] lista = new int[] {1023, 1107, 1256, 1340, 1502, 1689, 1734};
        return lista;
    }

    public static int pesquisa(int[] lista, int alvo) {
        int baixo = 0;
        int alto = lista.length - 1;

        while(baixo <= alto){
            int meio = baixo + (alto - baixo) / 2;

            if(lista[meio] == alvo){
                return meio;
            } else if(lista[meio] < alvo){
                baixo = meio + 1;
            } else {
                alto = meio - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] lista = criarLista();
        int item = 1689;

        int resultado = pesquisa(lista, item);

        if(resultado != -1){
            System.out.println("O produto está na prateleira " + resultado);
        } else {
            System.out.println("O produto não está no estoque");
        }
    }
}