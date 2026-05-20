package OOP;

class inheritedClass {
//    public inheritedClass(){
//
//    }
    public double func(double x){
        return Math.cos(x);
    }
}

class inheritedClass1 extends inheritedClass{
    public double func(double x){
        return Math.sin(x);
    }
    public double toDegree(double x){
        return Math.toDegrees(x);
    }
}
