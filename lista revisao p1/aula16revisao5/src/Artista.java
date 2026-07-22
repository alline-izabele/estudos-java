public class Artista {
    private String cod;
    private String nome;
    private String nac;

    public Artista(String cod, String nome, String nac) {
        this.cod = cod;
        this.nome = nome;
        this.nac = nac;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNac() {
        return nac;
    }

    public void setNac(String nac) {
        this.nac = nac;
    }
}
