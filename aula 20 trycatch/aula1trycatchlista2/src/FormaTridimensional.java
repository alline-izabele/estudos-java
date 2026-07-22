public class FormaTridimensional extends Forma{

    public FormaTridimensional(String nome){
        this.nome = nome;
    }

    public double obterVolume(){

        return 0;
    }

    @Override
    public void exibirDados(){
        super.exibirDados();
        System.out.println("Volume: " + obterVolume());
    }
}
