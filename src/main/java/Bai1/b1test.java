package Bai1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class b1test {
    private b1 b;

    @BeforeEach
    public void tao() {
        b = new b1();
    }

    @Test
    public void ktmatkhaunull() {
        assertThrows(IllegalArgumentException.class, () -> b.kiemtramk(null));
    }

    @Test
    public void ktmatkhaubien8kytu_hople() {
        assertTrue(b.kiemtramk("Abcdef1g"));
    }

    @Test
    public void ktmatkhauduoi8kytu_khonghople() {
        assertFalse(b.kiemtramk("Abcde1g"));
    }

    @Test
    public void ktmatkhautren20kytukohople(){
        assertFalse(b.kiemtramk("Abcccccccccccccccccc12"));
    }
    @Test
    public void ktmatkhauthieuchuhoakohople(){
        assertFalse(b.kiemtramk("abcdefg1"));
    }
    @Test
    public void ktmatkhauchusokohople(){
        assertFalse(b.kiemtramk("abcdefg"));
    }
}
