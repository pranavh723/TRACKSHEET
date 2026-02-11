package io.flutter.plugins.googlemobileads;

public class FlutterAdValue {
    final String currencyCode;
    final int precisionType;
    final long valueMicros;

    public FlutterAdValue(int i6, String str, long j) {
        this.precisionType = i6;
        this.currencyCode = str;
        this.valueMicros = j;
    }
}
