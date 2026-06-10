
// Classes específicas de Personagem
public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome, 120, 80, 100); // Valores iniciais arbitrários
    }
    
    @Override
    public int defender() {
        return 20; // Guerreiro tem um bônus de defesa
    }

}
