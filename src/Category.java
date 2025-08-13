public class Category {
    private double weight;
    private double possiblePoints;
    private double earnedPoints;
    private double grade;
    
    public Category(double weight, double possiblePoints, double earnedPoints) {
        setWeight(weight);
        setPossiblePoints(possiblePoints);
        setEarnedPoints(earnedPoints);
        updateGrade();
    }

    public Category(double weight) {
        setWeight(weight);
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight < 100) {
            this.weight = weight / 100.0;
        }
    }

    public double getPossiblePoints() {
        return possiblePoints;
    }

    public void setPossiblePoints(double possiblePoints) {
        this.possiblePoints = possiblePoints;
        updateGrade();
    }

    public double getEarnedPoints() {
        return earnedPoints;
    }

    public void setEarnedPoints(double earnedPoints) {
        // Error checking, earned points cannot exceed maximum possible points
        if (getPossiblePoints() >= earnedPoints) {
            this.earnedPoints = earnedPoints;
            updateGrade();
        }
    }

    public double getGrade() {
        return grade;
    }

    private void updateGrade() {
        if (possiblePoints != 0) {
            this.grade = earnedPoints / possiblePoints;
        } else {
            this.grade = 0;
        }
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String toString() {
        return String.format("Weight:\t%.1f%c\tGrade:\t%.1f", getWeight() * 100.0, '%', getGrade() * 100.0);
    }
}