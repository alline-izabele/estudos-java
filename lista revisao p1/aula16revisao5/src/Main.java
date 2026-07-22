import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        Artista a1 = new Artista("AG", "Ariana Grande", "Americana");
        Artista a2 = new Artista("EXO", "EXO", "Sul-Coreano");
        Artista a3 = new Artista("JL", "Jaloo", "Brasileiro");

        Musica m1 = new Musica("DW1", "Dangerous Woman", 3.18, "Problem", "Ariana Grande");
        Musica m2 = new Musica("LO2", "Lucky One", 3.40, "Monster", "EXO");
        Musica m3 = new Musica("CA5", "Céu Azul", 3.10, "QSA", "Jaloo");

        ArrayList<Artista> artistaList = new ArrayList<>();
        ArrayList<Musica> musicaList = new ArrayList<>();

        artistaList.add(a1);
        artistaList.add(a2);
        artistaList.add(a3);

        musicaList.add(m1);
        musicaList.add(m2);
        musicaList.add(m3);

        System.out.println("Digite 1 para pesquisar por nome ou nacionalidade de artista, ou 2 para pesquisar musicas de um album");
        int escolha = ler.nextInt();
        ler.nextLine();
        if(escolha == 1){
            System.out.println("Pesquise por artista (nome ou nacionalidade):");
            String art = ler.nextLine();

            for(Artista a:artistaList){
                if(a.getNome().equals(art)){
                    System.out.println("Musicas do artista pesquisado:");
                    for(Musica m:musicaList){
                        if(m.getArtista().equals(art)){
                            System.out.println("Nome: " + m.getNome() +" - Album: "+ m.getAlbum());
                        }
                    }
                }
            }
        }
        else{
            System.out.println("Pesquise por album: ");
            String album = ler.nextLine();

            for(Musica m:musicaList){
                if(m.getAlbum().equals(album)){
                    System.out.println(m.getNome());
                }
            }
        }



    }
}