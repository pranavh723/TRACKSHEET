package io.flutter.plugins.googlemobileads;

import Z1.f;
import java.util.Objects;

class FlutterServerSideVerificationOptions {
    private final String customData;
    private final String userId;

    public FlutterServerSideVerificationOptions(String str, String str2) {
        this.userId = str;
        this.customData = str2;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [Z1.e, java.lang.Object] */
    public f asServerSideVerificationOptions() {
        ? obj = new Object();
        obj.f7115a = "";
        obj.f7116b = "";
        String str = this.userId;
        if (str != null) {
            obj.f7115a = str;
        }
        String str2 = this.customData;
        if (str2 != null) {
            obj.f7116b = str2;
        }
        return new f(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlutterServerSideVerificationOptions)) {
            return false;
        }
        FlutterServerSideVerificationOptions flutterServerSideVerificationOptions = (FlutterServerSideVerificationOptions) obj;
        if (!Objects.equals(flutterServerSideVerificationOptions.userId, this.userId) || !Objects.equals(flutterServerSideVerificationOptions.customData, this.customData)) {
            return false;
        }
        return true;
    }

    public String getCustomData() {
        return this.customData;
    }

    public String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.userId, this.customData});
    }
}
