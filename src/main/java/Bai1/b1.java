package Bai1;

public class b1 {
    public boolean kiemtramk(String matkhau){
        if(matkhau==null){
            throw new IllegalArgumentException("Mật khẩu không được null ");
        }
        if(matkhau.length()<8||matkhau.length()>20){
            return false;
        }
        boolean cochuhoa=false;
        boolean cochuso=false;

        for(int i=0;i<matkhau.length();i++){
            char kytu=matkhau.charAt(i);
            if(Character.isUpperCase(kytu)){
                cochuhoa=true;
            }else if(Character.isDigit(kytu)){
                cochuso=true;
            }
        }
        return cochuhoa && cochuso;
    }
}
