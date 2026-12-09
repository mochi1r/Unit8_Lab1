public static String getGrade(int score) {
    if (score >= 90) {
        return "Exceeds";
    } else if (score >= 80) {
        return "Meets";
    } else {
        return "Does Not Meet";
    }
}