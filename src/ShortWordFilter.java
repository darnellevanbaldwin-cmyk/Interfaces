public class ShortWordFilter implements Filter {
    public boolean accept(Object x) {
        if (x instanceof String)
        { String wordFilter = (String) x;
            return wordFilter.length() < 5;
        } return false;
    }
}