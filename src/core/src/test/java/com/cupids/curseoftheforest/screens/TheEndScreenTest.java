package com.cupids.curseoftheforest.screens;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TheEndScreenTest {
    @Test
    void creditsListEveryTeamMember() {
        assertEquals(3, TheEndScreen.CREDITS.size());
    }

    @Test
    void creditWithoutNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new TheEndScreen.Credit(" ", "Role"));
    }

    @Test
    void creditsCannotBeChanged() {
        assertThrows(UnsupportedOperationException.class,
                () -> TheEndScreen.CREDITS.add(new TheEndScreen.Credit("Extra", "Role")));
    }
}
