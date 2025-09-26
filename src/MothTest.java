public class MothTest {
    public static void main(String[] args) {

        BlueButterfly butterfly=new BlueButterfly();
        Small_moth moth=new Small_moth();
        Butterfly mothAdapter=new MothAdapter(moth);

        testButterfly(mothAdapter);
    }
    static void testButterfly(Butterfly butterfly){
        butterfly.fly_during_day();
        butterfly.show_colors();
    }
}