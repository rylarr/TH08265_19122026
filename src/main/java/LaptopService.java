import java.util.ArrayList;
import java.util.List;

public class LaptopService {
    private List<Laptop> dsLaptop = new ArrayList<>();
    public void them(Laptop lt){
        dsLaptop.add(lt);
    }
    public Laptop timTheoMa(String ma){
        for (Laptop lt : dsLaptop){
            if (lt.getMa().equals(ma)){
                return lt;
            }
        }
        return null;
    }
    public boolean sua(Laptop moi){
        Laptop ltmoi = timTheoMa(moi.getMa());
        if (ltmoi == null){
            throw new IllegalArgumentException("Ma khong ton tai");
        }
        if (moi.getRam() < 4 || moi.getRam() > 64){
            return false;
        }
        ltmoi.setTen(moi.getTen());
        ltmoi.setHang(moi.getHang());
        ltmoi.setRam(moi.getRam());
        ltmoi.setGia(moi.getGia());
        return true;
    }
}
