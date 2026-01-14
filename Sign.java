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
        if (width > 2) {
            return text.substring(0, width) + ";" + text.substring(width, 2 * width) + ";" + (text.substring(2 * width));
        }
        else if (width > 1) {
            return text.substring(0, width) + ";" + text.substring(width, 2 * width);
        }
        return text;
    }
}
