package io.flutter.plugins.googlemobileads;

import android.view.View;
import io.flutter.plugin.platform.PlatformView;

class FlutterPlatformView implements PlatformView {
    private View view;

    public FlutterPlatformView(View view2) {
        this.view = view2;
    }

    public void dispose() {
        this.view = null;
    }

    public View getView() {
        return this.view;
    }
}
