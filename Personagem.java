import java.util.Random;

public abstract class Personagem {
    protected String nome;
    protected int saude;
    protected int energia;
    protected int forca;
    
    public Personagem(String nome, int saude, int energia, int forca) {
        this.nome = nome;
        this.saude = saude;
        this.energia = energia;
        this.forca = forca;
    }
    
    public void atacar(Personagem alvo) {
        System.out.println(nome + " ataca " + alvo.nome);
        alvo.serAtacado(this.calcularDano());
    }
    
    public void serAtacado(int dano) {
        int danoRecebido = dano - this.defender();
        if (danoRecebido > 0) {
            this.saude -= danoRecebido;
            System.out.println(this.nome + " sofre " + danoRecebido + " pontos de dano.");
        } else {
            System.out.println(this.nome + " defendeu o ataque!");
        }
    }
    
    public abstract int defender();
    
    public void usarItem(Item item) {
        item.usar(this);
    }
    
    
    private int calcularDano() {
        Random random = new Random();
        return this.forca + random.nextInt(10); // Calcula dano baseado na força com um valor aleatório
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getSaude() {
        return saude;
    }
}