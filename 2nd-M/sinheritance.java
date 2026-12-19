class Student{
    int rollno;
    int m1,m2,m3,m4,m5;
    float p;
    int total;

    void getdata(int rollno,int m1,int m2,int m3,int m4,int m5){
        this.rollno = rollno;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
        this.m4 = m4;
        this.m5 = m5;

        total = m1+m2+m3+m4+m5;

        p = total / 5;
    }
}
    class Result extends Student {
        char g;

        void grade(){
            if(p>=80)
                g = 'O';
            else if(p>=70 && p<80)
                g = 'A';
            else if(p>=60 && p<70)
                g = 'B';
            else
                g = 'F';
        }

        void display(){
            System.out.println("Grade ="+g);
        }
    }
    class sinheritance{
        public static void main(String args[]){
            Result R1 = new Result();
            R1.getdata(101, 10, 10, 10, 10, 10);
            R1.grade();
            R1.display();
        }
    }
