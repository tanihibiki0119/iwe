package com.tanihibiki.iwe.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;


public class MenuItemTest {

    @Test
    void 回数もRIRも秒数もないと例外になる(){
        assertThrows(IllegalArgumentException.class, () -> {
            new MenuItem(1L, null, 10L, null, null, 1, null, null);
        });
    }

    @Test
    void 回数が入っていればつくれる(){
        MenuItem item = new MenuItem(1L, null, 10L, 10, null, 1, null, null);
        assertEquals(10,item.getTargetReps());
    }
}
