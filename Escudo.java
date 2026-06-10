public class Escudo extends Item {
    private int resistencia;
    
    public Escudo(String nome, int resistencia) {
        super(nome);
        this.resistencia = resistencia;
    }
    
    @Override
    public void usar(Personagem personagem) {
        personagem.saude += resistencia; // Incrementa a saúde do personagem temporariamente
        System.out.println(personagem.getNome() + " equipou " + this.getNome() + " e ganhou " + resistencia + " de saúde.");
    }
}