
public class Main {

    public static void main(String[] args) {

        Alvo alvo = new Alvo();

        alvo.adicionaIp(new Ip("8.8.8.8", "IPv4"));
        alvo.adicionaIp(new Ip("192.168.1.20", "IPv4"));

        IpScanner scanner = new IpScanner();

        for (Ip ip : alvo.getIps()) {

            try {
                scanner.verificarIp(ip);

            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}
