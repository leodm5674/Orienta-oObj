import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Transportadora implements ImportacaoArquivos {
    private float precoNormal;
    private float precoExpressa;

    private EncomendaNormal[] normais = new EncomendaNormal[1000];
    private EncomendaExpressa[] expressas = new EncomendaExpressa[1000];
    private int qtdNormais = 0;
    private int qtdExpressas = 0;

    @Override
    public void carregarConfiguracoes(String arqConfig) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(arqConfig));
        String linha = br.readLine(); // pula cabecalho
        linha = br.readLine();

        while (linha != null) {
            if (!linha.trim().equals("")) {
                String[] partes = linha.split(";", -1);
                String tipo = partes[1].trim();
                float valor = Float.parseFloat(partes[2].trim().replace(",", "."));

                if (tipo.equalsIgnoreCase("EN")) {
                    precoNormal = valor;
                }
                if (tipo.equalsIgnoreCase("EE")) {
                    precoExpressa = valor;
                }
            }
            linha = br.readLine();
        }

        br.close();
    }

    @Override
    public void importarDados(String arqDadosEntrada) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(arqDadosEntrada));
        String linha = br.readLine(); // pula cabecalho
        linha = br.readLine();

        while (linha != null) {
            if (!linha.trim().equals("")) {
                String[] partes = linha.split(";", -1);
                int numero = Integer.parseInt(partes[0].trim());
                String data = partes[1].trim();
                String tipo = partes[2].trim();
                String prazoStr = partes[3].trim();
                float peso = Float.parseFloat(partes[4].trim().replace(",", "."));
                String fone = partes[5].trim();

                if (tipo.equalsIgnoreCase("EN")) {
                    EncomendaNormal en = new EncomendaNormal(numero, data, peso);
                    normais[qtdNormais] = en;
                    qtdNormais++;
                }

                if (tipo.equalsIgnoreCase("EE")) {
                    int prazo = 0;
                    if (!prazoStr.equals("")) {
                        prazo = Integer.parseInt(prazoStr);
                    }
                    EncomendaExpressa ee = new EncomendaExpressa(numero, data, peso, prazo, fone);
                    expressas[qtdExpressas] = ee;
                    qtdExpressas++;
                }
            }
            linha = br.readLine();
        }

        br.close();
    }

    public void mostrarNormais() {
        for (int i = 0; i < qtdNormais; i++) {
            float frete = normais[i].calcularFrete(precoNormal);
            System.out.println(normais[i].getNumeroPedido() + ", " + normais[i].getPeso() + ", " + frete);
        }
    }

    public void mostrarExpressas() {
        for (int i = 0; i < qtdExpressas; i++) {
            float frete = expressas[i].calcularFrete(precoExpressa);
            System.out.println(expressas[i].getNumeroPedido() + ", " + expressas[i].getPeso() + ", " + frete);
        }
    }
}