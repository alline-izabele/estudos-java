public class Maiores {
    private int um;
    private int dois;
    private int tres;
    private int quatro;
    private int cinco;
    private static int maior;


    public int getUm() {
        return um;
    }

    public void setUm(int um) {
        this.um = um;
    }

    public int getDois() {
        return dois;
    }

    public void setDois(int dois) {
        this.dois = dois;
    }

    public int getTres() {
        return tres;
    }

    public void setTres(int tres) {
        this.tres = tres;
    }

    public int getQuatro() {
        return quatro;
    }

    public void setQuatro(int quatro) {
        this.quatro = quatro;
    }

    public int getCinco() {
        return cinco;
    }

    public void setCinco(int cinco) {
        this.cinco = cinco;
    }

    public int getMaior(){
        return maior;
    }
    public void setMaior(int maior){
        this.maior = maior;
    }

    public static int maiorDois(int um, int dois){
        if(um > dois)
            maior = um;
        else
            maior = dois;
        return maior;
    }
    public static int maiorTres(int um, int dois, int tres){
        if(maiorDois(um, dois) > tres)
            maior = maiorDois(um, dois);
        else
            maior = tres;
        return maior;
    }
    public static int maiorQuatro(int um, int dois, int tres, int quatro){
        if(maiorTres(um, dois, tres) > quatro)
            maior = maiorTres(um, dois, tres);
        else
            maior = quatro;
        return maior;
    }
    public static int maiorCinco(int um, int dois, int tres, int quatro, int cinco){
        if(maiorQuatro(um, dois, tres, quatro) > cinco)
            maior = maiorQuatro(um, dois, tres, quatro);
        else
            maior = cinco;
        return maior;
    }
}
