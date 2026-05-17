package com.example.BinarySearch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ArrayTest {

    private Array underTest = new Array();

    private final Integer[] SORTED_ARRAY = new Integer[]{1, 5, 6, 9, 11, 14, 16, 18};

    private final Integer[] TWICE_SHIFTED_ARRAY = new Integer[]{16, 18, 1, 5, 6, 9, 11, 14};

    private final Integer[] FULLY_SHIFTED_ARRAY = new Integer[]{5, 6, 9, 11, 14, 16, 18, 1};


    @Test
    void canGetIndexOfTarget(){
        int indexOf5 = underTest.getIndexOfTarget(SORTED_ARRAY, 5);
        assertEquals(1, indexOf5);

        int indexOf14 = underTest.getIndexOfTarget(SORTED_ARRAY, 14);
        assertEquals(5, indexOf14);
    }

    @Test
    void canHandleTargetThatIsNotPresent(){
        int indexOf7 = underTest.getIndexOfTarget(SORTED_ARRAY, 7);
        assertEquals(-1, indexOf7);
    }

    @Test
    void canHandleTargetThatIsOutOfRange() {
        int indexOf25 = underTest.getIndexOfTarget(SORTED_ARRAY, 25);
        assertEquals(-1, indexOf25);
    }

    @Test
    void canIdentifyShiftAndReturnTarget(){
        int indexOf5 = underTest.getIndexOfTargetFromShiftedArray(TWICE_SHIFTED_ARRAY, 5);
        assertEquals(3, indexOf5);

        int indexOf14 = underTest.getIndexOfTargetFromShiftedArray(TWICE_SHIFTED_ARRAY, 14);
        assertEquals(7, indexOf14);
    }

    @Test 
    void canIdentifyAFullShiftAndReturnTarget(){
        int indexOf5 = underTest.getIndexOfTargetFromShiftedArray(FULLY_SHIFTED_ARRAY, 5);
        assertEquals(0, indexOf5);

        int indexOf14 = underTest.getIndexOfTargetFromShiftedArray(FULLY_SHIFTED_ARRAY, 14);
        assertEquals(4, indexOf14);
    }

    @Test
    void canReturnTargetWhenArrayNotShifted(){
        int indexOf5 = underTest.getIndexOfTargetFromShiftedArray(SORTED_ARRAY, 5);
        assertEquals(1, indexOf5);

        int indexOf14 = underTest.getIndexOfTargetFromShiftedArray(SORTED_ARRAY, 14);
        assertEquals(5, indexOf14);
    }

    @Test
    void canIdentifyShiftAndHandleTargetNotBeingPresent(){
        int indexOf7 = underTest.getIndexOfTargetFromShiftedArray(TWICE_SHIFTED_ARRAY, 7);
        assertEquals(-1, indexOf7);

        int indexOf25 = underTest.getIndexOfTargetFromShiftedArray(TWICE_SHIFTED_ARRAY, 25);
        assertEquals(-1, indexOf25);
    }
}
