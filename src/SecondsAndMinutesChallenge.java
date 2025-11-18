public class SecondsAndMinutesChallenge {
    public static void main(String[] args) {

        System.out.println(getDurationString(239048203));
        System.out.println(getDurationString(0, 2342));

    }

    public static String getDurationString(int seconds) {

        if (seconds < 0) {
            return "Please enter a valid number";
        }

        int hours = seconds / 3600;
        seconds -= hours * 3600;
        int minutes = seconds / 60;
        seconds -= minutes * 60;

        return hours + "h " + minutes + "m " + seconds + "s";
    }

    public static String getDurationString(int minutes, int seconds) {

        seconds += minutes * 60;

        if (seconds < 0) {
            return "Please enter a valid number";
        }

        int hours = seconds / 3600;
        seconds -= hours * 3600;
        minutes = seconds / 60;
        seconds -= minutes * 60;

        return hours + "h " + minutes + "m " + seconds + "s";
    }
}
