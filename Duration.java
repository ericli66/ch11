public class Duration {
    private int hours, minutes, seconds;

    public Duration(int h, int m, int s) {
        int total = h * 3600 + m * 60 + s;
        hours = total / 3600;
        minutes = (total % 3600) / 60;
        seconds = total % 60;
    }

    public Duration(int totalSeconds) {
        hours = totalSeconds / 3600;
        minutes = (totalSeconds % 3600) / 60;
        seconds = totalSeconds % 60;
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getTotalSeconds() {
        return hours * 3600 + minutes * 60 + seconds;
    }

    public Duration add(Duration other) {
        return new Duration(getTotalSeconds() + other.getTotalSeconds());
    }

    public void increment(int secs) {
        int total = getTotalSeconds() + secs;

        hours = total / 3600;
        minutes = (total % 3600) / 60;
        seconds = total % 60;
    }

    public boolean equals(Duration other) {
        return getTotalSeconds() == other.getTotalSeconds();
    }

    private static String twoDigits(int n) {
        if (n < 10) {
            return "0" + n;
        } else {
            return Integer.toString(n);
        }
    }

    public String toString() {
        return hours + ":" + twoDigits(minutes) + ":" + twoDigits(seconds);
    }
}
