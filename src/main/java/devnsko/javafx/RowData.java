package devnsko.javafx;

import java.util.ArrayList;

public class RowData extends RowDataAbstract {

    public RowData(ArrayList<SignalEnum> signalLocations, ArrayList<String> signalValues, double timeline) {
        super(signalLocations, signalValues, timeline);
    }

    public RowData(long id) {
        super(id);
    }

    public void addData(SignalEnum signal, String value) {
        this.signalLocations.add(signal);
        this.signalValues.add(value);
    }

    @Override
    public String toString() {
        return "RowData{" +
                "signalLocations=" + signalLocations +
                ", signalValues=" + signalValues +
                ", timeline=" + timeline +
                '}';
    }

}
