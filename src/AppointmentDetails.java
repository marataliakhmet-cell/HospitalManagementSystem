public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        if (isValid(date)) {
            this.date = date;
        } else {
            this.date = "Not assigned";
        }
        if (isValid(time)) {
            this.time = time;
        } else {
            this.time = "Not assigned";
        }
        if (isValid(room)) {
            this.room = room;
        } else {
            this.room = "Not assigned";
        }
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    private boolean isValid(String value) {
        return value != null && !value.isBlank();
    }
}
