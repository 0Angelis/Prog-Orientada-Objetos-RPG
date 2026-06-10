public class Arma extends Item {
    private int poder;
    
    public Arma(String nome, int poder) {
        super(nome);
        this.poder = poder;
    }
    
    @Override
    public void usar(Personagem personagem) {
        personagem.forca += poder; // Incrementa a força do personagem temporariamente
        System.out.println(personagem.getNome() + " equipou " + this.getNome() + " e ganhou " + poder + " de força.");
    }
}