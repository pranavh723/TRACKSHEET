package io.flutter.embedding.android;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.Window;
import android.view.WindowInsets;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.util.ViewUtils;
import java.util.Collections;
import java.util.List;

public class FlutterViewDelegate {
    public List<Rect> getCaptionBarInsets(Context context) {
        WindowInsets windowInsets = getWindowInsets(context);
        if (windowInsets == null) {
            return Collections.EMPTY_LIST;
        }
        return windowInsets.getBoundingRects(WindowInsets.Type.captionBar());
    }

    public WindowInsets getWindowInsets(Context context) {
        Window window;
        Activity activity = ViewUtils.getActivity(context);
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView().getRootWindowInsets();
    }

    public void growViewportMetricsToCaptionBar(Context context, FlutterRenderer.ViewportMetrics viewportMetrics) {
        List<Rect> captionBarInsets = getCaptionBarInsets(context);
        int i6 = viewportMetrics.viewPaddingTop;
        for (Rect rect : captionBarInsets) {
            i6 = Math.max(i6, rect.bottom);
        }
        viewportMetrics.viewPaddingTop = i6;
    }
}
