package services;

public class IServiceImpl implements IService {
    @Override
    public double compute(int t) {
        System.out.println("IService Computing ......");
        return Math.cos(t * Math.PI / 180) * Math.sqrt(t * t);
    }
}
