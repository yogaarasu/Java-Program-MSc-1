class rect {
    double width;
    double height;

static void print(Object x)
{
    System.out.println(x);
}

rect()
{
    print("Constracting Rectangle Using default Constractor");
    width = 10;
    height = 10;
}
rect(double w,double h){
    print("Constracting Rectangle Using parametarized Constractor");
    width = w;
    height = h;
}
void Area(){
    double result = width * height;
    print("Area of "+ result);
    
}
}
class rectangle{
    public static void main(String args[]){
        rect R1 = new rect();
        rect R2 = new rect(20,30);
        R1.Area();
        R2.Area();
    }
}