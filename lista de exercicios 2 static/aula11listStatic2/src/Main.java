public class Main {
    public static void main(String[] args) {
        Maiores num = new Maiores();
        num.setUm(12);
        num.setDois(262);
        num.setTres(894);
        num.setQuatro(966);
        num.setCinco(592);

        System.out.println(Maiores.maiorDois(num.getUm(), num.getDois()));
        System.out.println(Maiores.maiorTres(num.getCinco(),num.getTres(),num.getQuatro()));
        System.out.println(Maiores.maiorQuatro(num.getDois(),num.getQuatro(),num.getUm(), num.getTres()));
        System.out.println(Maiores.maiorCinco(num.getUm(), num.getDois(), num.getTres(), num.getQuatro(), num.getCinco()));
    }
}