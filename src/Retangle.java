public class Retangle {
    public Double width;
    public Double height;

    public Double Area() {
        return (width*height);
    }

    public Double Perimeter(){
        return (2 * (width + height));
    }

    public Double Diagonal() {
        return Math.sqrt(Math.pow(width,2) + Math.pow(height, 2));
    }

}
