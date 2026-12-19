package Bai2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LaptopServiceTest {
    private LaptopService ltsv;

    @BeforeEach
    public void tao(){
        ltsv = new LaptopService(List.of(
                new Laptop("LT1", "mt1", "hang1", 16, 36000000f),
                new Laptop("LT2", "mt2", "hang2", 8, 69000000f)
        ));
    }

    @Test
    public void suamatontai() {
        Laptop ltmoi = new Laptop("LT1", "Dell 1", "Dell ", 32, 38000000f);
        assertTrue(ltsv.sua(ltmoi));
        assertEquals(32, ltsv.laytatca().get(0).getRam());
        assertEquals("Dell 1", ltsv.laytatca().get(0).getTen());
    }

    @Test
    public void suamakhongtontai(){
        Laptop ltmoi=new Laptop("LT4", "Dell pro", "Dell fake ", 64, 36000000f);
        assertThrows(IllegalArgumentException.class,()->ltsv.sua(ltmoi));
    }

    @Test
    public void suarambientren64(){
        Laptop ltmoi = new Laptop("LT1", "Dell 1", "Dell ", 64, 69000000f);
        assertTrue(ltsv.sua(ltmoi));
        assertEquals(64,ltsv.laytatca().get(0).getRam());
    }

    @Test
    public void suarambienduoi4(){
        Laptop ltmoi = new Laptop("LT1", "Dell 1", "Dell ", 4, 69000000f);
        assertTrue(ltsv.sua(ltmoi));
        assertEquals(4,ltsv.laytatca().get(0).getRam());
    }
    @Test
    public void suarambienduoikhonghople(){
        Laptop ltmoi = new Laptop("LT1", "Dell 1", "Dell ", 3, 69000000f);
        assertThrows(IllegalArgumentException.class,()->ltsv.sua(ltmoi));
    }
    @Test
    public void suarambientrenkhonghople(){
        Laptop ltmoi = new Laptop("LT1", "Dell 1", "Dell ", 67, 69000000f);
        assertThrows(IllegalArgumentException.class,()->ltsv.sua(ltmoi));
    }
}
