package org.example;
class PositiveCounter {

    public static int countPositive(int[] numbers) {
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] numbers = {5, -2, 0};

        int result = countPositive(numbers);

        System.out.println("So luong so nguyen duong: " + result);
    }
}
