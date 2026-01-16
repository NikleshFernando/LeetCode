public class RomanToInteger {

        public void romanToInt(String s) {

            String input = s.toUpperCase();

            char[] romanNumArray = input.toCharArray();
            int[] intNumArray = new int[romanNumArray.length];

            int results = 0;

            
            for(int i = 0;i <= romanNumArray.length -1 ; i++){
                switch (romanNumArray[i]){
                    case 'I':
                        intNumArray[i] = 1;
                        break;

                    case 'V':
                        intNumArray[i] = 5;
                        break;

                    case 'X':
                        intNumArray[i] = 10;
                        break;

                    case 'L':
                        intNumArray[i] = 50;
                        break;

                    case 'C':
                        intNumArray[i] = 100;
                        break;

                    case 'D':
                        intNumArray[i] = 500;
                        break;

                    case 'M':
                        intNumArray[i] = 1000;
                        break;

                }
            }
            for(int i = 0; i + 1 < intNumArray.length;i++){
                if(intNumArray[i] < intNumArray[i + 1]){
                    results -= intNumArray[i];
                }else{
                    results += intNumArray[i];
                }
            }

            results += intNumArray[intNumArray.length - 1];

            System.out.println("This is integer number: "+results);


        }    
}

