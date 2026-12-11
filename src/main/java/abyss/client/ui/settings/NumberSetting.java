package abyss.client.ui.settings;

public class NumberSetting extends Setting {
    public double value, min, max, increment;

    public NumberSetting(String name, double value, double min, double max, double increment) {
        super(name, true);
        this.value = value;
        this.min = min;
        this.max = max;
        this.increment = increment;
    }
}
