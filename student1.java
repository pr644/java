public class student1 {
    String username;
    String password;
    int javaMarks;
    int dbmsMarks;
    int networkingMarks;
    int webMarks;

    public student1(String username, String password, int javaMarks, int dbmsMarks, int networkingMarks, int webMarks) {
        this.username = username;
        this.password = password;
        this.javaMarks = javaMarks;
        this.dbmsMarks = dbmsMarks;
        this.networkingMarks = networkingMarks;
        this.webMarks = webMarks;
    }

    public int getTotal() {
        return javaMarks + dbmsMarks + networkingMarks + webMarks;
    }

    public double getPercentage() {
        return getTotal() / 4.0;
    }

    public String getGrade(int marks) {
        if (marks >= 90)
            return "+A";
        if (marks >= 80)
            return "A";
        if (marks >= 70)
            return "B+";
        if (marks >= 60)
            return "B";
        if (marks >= 50)
            return "C";
        return "Fail";
    }

    public boolean isPass(int marks) {
        return marks >= 33;
    }
}
