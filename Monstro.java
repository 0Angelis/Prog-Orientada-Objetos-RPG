
// Classe base para Monstro
public abstract class Monstro extends Personagem {
    public Monstro(String nome, int saude, int energia, int forca) {
        super(nome, saude, energia, forca);
    }
    
    @Override
    public int defender() {
        return 0; // Monstros não têm bônus de defesa
    }
}



