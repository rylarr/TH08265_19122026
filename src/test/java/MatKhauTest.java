import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatKhauTest {
    @Test
    void KHL_dodai7(){
        assertFalse(MatKhau.kiemTra("abcd123"));
    }
    @Test
    void HL_dodai8(){
        assertTrue(MatKhau.kiemTra("Abcd1234"));
    }
    @Test
    void HL_dodai20(){
        assertTrue(MatKhau.kiemTra("Abcd1234567890qwerty"));
    }
    @Test
    void KHL_dodai21(){
        assertFalse(MatKhau.kiemTra("abcd1234567890qwertyu"));
    }
    @Test
    void KHL_thieuChuHoa(){
        assertFalse(MatKhau.kiemTra("123abcd"));
    }
    @Test
    void KHL_thieuChuSo(){
        assertFalse(MatKhau.kiemTra("abcd"));
    }
    @Test
    void KHL_pwnullkhaibaoException(){
        assertThrows(IllegalArgumentException.class, () -> MatKhau.kiemTra(null));
    }
}