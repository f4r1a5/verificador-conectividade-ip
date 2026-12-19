public class Ip{
	
 private String endereco;
 private String versao;
 
 public Ip (String endereco, String versao){
    this.endereco = endereco;
    this.versao = versao;
 }
  public String getEndereco(){
	  return endereco;
     
  }
  public void setEndereco(String novoendereco){
	  this.endereco = novoendereco;
	  
  }
  public String getVersao(){
	  return versao;
  }
  public void setVersao(String novaversao){
       this.versao = novaversao;
  }
}
