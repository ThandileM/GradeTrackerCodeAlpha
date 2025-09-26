import java.util.ArrayList;


public class Student {
    public int getId;
    private String name;
    private int id;
    private ArrayList<Double>grades;

    public Student(String name, int id){
        this.name = name;
        this.id = id;
        this.grades = new ArrayList<>();
    }
    public void addGrade(double grade) {
        grades.add(grade);
    }
    double calculateAverage(){
        if (grades.isEmpty())
            return 0;
        double sum = 0;
        for (double grade : grades){
            sum += grade;
        }
        return sum / grades.size();
    }
    public double getHighestGrade(){
        if (grades.isEmpty())
            return 0;
        double highest = grades.get(0);
        for (double grade : grades){
            if (grade > highest){
                highest = grade;
            }
        }
        return highest;
    }
    public double getLowestGrade(){
        if (grades.isEmpty())
            return 0;
        double lowest = grades.get(0);
        for (double grade : grades){
            if (grade < lowest){
                lowest = grade;
            }
        }
        return lowest;
    }
    public int getId(){
        return id;
    }
    public ArrayList<Double> getGrades(){
        return grades;
    }
    public String getGradeSummary() {
        if (grades.isEmpty()) {
            return String.format("ID: %d | Name: %-15s | No grades available.", id, name);
        }
        StringBuilder gradeList = new StringBuilder();
        for (int i = 0; i< grades.size(); i++){
            gradeList.append(String.format("%.0f", grades.get(i)));
            if(i < grades.size() -1){
                gradeList.append(", ");
            }
        }

        return String.format(
                "ID: " + id +
                "| Name: " + name +
                "|Avg: " + String.format("%.2f", calculateAverage()) +
                "|Highest: " + String.format("%.2f", getHighestGrade()) +
                "|Lowest: " + String.format("%.2f", getLowestGrade()) +
                "|Grades: " + gradeList);

    }
}
