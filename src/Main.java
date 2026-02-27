void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    Retangle retangle = new Retangle();
    IO.println("Enter rectangle width and heigth: ");
    retangle.width = sc.nextDouble();
    retangle.height = sc.nextDouble();

    IO.println("AREA = " + String.format("%.2f", retangle.Area()));
    IO.println("PERIMETE = " + String.format("%.2f", retangle.Perimeter()));
    IO.println("DIAGONAL = " + String.format("%.2f", retangle.Diagonal()));

}
