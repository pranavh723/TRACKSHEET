package io.flutter.plugins.googlemobileads;

import android.os.Bundle;
import android.util.Pair;
import java.util.Map;
import java.util.Objects;

public abstract class FlutterMediationExtras {
    Map<String, Object> extras;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlutterMediationExtras)) {
            return false;
        }
        return Objects.equals(this.extras, ((FlutterMediationExtras) obj).extras);
    }

    public abstract Pair<Class<Object>, Bundle> getMediationExtras();

    public int hashCode() {
        return Objects.hash(new Object[]{this.extras});
    }

    public void setMediationExtras(Map<String, Object> map) {
        this.extras = map;
    }
}
