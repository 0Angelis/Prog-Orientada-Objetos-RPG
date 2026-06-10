public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome, 110, 90, 40); // Valores iniciais arbitrários
    }
    
    @Override
    public int defender() {
        return 15; // Arqueiro tem um bônus de defesa menor
    }
}