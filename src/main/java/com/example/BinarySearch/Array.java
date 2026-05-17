package com.example.BinarySearch;

public class Array {

    public int getIndexOfTarget(Integer[] array, int target){
        int lowerRange = 0;
        int upperRange = array.length - 1;

        while (lowerRange <= upperRange){
            int middle = getMiddleOfRange(lowerRange, upperRange);
            int comparison = array[middle].compareTo(target);
            if(comparison == 0){
                return middle;
            } else if(comparison < 0){
                lowerRange = middle + 1;
            } else if (comparison > 0){
                upperRange = middle - 1;
            }
        }
        return -1;
    }

    private int getMiddleOfRange(int lowerRange, int upperRange){
        return (upperRange + lowerRange)/2;
    }

    public int getIndexOfTargetFromShiftedArray(Integer[] shiftedArray, int target){
        int indexShift = getShift(shiftedArray);
        int lengthOfArrays = shiftedArray.length;
        Integer[] array = new Integer[lengthOfArrays];
        
        // fill the elements of the new array 
        int mappingIndex = indexShift;
        for(int i = 0; i < lengthOfArrays; i++){
            array[i] = shiftedArray[mappingIndex];
            mappingIndex = getNextIndexForCircularArray(mappingIndex, lengthOfArrays);
        }

        int indexOfTargetInArray = getIndexOfTarget(array, target);
        return getEquivalentIndexForOriginalArray(indexOfTargetInArray, indexShift, lengthOfArrays);
    }

    private int getShift(Integer[] array){
        int indexOfMinValue = 0;
        int n = 1; 

        while(n < array.length){
            if(isValueLessThanFirstValue(array, n)){
                indexOfMinValue = n; 
                break;
            }
            n++;
        }
        return indexOfMinValue;
    }

    private boolean isValueLessThanFirstValue(Integer[] array, int indexOfValue){
        return array[0] > array[indexOfValue];
    }

    private int getNextIndexForCircularArray(int index, int arrayLength){
        index++;
        return index == arrayLength ? 0 : index;
    }

    private int getEquivalentIndexForOriginalArray(int index, int shift, int arrayLength){
        if(index == -1){
            return -1;
        }
        int newIndex = index + shift; 
        return newIndex >= arrayLength ? newIndex - arrayLength : newIndex;
    }


    // then do sort array 
}
