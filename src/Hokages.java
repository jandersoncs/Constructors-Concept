public class Hokages {

    String nome;
    int idade;
    boolean vivoOuMorto;


    //No args constructors
    public Hokages(){

    }
    //All args constructors
    public Hokages(String nome, int idade, boolean vivoOuMorto){
        this.nome = nome;
        this.idade = idade;
        this.vivoOuMorto = vivoOuMorto;
    }

    public void mostraMetodos(){
        System.out.println("Meu nome é: " + this.nome);
        System.out.println("Minha idade é: " + this.idade);
        if(this.vivoOuMorto == true){
            System.out.println("Eu estou vivo :)");
        } else{
            System.out.println("Eu estou ou morto :(");
        }

    }

}


