class sura {
    public void ajay(int a,int b){
        System.out.println(a+b);
    }
}
 class Innersura {
    public void reddy(int a,int b,int c){
        System.out.println(a+b-c);
    }
}
class InnerInnersura {
    public void vijay(){
        System.out.println("surya");
    }
    public static void main(String[] args) {
        sura obj=new sura();
        Innersura objj=new Innersura();
        InnerInnersura objjj=new InnerInnersura();
        obj.ajay();
        objj.reddy();
        objjj.vijay();

    }
}