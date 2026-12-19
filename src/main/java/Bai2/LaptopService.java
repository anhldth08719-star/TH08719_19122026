package Bai2;

import java.util.ArrayList;
import java.util.List;

public class LaptopService {
    private final List<Laptop> ds=new ArrayList<>();
    public LaptopService(){
    }
    public LaptopService(List<Laptop> dulieubandau){
        if(dulieubandau!=null){
            ds.addAll(dulieubandau);
        }
    }
    public List<Laptop> laytatca(){
        return ds;
    }
    public boolean matontai(String ma){
        if(ma==null) return false;
        return ds.stream().anyMatch(lt->ma.equals(lt.getMa()));
    }
    public boolean sua(Laptop ltmoi){
        if(ltmoi==null||ltmoi.getMa()==null||ltmoi.getMa().isBlank()){
            throw new IllegalArgumentException("Mã không hợp lệ");
        }
        if(!matontai(ltmoi.getMa())){
            throw new IllegalArgumentException("Không tồn tại mã này"+ltmoi.getMa());
        }
        if(ltmoi.getRam()<4||ltmoi.getRam()>64){
            throw new IllegalArgumentException("Ram từ 4-64");
        }
        if(ltmoi.getGia()<0){
            throw new IllegalArgumentException("Giá không được âm");
        }
        for(int i=0;i<ds.size();i++){
            if(ds.get(i).getMa().equals(ltmoi.getMa())){
                ds.set(i,ltmoi);
                return true;
            }
        }
        return false;
    }
}
