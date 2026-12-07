import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Principal {

    public static void main(String[] args) throws Exception {
        int op;
        BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in));
        Transportadora transportadora = new Transportadora();

        String arqConfig;
        System.out.println("Digite o arquivo de configuracoes:");
        arqConfig = leitor.readLine();
        transportadora.carregarConfiguracoes(arqConfig);

        do {
            System.out.println("digite o que gostaria de fazer");
            System.out.println("1-importar arquivo de encomendas");
            System.out.println("2-ixibir a lista de encomendas normais");
            System.out.println("3-exibir a lista de encomendas Expressas");
            System.out.println("0-sair");
            System.out.println("Escolha:");
            op = Integer.parseInt(leitor.readLine());

            switch (op) {

                case 1:
                    String arqDados;
                    System.out.println("Digitig.ce o arquivo de encomendas:");
                    arqDados = leitor.readLine();
                    transportadora.importarDados(arqDados);
                    break;

                case 2:
                    transportadora.mostrarNormais();
                    break;

                case 3:
                    transportadora.mostrarExpressas();
                    break;

                case 0:
                    System.out.println("saiu do programa");
                    break;

                default:
                    System.out.println("Opcao invalida");
            }
        } while (op != 0);
    }
}