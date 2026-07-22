public abstract class Building implements CarbonFootprint{
    private int numPessoas;
    private boolean usaEnergiaRenovavel;
    private int numLampadas;
    private boolean usoArCondicionado;

    public Building(int numPessoas, boolean usaEnergiaRenovavel, int numLampadas, boolean usoArCondicionado) {
        this.numPessoas = numPessoas;
        this.usaEnergiaRenovavel = usaEnergiaRenovavel;
        this.numLampadas = numLampadas;
        this.usoArCondicionado = usoArCondicionado;
    }

    public int getNumPessoas() {
        return numPessoas;
    }

    public void setNumPessoas(int numPessoas) {
        this.numPessoas = numPessoas;
    }

    public boolean isUsaEnergiaRenovavel() {
        return usaEnergiaRenovavel;
    }

    public void setUsaEnergiaRenovavel(boolean usaEnergiaRenovavel) {
        this.usaEnergiaRenovavel = usaEnergiaRenovavel;
    }

    public int getNumLampadas() {
        return numLampadas;
    }

    public void setNumLampadas(int numLampadas) {
        this.numLampadas = numLampadas;
    }

    public boolean isUsoArCondicionado() {
        return usoArCondicionado;
    }

    public void setUsoArCondicionado(boolean usoArCondicionado) {
        this.usoArCondicionado = usoArCondicionado;
    }

    @Override
    public double getCarbonFootprint(){
        return (52.5*numPessoas);
    }
}
