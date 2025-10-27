public class Main {
    public static void main(String[] args) {
        Dicionario dicionario = new Dicionario();

        dicionario.adicionarPalavra("Olá", "Sei lá");
        dicionario.adicionarPalavra("Olá", "É uma forma de cumprimentar");
        dicionario.adicionarPalavra("Tchau", "É uma forma de se despedir");
        dicionario.adicionarPalavra("Oi", "É uma forma de cumprimentar");
        dicionario.adicionarPalavra("Eai", "É uma forma informal de cumprimentar");

        dicionario.exibirPalavras().forEach((String palavra, String definicao) -> System.out.println(palavra+" = "+definicao));
        System.out.println();
        dicionario.removerPalavra("Oi");

        dicionario.exibirPalavras().forEach((String palavra, String definicao) -> System.out.println(palavra+" = "+definicao));
        System.out.println();
        System.out.println("Tchau = "+dicionario.pesquisarPorPalavra("Tchau"));
    }
}
