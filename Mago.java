public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome, 100, 150, 60); // Valores iniciais arbitrários
    }
    
    @Override
    public int defender() {
        return 10; // Mago tem um bônus de defesa menor
    }
}