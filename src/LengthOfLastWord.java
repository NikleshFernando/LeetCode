public class LengthOfLastWord {

    public static void main(String[] args){

        int length  = LengthOfLastWordSol("Hello Hutto");

        System.out.println("Length of Last word is "+ length);

    }

    public static int LengthOfLastWordSol(String s){

        String sentence = s.trim();

        String[] words = sentence.split("\\s+");

        if(words.length == 0){
            return 0;
        }

        int wordCount = words.length;

        char[] lastWord = words[wordCount-1].toCharArray();

        return lastWord.length;


    }
}
