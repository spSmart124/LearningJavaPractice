package io.sri.learning;

public class MyString {
    public static void main(String[] args) {
        // Check if a given string is palindrome
        String str = "Madam";
        System.out.println("String: [" + str + "] is a palindrome is: [" + isPalindrome(str) + "]");

        // Reverse a string
        String inputStr = "Sribatsa";
        System.out.println("Reverse of string: [" +inputStr + "] is: [" + reverseString(inputStr) + "]");

        // Convert number to word
        long num = 579135115;
        System.out.println("Number: [" + num + "] in words is: [" + convertNumToWord(num) + "]");
    }

    // Check if a given string is palindrome
    public static boolean isPalindrome(String str) {
        int l = 0;
        int r = str.length() - 1;
        while (l < r) {
            if (str.charAt(l) != str.charAt(r)) return false; else {
                l++;
                r--;
            }
        }

        return true;
    }

    // Reverse a string
    public static String reverseString(String str) {
        int l = 0;
        int r = str.length() - 1;
        char[] charArray = str.toCharArray();
        while (l < r) {
            char temp = charArray[l];
            charArray[l] = charArray[r];
            charArray[r] = temp;
            l++;
            r--;
        }

        return String.valueOf(charArray);
    }

    //Convert number to word
    public static String convertNumToWord(long num) {
        int wordNum;
        String numWord = "";
        int counter = 0;

        for (NumToWordMapper numToWordMapper: NumToWord.NUM_TO_WORD_MAP) {
            wordNum = (int) ((num / numToWordMapper.multiplier) % numToWordMapper.nextMultiplier);
            if (wordNum != 0) {
                if (counter == 0) numWord += getPartNumWord(wordNum, numToWordMapper.wordOfMultiplier);
                else numWord += " " + getPartNumWord(wordNum, numToWordMapper.wordOfMultiplier);
            }

            counter = 1;
        }

        return numWord;
    }

    private static String getPartNumWord(int wordNum, String wordOfMultiplier) {
        String partNumWord = "";
        String oneNumWord = wordNum < 20 ? NumToWord.ONE_NUM_WORD_HASH[wordNum]: NumToWord.ONE_NUM_WORD_HASH[wordNum % 10];
        String tenNumWord = NumToWord.TEN_NUM_WORD_HASH[wordNum / 10];

        if (!tenNumWord.isEmpty()) {
            partNumWord = tenNumWord;
            if (!oneNumWord.isEmpty()) partNumWord += " " + oneNumWord;
        } else if (!oneNumWord.isEmpty()) partNumWord = oneNumWord;

        if (!wordOfMultiplier.isEmpty()) partNumWord += " " + wordOfMultiplier;

        return partNumWord;
    }

    static class NumToWordMapper {
        private final int multiplier;
        private final int nextMultiplier;
        private final String wordOfMultiplier;

        public NumToWordMapper(int multiplier, int nextMultiplier, String wordOfMultiplier) {
            this.multiplier = multiplier;
            this.nextMultiplier = nextMultiplier;
            this.wordOfMultiplier = wordOfMultiplier;
        }

        public int getMultiplier() {
            return this.multiplier;
        }

        public int getNextMultiplier() {
            return nextMultiplier;
        }

        public String getWordOfMultiplier() {
            return wordOfMultiplier;
        }
    }

    class NumToWord {
        public static final String[] ONE_NUM_WORD_HASH = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
        public static final String[] TEN_NUM_WORD_HASH = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};

        private static final NumToWordMapper BELOW_HUNDRED_NUM_WORD = new NumToWordMapper(1, 100, "");
        private static final NumToWordMapper HUNDRED_NUM_WORD = new NumToWordMapper(100, 10, "hundred");
        private static final NumToWordMapper THOUSAND_NUM_WORD = new NumToWordMapper(1000, 100, "thousand");
        private static final NumToWordMapper LAKH_NUM_WORD = new NumToWordMapper(100000, 100, "lakh");
        private static final NumToWordMapper CRORE_NUM_WORD = new NumToWordMapper(10000000, 100, "crore");

        public static final NumToWordMapper[] NUM_TO_WORD_MAP = {CRORE_NUM_WORD, LAKH_NUM_WORD, THOUSAND_NUM_WORD, HUNDRED_NUM_WORD, BELOW_HUNDRED_NUM_WORD};

    }
}
