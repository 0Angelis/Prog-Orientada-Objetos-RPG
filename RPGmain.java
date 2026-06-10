// Classe principal para testar o sistema
public class RPGmain {
    public static void main(String[] args) {
        Guerreiro guerreiro = new Guerreiro("Carlos Bandicoot (Guerreiro)");
        Mago mago = new Mago("Patolino o Mago (Mago)");
        Arqueiro arqueiro = new Arqueiro("Bala no Alvo (Arqueiro)");
        Tanque anao = new Tanque("Anão de Jardim (Tanque)");
        Goblin goblin = new Goblin("Goblin do Clash of Clans (Goblin)");
        Dragao dragao = new Dragao("Shenlong (Dragão)");
        Bruxa bruxa = new Bruxa("Bruxa do 71 (Bruxa)");


        Arma espada = new Arma("Espada", 20);
        Arma arco = new Arma("Arco e Flecha", 60);
        Armadura armadura = new Armadura("Capa Magica", 30);
        Escudo escudo = new Escudo("Escudo de Obsidiana", 100);
        Pocao pocaoCura = new Pocao("Poção de Cura", 100);
        
       
       
        System.out.println("\n \nBem-vindo ao mundo de Aventura na Terra dos Princípios Orientados a Objetos(RPG-OOP)\n");
        System.out.println("Neste mundo, heróis e criaturas mágicas lutam constantemente pelo poder.\n \n");


        System.out.println("Nossos bravos heróis embarcam em uma jornada perigosa em direção à densa floresta onde o mascote Ratuê foi capturado por criaturas sombrias...\n");

        System.out.println("Nossos heróis começam a equipar seus itens para a batalha iminente...\n");

       
        guerreiro.usarItem(espada);
        mago.usarItem(armadura);
        arqueiro.usarItem(arco);
        anao.usarItem(escudo);

        System.out.println("\n\nNo entanto, enquanto se aproximam da floresta, hordas de dragões furiosos, goblins astutos e bruxas malévolas surgem para impedir o resgate do querido mascote Ratuê...\n");

        System.out.println("\nNossos heróis se preparam para uma batalha épica contra as forças do mal! \n");

        mago.atacar(dragao);
        arqueiro.atacar(dragao);
        mago.atacar(bruxa);
        
        bruxa.atacar(anao);
        goblin.atacar(guerreiro);
        bruxa.atacar(mago);
        dragao.atacar(guerreiro);
        dragao.atacar(anao);
        
        guerreiro.atacar(bruxa);
        guerreiro.atacar(goblin);
        
        pocaoCura.usar(guerreiro);
        System.out.println("\nDurante o confronto final com o dragão, nosso herói Carlos Bandicoot luta com bravura, mas sucumbe aos ferimentos, sacrificando-se pelo sucesso da missão.\n");
        dragao.atacar(guerreiro);
        arqueiro.atacar(dragao);

        System.out.println("\nCom sua mira afiada e o coração repleto de vingança pela perda de seu amigo, o Arqueiro Bala no Alvo, lança uma flecha certeira que encontra seu alvo com precisão mortal");
        System.out.println("\nEliminando o último inimigo que permanecia em meio à floresta, assegurando justiça para Bandicoot e garantindo o resgate de Ratuê.");
       
        
        System.out.println("\nPatolino o Mago, o melhor amigo de Carlos Bandicoot, fica totalmente triste pelo ocorrido, suas lágrimas refletindo a perda irreparável.\n");
        System.out.println("No entanto, com o tempo, ele encontra forças para superar sua dor, lembrando-se dos momentos felizes que compartilhou com Bandicoot e prometendo honrar seu legado.\n");

        // Resultado da história
        System.out.println("\nApós uma longa e árdua batalha, nossos heróis emergem vitoriosos! \n");

        // Exibir estado final dos personagens
        System.out.println("Estado final dos personagens:\n");
        System.out.println(guerreiro.getNome() + ": Saúde = " + guerreiro.getSaude() + ", Energia = " + guerreiro.energia);
        System.out.println(mago.getNome() + ": Saúde = " + mago.getSaude() + ", Energia = " + mago.energia);
        System.out.println(arqueiro.getNome() + ": Saúde = " + arqueiro.getSaude() + ", Energia = " + arqueiro.energia);
        System.out.println(anao.getNome() + ": Saúde = " + anao.getSaude() + ", Energia = " + anao.energia);
        System.out.println(goblin.getNome() + ": Saúde = " + goblin.getSaude() + ", Energia = " + goblin.energia);
        System.out.println(dragao.getNome() + ": Saúde = " + dragao.getSaude() + ", Energia = " + dragao.energia);
        System.out.println(bruxa.getNome() + ": Saúde = " + bruxa.getSaude() + ", Energia = " + bruxa.energia);



        System.out.println("\n\n\nE assim, com a luz do amanhecer brilhando sobre eles, nossos heróis partem, prontos para enfrentar novas aventuras e desafios, sabendo que sua amizade e coragem sempre os guiarão em frente.");
        System.out.println("Patolino o Mago, com lágrimas nos olhos e o peso da perda em seu coração, ergue-se com determinação para honrar a memória de seu amigo Carlos Bandicoot.");
        System.out.println("Ele sabe que o verdadeiro legado de Bandicoot vive não apenas em suas memórias, mas nas lições de coragem e amizade que ele deixou para trás.");
        System.out.println("Com sorrisos cansados, mas cheios de esperança, nossos heróis se despedem da floresta, prontos para enfrentar novos desafios e aventuras.");
        System.out.println("Pois, enquanto o sol nasce sobre o horizonte, uma nova jornada aguarda, e eles partem, guiados pela amizade, coragem e determinação que os unem.");
        System.out.println("Enquanto a floresta se acalma e os pássaros cantam sua canção de liberdade, sabemos que, onde quer que nossos heróis vão, eles levarão consigo não apenas a memória de suas vitórias, mas também a promessa de um novo amanhecer.");
        System.out.println("\n\nFim.\n\n\n\n\n\n");
    }
}

