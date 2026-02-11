package io.flutter.plugin.view;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import io.flutter.embedding.engine.systemchannels.SensitiveContentChannel;
import n.C2477s;

public class SensitiveContentPlugin implements SensitiveContentChannel.SensitiveContentMethodHandler {
    private Activity mFlutterActivity;
    private final int mFlutterViewId;
    private final SensitiveContentChannel mSensitiveContentChannel;

    public SensitiveContentPlugin(int i6, Activity activity, SensitiveContentChannel sensitiveContentChannel) {
        this.mFlutterActivity = activity;
        this.mFlutterViewId = i6;
        this.mSensitiveContentChannel = sensitiveContentChannel;
        sensitiveContentChannel.setSensitiveContentMethodHandler(this);
    }

    private String getFlutterViewNotFoundErrorReason() {
        return C2477s.g(new StringBuilder("FlutterView with ID "), this.mFlutterViewId, "not found");
    }

    private String getNotSupportedErrorReason() {
        return "isSupported() should be called before attempting to set content sensitivity as it is not supported on this device.";
    }

    public void destroy() {
        this.mSensitiveContentChannel.setSensitiveContentMethodHandler((SensitiveContentChannel.SensitiveContentMethodHandler) null);
        this.mFlutterActivity = null;
    }

    public int getContentSensitivity() {
        if (!isSupported()) {
            return 2;
        }
        View findViewById = this.mFlutterActivity.findViewById(this.mFlutterViewId);
        if (findViewById != null) {
            return findViewById.getContentSensitivity();
        }
        throw new IllegalArgumentException(getFlutterViewNotFoundErrorReason());
    }

    public boolean isSupported() {
        if (Build.VERSION.SDK_INT >= 35) {
            return true;
        }
        return false;
    }

    public void setContentSensitivity(int i6) {
        if (isSupported()) {
            View findViewById = this.mFlutterActivity.findViewById(this.mFlutterViewId);
            if (findViewById == null) {
                throw new IllegalArgumentException(getFlutterViewNotFoundErrorReason());
            } else if (findViewById.getContentSensitivity() != i6) {
                findViewById.setContentSensitivity(i6);
                findViewById.invalidate();
            }
        } else {
            throw new IllegalStateException(getNotSupportedErrorReason());
        }
    }
}
