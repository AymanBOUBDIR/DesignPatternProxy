package proxy;
import com.sun.jdi.request.ThreadDeathRequest;
import services.IService;

public class SecuredProxy implements IService {
    private IService target;
    private String password;
    @Override
    public double compute(int t) {
        if (password == "12345") {
            return target.compute(t);
        }
        else {
            throw new RuntimeException("Not Authorized");
        }
    }
public  void setTarget(IService target) {
        this.target = target;
}
public void setPassword(String password) {
        this.password = password;
}
}
