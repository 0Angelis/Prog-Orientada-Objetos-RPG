

public class Pocao extends Item {
    private int cura;
    
    public Pocao(String nome, int cura) {
        super(nome);
        this.cura = cura;
    }
    
    @Override
    public void usar(Personagem personagem) {
        personagem.saude += cura; // Incrementa a saúde do personagem
        System.out.println(personagem.getNome() + " usou " + this.getNome() + " e recuperou " + cura + " de saúde.");
    }
}