package studentSystem;

	public abstract class Student {

	    protected String kkuId;

	    protected String name;

	    protected int numCourses;

	    protected double[] marks;

	    

	    public Student(String kkuId, String name, int numCourses) {

	        this.kkuId = kkuId;

	        this.name = name;

	        this.numCourses = numCourses;

	        this.marks = new double[numCourses];

	    }

	    

	    public abstract double getPassingMark();

	    

	    public String getKkuId() { return kkuId; }

	    public String getName() { return name; }

	    public int getNumCourses() { return numCourses; }

	    public double[] getMarks() { return marks; }

	    public void setMarks(double[] marks) { this.marks = marks; }

	    

	    public double calculateAverage() {

	        if (marks.length == 0) return 0;

	        double sum = 0;

	        for (double mark : marks) sum += mark;

	        return sum / marks.length;

	    }

	    

	    public double findMaxMark() {

	        if (marks.length == 0) return 0;

	        double max = marks[0];

	        for (double mark : marks) if (mark > max) max = mark;

	        return max;

	    }

	    

	    public double findMinMark() {

	        if (marks.length == 0) return 0;

	        double min = marks[0];

	        for (double mark : marks) if (mark < min) min = mark;

	        return min;

	    }

	    

	    public boolean isPass() {

	        return calculateAverage() >= getPassingMark();

	    }

	}

