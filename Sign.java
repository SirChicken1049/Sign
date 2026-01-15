public class Sign {
    String text;
    int width;
    public Sign(String text, int width){
        this.text = text;
        this.width = width;
    }
    public int numberOfLines(){
        return (int)(((double)text.length()/width) + 0.99999);
    }
    public String getLines(){
        if (numberOfLines() > 3) {
            return text.substring(0, width) + ";" + text.substring(width, 2 * width) + ";" + (text.substring(2 * width, 3 * width)) + ";" +(text.substring(3 * width));
        }
        if (numberOfLines() > 2) {
            return text.substring(0, width) + ";" + text.substring(width, 2 * width) + ";" + (text.substring(2 * width));
        }
        else if (numberOfLines() > 1) {
            return text.substring(0, width) + ";" + text.substring(width, 2 * width);
        } else if (text.equals(null)) {
            return "";

        }
        return text;
    }
}
