package devnsko.javafx;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

public abstract class RowDataAbstract {
    public ArrayList<SignalEnum> signalLocations;
    public ArrayList<String> signalValues;
    public double timeline;

    public RowDataAbstract(ArrayList<SignalEnum> signalLocations, ArrayList<String> signalValues, double timeline) {
        this.signalLocations = signalLocations;
        this.signalValues = signalValues;
        this.timeline = timeline;
    }

    public RowDataAbstract(long id) {
        this.signalLocations = new ArrayList<>();
        this.signalValues = new ArrayList<>();
        this.timeline = id;
    }

    public SignalEnum[] getSignalLocations() {
        return signalLocations.toArray(new SignalEnum[0]);
    }

    public String[] getSignalValues() {
        return signalValues.toArray(new String[0]);
    }

    public double getTimeline() {
        return timeline;
    }

    public void setSignalLocations(SignalEnum[] signalLocations) {
        this.signalLocations = new ArrayList<>(Arrays.asList(signalLocations));
    }

    public void setSignalValues(String[] signalValues) {
        this.signalValues = new ArrayList<>(Arrays.asList(signalValues));
    }

    public void setTimeline(double timeline) {
        this.timeline = timeline;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RowData{");
        sb.append("signalLocations=[");
        for (SignalEnum location : signalLocations) {
            sb.append(location.name()).append(", ");
        }
        sb.setLength(sb.length() - 2); // Remove last comma and space
        sb.append("], signalValues=[");
        for (String value : signalValues) {
            sb.append(value).append(", ");
        }
        sb.setLength(sb.length() - 2); // Remove last comma and space
        sb.append("], timeline=").append(timeline);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RowDataAbstract)) return false;

        RowDataAbstract rowData = (RowDataAbstract) o;

        if (Double.compare(rowData.timeline, timeline) != 0) return false;
        if (!Objects.equals(signalLocations, rowData.signalLocations)) return false;
        return Objects.equals(signalValues, rowData.signalValues);
    }

    @Override
    public int hashCode() {
        int result;
        long temp;
        result = Objects.hash(signalLocations);
        result = 31 * result + Objects.hash(signalValues);
        temp = Double.doubleToLongBits(timeline);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        return result;
    }
}
