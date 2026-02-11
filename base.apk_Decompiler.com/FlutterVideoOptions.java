package io.flutter.plugins.googlemobileads;

import C3.b;
import F1.z;

class FlutterVideoOptions {
    final Boolean clickToExpandRequested;
    final Boolean customControlsRequested;
    final Boolean startMuted;

    public FlutterVideoOptions(Boolean bool, Boolean bool2, Boolean bool3) {
        this.clickToExpandRequested = bool;
        this.customControlsRequested = bool2;
        this.startMuted = bool3;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, C3.b] */
    public z asVideoOptions() {
        ? obj = new Object();
        obj.f1667a = true;
        obj.f1668b = false;
        obj.f1669c = false;
        Boolean bool = this.clickToExpandRequested;
        if (bool != null) {
            obj.f1669c = bool.booleanValue();
        }
        Boolean bool2 = this.customControlsRequested;
        if (bool2 != null) {
            obj.f1668b = bool2.booleanValue();
        }
        Boolean bool3 = this.startMuted;
        if (bool3 != null) {
            obj.f1667a = bool3.booleanValue();
        }
        return new z((b) obj);
    }
}
