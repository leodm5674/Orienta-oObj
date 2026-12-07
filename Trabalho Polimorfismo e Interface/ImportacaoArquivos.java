import java.io.IOException;

public interface ImportacaoArquivos {
    void carregarConfiguracoes(String arqConfig) throws IOException;
    void importarDados(String arqDadosEntrada) throws IOException;
}