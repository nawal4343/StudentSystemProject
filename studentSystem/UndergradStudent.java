package studentSystem;

public class UndergradStudent extends Student {

    public UndergradStudent(String kkuId, String name, int numCourses) {

        super(kkuId, name, numCourses);

    }

    

    @Override

    public double getPassingMark() {

        return 60.0;

    }

}


