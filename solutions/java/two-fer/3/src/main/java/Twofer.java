public class Twofer {
    public String twofer(String name) {
        // "One for you, one for me."
            String result = (name == null) ? ("One for you, one for me.") : ("One for " + name + ", one for me.");
            return result;
        }
    }

