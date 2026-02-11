package io.flutter.embedding.android;

import android.os.Build;
import android.view.SurfaceHolder;
import io.flutter.Log;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

public class SurfaceHolderCallbackCompat implements SurfaceHolder.Callback2 {
    private static final String TAG = "SurfaceHolderCallbackCompat";
    final FlutterUiDisplayListener alphaCallback = new FlutterUiDisplayListener() {
        public void onFlutterUiDisplayed() {
            Log.v(SurfaceHolderCallbackCompat.TAG, "onFlutterUiDisplayed()");
            SurfaceHolderCallbackCompat.this.flutterSurfaceView.setAlpha(1.0f);
            if (SurfaceHolderCallbackCompat.this.flutterRenderer != null) {
                SurfaceHolderCallbackCompat.this.flutterRenderer.removeIsDisplayingFlutterUiListener(this);
            }
        }

        public void onFlutterUiNoLongerDisplayed() {
        }
    };
    /* access modifiers changed from: private */
    public FlutterRenderer flutterRenderer;
    /* access modifiers changed from: private */
    public final FlutterSurfaceView flutterSurfaceView;
    private final SurfaceHolder.Callback innerCallback;
    final FlutterRendererLifecycleCallback lifecycleCallback;
    private final boolean shouldSetAlpha;

    public interface FlutterRendererLifecycleCallback {
        void onAttachToRenderer(FlutterRenderer flutterRenderer);

        void onDetachFromRenderer();

        void onResume();
    }

    public class FlutterRendererLifecycleCallbackApi26AndUp implements FlutterRendererLifecycleCallback {
        public FlutterRendererLifecycleCallbackApi26AndUp() {
        }

        public void onAttachToRenderer(FlutterRenderer flutterRenderer) {
            FlutterRenderer unused = SurfaceHolderCallbackCompat.this.flutterRenderer = flutterRenderer;
        }

        public void onDetachFromRenderer() {
            FlutterRenderer unused = SurfaceHolderCallbackCompat.this.flutterRenderer = null;
        }

        public void onResume() {
        }
    }

    public class FlutterRendererLifecycleCallbackPreApi26 implements FlutterRendererLifecycleCallback {
        public FlutterRendererLifecycleCallbackPreApi26() {
        }

        public void onAttachToRenderer(FlutterRenderer flutterRenderer) {
            if (SurfaceHolderCallbackCompat.this.flutterRenderer != null) {
                SurfaceHolderCallbackCompat.this.flutterRenderer.removeIsDisplayingFlutterUiListener(SurfaceHolderCallbackCompat.this.alphaCallback);
            }
            FlutterRenderer unused = SurfaceHolderCallbackCompat.this.flutterRenderer = flutterRenderer;
        }

        public void onDetachFromRenderer() {
            SurfaceHolderCallbackCompat.this.flutterSurfaceView.setAlpha(0.0f);
            if (SurfaceHolderCallbackCompat.this.flutterRenderer != null) {
                SurfaceHolderCallbackCompat.this.flutterRenderer.removeIsDisplayingFlutterUiListener(SurfaceHolderCallbackCompat.this.alphaCallback);
            }
            FlutterRenderer unused = SurfaceHolderCallbackCompat.this.flutterRenderer = null;
        }

        public void onResume() {
            if (SurfaceHolderCallbackCompat.this.flutterRenderer != null) {
                SurfaceHolderCallbackCompat.this.flutterRenderer.addIsDisplayingFlutterUiListener(SurfaceHolderCallbackCompat.this.alphaCallback);
            }
        }
    }

    public SurfaceHolderCallbackCompat(SurfaceHolder.Callback callback, FlutterSurfaceView flutterSurfaceView2, FlutterRenderer flutterRenderer2) {
        boolean z3;
        FlutterRendererLifecycleCallback flutterRendererLifecycleCallback;
        if (Build.VERSION.SDK_INT < 26) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.shouldSetAlpha = z3;
        if (z3) {
            flutterRendererLifecycleCallback = new FlutterRendererLifecycleCallbackPreApi26();
        } else {
            flutterRendererLifecycleCallback = new FlutterRendererLifecycleCallbackApi26AndUp();
        }
        this.lifecycleCallback = flutterRendererLifecycleCallback;
        this.innerCallback = callback;
        this.flutterRenderer = flutterRenderer2;
        this.flutterSurfaceView = flutterSurfaceView2;
        Log.v(TAG, "SurfaceHolderCallbackCompat()");
        if (z3) {
            flutterSurfaceView2.setAlpha(0.0f);
        }
    }

    public void onAttachToRenderer(FlutterRenderer flutterRenderer2) {
        this.lifecycleCallback.onAttachToRenderer(flutterRenderer2);
    }

    public void onDetachFromRenderer() {
        this.lifecycleCallback.onDetachFromRenderer();
    }

    public void onResume() {
        this.lifecycleCallback.onResume();
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i6, int i7, int i8) {
        SurfaceHolder.Callback callback = this.innerCallback;
        if (callback != null) {
            callback.surfaceChanged(surfaceHolder, i6, i7, i8);
        }
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = this.innerCallback;
        if (callback != null) {
            callback.surfaceCreated(surfaceHolder);
        }
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = this.innerCallback;
        if (callback != null) {
            callback.surfaceDestroyed(surfaceHolder);
        }
    }

    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        Log.v(TAG, "SurfaceHolder.Callback2.surfaceRedrawNeeded()");
    }

    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, final Runnable runnable) {
        Log.v(TAG, "SurfaceHolder.Callback2.surfaceRedrawNeededAsync()");
        FlutterRenderer flutterRenderer2 = this.flutterRenderer;
        if (flutterRenderer2 != null) {
            flutterRenderer2.addIsDisplayingFlutterUiListener(new FlutterUiDisplayListener() {
                public void onFlutterUiDisplayed() {
                    runnable.run();
                    if (SurfaceHolderCallbackCompat.this.flutterRenderer != null) {
                        SurfaceHolderCallbackCompat.this.flutterRenderer.removeIsDisplayingFlutterUiListener(this);
                    }
                }

                public void onFlutterUiNoLongerDisplayed() {
                }
            });
        }
    }
}
