public class Tanque extends Personagem {
    public Tanque(String nome) {
        super(nome, 200, 150, 0); // Valores iniciais arbitrários
    }
    
    @Override
    public int defender() {
        return 40; // Anão tem um bônus de defesa menor
    }
}