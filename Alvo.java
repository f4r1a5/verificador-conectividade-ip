import java.util.List;
import java.util.ArrayList;

public class Alvo{

  private List<Ip> listaips = new ArrayList<Ip>();
  
  
  
  
  
  public void adicionaIp(Ip ip){
  listaips.add(ip);
  }
  public void removerIp(Ip ip){
  listaips.remove(ip);
  }
  public List<Ip> getIps() {
    return listaips;
  }
  
  
}
