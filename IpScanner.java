import java.io.IOException;

public class IpScanner {

    public void verificarIp(Ip ip) throws IOException, InterruptedException {

        ProcessBuilder processo = new ProcessBuilder(
            "ping", "-c", "1", "-W", "2", ip.getEndereco()
        );

        Process resultado = processo.start();

        int codigo = resultado.waitFor();

        boolean ativo = codigo == 0;

        System.out.println(
            ip.getEndereco() + ": " + ativo
        );
    }
}
