class SqueakyClean {
    static String clean(String identifier) {
        char[] asArray = identifier.toCharArray();
        StringBuilder builder = new StringBuilder();
        boolean capitalizeNext = false;
        
        for (char ch: asArray){
            if (Character.isWhitespace(ch)) ch = '_';
            if (ch == '-') {
                capitalizeNext = true;
                continue;
            }
            if (capitalizeNext == true) {
                ch = Character.toUpperCase(ch);
                capitalizeNext = false;
            }
            if (ch == '4') ch = 'a';
            if (ch == '3') ch = 'e';
            if (ch == '0') ch = 'o';
            if (ch == '1') ch = 'l';
            if (ch == '7') ch = 't';

            if ( Character.isWhitespace(ch) ||
                 Character.isLetter(ch) ||
                 Character.isDigit(ch) || 
                 ch == '_'
               ) builder.append(ch);    
        }
        return builder.toString();
    }
}
