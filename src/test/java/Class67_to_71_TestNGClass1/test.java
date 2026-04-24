package Class67_to_71_TestNGClass1;

public class test {



    public static Object[] getData(){
        Object a[] = {"Shyam",2,3};
        return a;
    }
    static void main() {
//        System.out.println(getData()); // memory location of array

        Object b[]= getData();
//        for(int c:b){
//            System.out.println(c);
        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]);

        }
    }
}
