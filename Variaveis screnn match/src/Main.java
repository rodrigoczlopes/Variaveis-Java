//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //System.out.printf("Esse é o Screen Match");

        System.out.println("Filme: Top Gun: Maverick");

        int anoDeLancamento = 2022;
        System.out.println("Ano de lançamento: " + anoDeLancamento);

        boolean incluidoNoPlano = true;

        double notaDoFilme = 8.1;


        double media = (9.8 + 6.2 + 8.0) / 3;
        System.out.println(media);

        String sinopse;
        sinopse = """
                Filme de Avião
                foi lançado em:
                """ + anoDeLancamento;
        System.out.println(sinopse);

        String senha = "12345";
        if (senha.equals("12345")) {
            System.out.println("Acesso autorizado!");
        } else {
            System.out.println("Senha incorreta.");
        }

    }
}