package io.flutter.plugins.googlemobileads.nativetemplates;

import android.util.Log;
import io.flutter.plugins.googlemobileads.R;

public enum FlutterNativeTemplateType {
    SMALL(R.layout.small_template_view_layout),
    MEDIUM(R.layout.medium_template_view_layout);
    
    private final int resourceId;

    private FlutterNativeTemplateType(int i6) {
        this.resourceId = i6;
    }

    public static FlutterNativeTemplateType fromIntValue(int i6) {
        if (i6 >= 0 && i6 < values().length) {
            return values()[i6];
        }
        Log.w("NativeTemplateType", "Invalid template type index: " + i6);
        return MEDIUM;
    }

    public int resourceId() {
        return this.resourceId;
    }
}
