import controllers.Client;
import proxy.SecuredProxy;
import services.IService;
import services.IServiceImpl;
import proxy.ProxyCache;

import java.net.Proxy;

public class test {
    public static void main(String[] args) {

       //IService service= new IServiceImpl();
        IService cache=new ProxyCache();
       var securedProxy = new SecuredProxy();
       securedProxy.setTarget(cache);
      securedProxy.setPassword("12345");

        Client client = new Client();
        IService proxy = new ProxyCache();
        client.setService(securedProxy);
        System.out.println("client performs0 "+ client.perform(55));
        System.out.println("client performs0 "+ client.perform(77));
        System.out.println("client performs0 "+ client.perform(33));
    }
}
