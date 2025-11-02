package studentSystem;

public class GradStudent extends Student {

    public GradStudent(String kkuId, String name, int numCourses) {

        super(kkuId, name, numCourses);

    }

    

    @Override

    public double getPassingMark() {

        return 80.0;

    }

}


