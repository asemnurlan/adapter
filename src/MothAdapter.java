public class MothAdapter implements Butterfly{
    private Moth moth;
    public MothAdapter(Moth moth){
        this.moth=moth;
    }

    @Override
    public void fly_during_day() {
        System.out.println("Adapter: Received 'fly during day request. translating");
        for (int i=0;i<3;i++){
            moth.flutter_at_night();
        }
    }

    @Override
    public void show_colors() {
        moth.dark_colors();
    }
}
