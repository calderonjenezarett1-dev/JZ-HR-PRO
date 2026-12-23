import com.sun.net.httpserver.*;
import java.net.*;
public class Main {
 public static void main(String[] args) throws Exception {
  int port=args.length>0?Integer.parseInt(args[0]):8080;
  var server=HttpServer.create(new InetSocketAddress("127.0.0.1",port),0);
  server.createContext("/",new Router()); server.setExecutor(java.util.concurrent.Executors.newFixedThreadPool(8)); server.start();
  System.out.println("JZ HR Pro: http://localhost:"+port);
  if (Boolean.getBoolean("jz.open")) {
   try { java.awt.Desktop.getDesktop().browse(URI.create("http://localhost:"+port)); }
   catch (Exception e) { System.err.println("Abra http://localhost:"+port+" en su navegador."); }
  }
 }
}
