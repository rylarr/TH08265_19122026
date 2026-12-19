public class MatKhau {
    public static boolean kiemTra(String password){
        if (password == null){
            throw new IllegalArgumentException("password khong duoc de null");
        }
        if (password.length() < 8 || password.length() > 20){
            return false;
        }
        boolean coChuHoa = false;
        boolean coChuSo = false;
        for (int i = 0; i < password.length(); i++){
            char pw = password.charAt(i);
            if (Character.isUpperCase(pw))
                coChuHoa = true;
            if (Character.isDigit(pw))
                coChuSo = true;
        }
        return coChuHoa && coChuSo;
    }
}
