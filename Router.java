import com.sun.net.httpserver.*;
import java.nio.file.*;
import java.util.*;
public class Router implements HttpHandler {
 private final Store store=new Store(); private final Sessions sessions=new Sessions();
 public void handle(HttpExchange x) throws java.io.IOException {
  try {
   String path=x.getRequestURI().getPath(), method=x.getRequestMethod();
   if(path.equals("/style.css")){x.getResponseHeaders().set("Content-Type","text/css; charset=utf-8");Http.bytes(x,200,Assets.read("web/style.css"));return;}
   if(path.equals("/logo.svg")){x.getResponseHeaders().set("Content-Type","image/svg+xml");Http.bytes(x,200,Assets.read("web/logo.svg"));return;}
   if(path.equals("/login") && method.equals("POST")) {
    var f=Forms.parse(x); if(!Accounts.login(f.get("user"),f.get("password"))){Http.send(x,401,"Credenciales incorrectas");return;}
    sessions.start(x); Http.redirect(x,"/");return;
   }
   if(path.equals("/logout") && method.equals("POST")){sessions.end(x);Http.redirect(x,"/");return;}
   if(!sessions.valid(x)){Http.send(x,200,new String(Assets.read("web/login.html"), java.nio.charset.StandardCharsets.UTF_8));return;}
   if(path.equals("/") && method.equals("GET")){Http.send(x,200,Dashboard.render(store));return;}
   if(path.startsWith("/module/")){String key=path.substring(8); Module m=Catalog.find(key); if(m==null){Http.send(x,404,"No encontrado");return;}
    if(method.equals("POST")){var f=Forms.parse(x);if(f.containsKey("_index")){store.change(key,Integer.parseInt(f.get("_index")),f.getOrDefault("_rev",""),f,f.containsKey("_delete"));}else{store.add(key,f);} Http.redirect(x,path);return;}
    Http.send(x,200,Pages.module(m,store,Forms.query(x.getRequestURI().getRawQuery())));return;}
   if(path.equals("/export")){String key=Forms.query(x.getRequestURI().getRawQuery()).getOrDefault("module",""); if(Catalog.find(key)==null){Http.send(x,404,"No encontrado");return;} Exports.csv(x,store,key);return;}
   if(path.equals("/backup") && method.equals("POST")){Backup.save(store);Http.redirect(x,"/");return;}
   Http.send(x,404,"No encontrado");
  } catch(Exception e){e.printStackTrace();Http.send(x,500,"Error al procesar la solicitud.");}
 }
}
