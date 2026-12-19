import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LaptopServiceTest {
    public LaptopService service;
    @BeforeEach
    void setUp(){
        service = new LaptopService();
        service.them(new Laptop("LAPTOP01","ACER NITRO 67","ACER",16,6700000));
    }
    @Test
    public void HL_co4Ram(){
        assertTrue(service.sua(new Laptop("LAPTOP01","ACER NITRO 67","ACER",4,6700000)));
    }
    @Test
    public void HL_co64Ram(){
        assertTrue(service.sua(new Laptop("LAPTOP01","ACER NITRO 67","ACER",64,6700000)));
    }
    @Test
    public void KHL_co3Ram(){
        assertFalse(service.sua(new Laptop("LAPTOP01","ACER NITRO 67","ACER",3,6700000)));
    }
    @Test
    public void KHL_co65Ram(){
        assertFalse(service.sua(new Laptop("LAPTOP01","ACER NITRO 67","ACER",65,6700000)));
    }
    @Test
    public void HL_co32Ram(){
        assertTrue(service.sua(new Laptop("LAPTOP01","ACER NITRO 67","ACER",32,6700000)));
    }
}