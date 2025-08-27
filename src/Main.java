public class Main {
    public static void main(String[] args) {

        Hokages hashirama = new Hokages("Hashirama Senju", 26, false);
        hashirama.mostraMetodos();
        Hokages tobirama = new Hokages("Tobirama Senju", 35, false);
        tobirama.mostraMetodos();
        Hokages hiruzen = new Hokages("Hiruzen Sarutobi", 40, false);
        hiruzen.mostraMetodos();
        Hokages minato = new Hokages("Minato Namikaze", 30, false);
        minato.mostraMetodos();
        Hokages tsunade = new Hokages("Tsunade Senju", 45, true);
        tsunade.mostraMetodos();
        Hokages kakashi = new Hokages("Kakashi Hatake", 35, true);
        kakashi.mostraMetodos();
        Hokages naruto = new Hokages("Naruto Uzumaki", 30, true);
        naruto.mostraMetodos();



    }


}
