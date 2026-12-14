public class Main {
    public static void main(String[] args) {
        int[] testPeOne = {5, 1, 7, 2, 3};
        System.out.println(sumEvenPositions(testPeOne));

        int[] testPeTwo = {10, 20, 30, 40};
        System.out.println(countAboveAverage(testPeTwo));

        int[] testPeFour = {12, 7, 40, 15};
        System.out.println(range(testPeFour));

        int[] testPeSix = {3, 8, 5};
        System.out.println(isSortedAscending(testPeSix));

        int[] testPeNine = {10, 20, 30, 40, 50};
        for(int x:testPeNine) {
            System.out.println(x);
        }
        reverse(testPeNine);
        for(int x:testPeNine) {
            System.out.println(x);
        }
    }

    /*
        peOne
        It returns the total of the elements at indexes 0, 2, 4 and so on. For {5, 1, 7, 2, 3} it returns 15 (5 + 7 + 3).
     */
    static int sumEvenPositions(int[] numbers){
        int result = 0;
        for(int i=0; i < numbers.length; i++) {
            if(i%2 == 0) {
                result += numbers[i];
            }
        }
        return result;
    }

    /*
        peTwo
        It returns how many values are strictly greater than the average of the array.
        For {10, 20, 30, 40} the average is 25.0, so it returns 2.
        Assume the array is non-empty.
     */
    static int countAboveAverage(int[] numbers) {
        int arraySum = 0;
        for(int number : numbers) {
            arraySum += number;
        }
        int arrayAverage = arraySum/ numbers.length;
        int countAboveAverage = 0;

        for(int number : numbers) {
            if(number > arrayAverage) {
                countAboveAverage++;
            }
        }
        return countAboveAverage;
    }

    /*
        peFour
        It returns the difference between the largest and the smallest value.
     */
    static int range(int[] numbers) {
        int lowestNumber = numbers[0];
        int highestNumber = numbers[0];
        for(int number:numbers) {
            if(number < lowestNumber) {
                lowestNumber = number;
            }
            if(number > highestNumber) {
                highestNumber = number;
            }
        }
        return highestNumber - lowestNumber;
    }

    /*
        peSix
        It returns true if every element is greater than or equal to the one before it.
     */
    static boolean isSortedAscending(int[] numbers) {
        boolean isSortedAscending = true;
        for(int i=0; i < numbers.length; i++) {
            if(i > 0) {
                if(!(numbers[i] >= numbers[i-1])) {
                    isSortedAscending = false;
                    break;
                }
            } else {
                continue;
            }
        }
        return isSortedAscending;
    }

    /*
        peNine
        It reverses the array it receives, so the caller's array changes and no new array is created
     */
    static void reverse(int[] numbers) {
        int middleIndex = (numbers.length % 2 == 0) ? numbers.length / 2 : (numbers.length - 1) / 2;
        for(int i=0; i < middleIndex; i++) {
            int startingIndex = i;
            int endingIndex = (numbers.length -1) - i;
            int startingValue = numbers[startingIndex];
            int endingValue = numbers[endingIndex];
            numbers[startingIndex] = endingValue;
            numbers[endingIndex] = startingValue;
        }
    }
}
