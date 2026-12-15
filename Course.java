public class Course {
    public String courseCode;
    public int units;

    public Course(String courseCode, int units) {
        this.courseCode = courseCode;
        this.units = units;
    }
    
    public String getCourseCode() {
        return courseCode;
    }

    @Override
    public String toString() {
        return courseCode + " (" + units + " units)";
    }
}
