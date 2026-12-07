import java.io.IOException;
 // isso aqui so obriga a classe transportadora ter que carregar as configuracoes e importar os dados
public interface ImportacaoArquivos {
    void carregarConfiguracoes(String arqConfig) throws IOException;
    void importarDados(String arqDadosEntrada) throws IOException;
}