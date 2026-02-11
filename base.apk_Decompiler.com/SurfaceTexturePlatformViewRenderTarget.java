package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import io.flutter.view.TextureRegistry;

public class SurfaceTexturePlatformViewRenderTarget implements PlatformViewRenderTarget {
    private static final String TAG = "SurfaceTexturePlatformViewRenderTarget";
    private int bufferHeight = 0;
    private int bufferWidth = 0;
    /* access modifiers changed from: private */
    public boolean shouldRecreateSurfaceForLowMemory = false;
    private Surface surface;
    private SurfaceTexture surfaceTexture;
    private final TextureRegistry.SurfaceTextureEntry surfaceTextureEntry;
    private final TextureRegistry.OnTrimMemoryListener trimMemoryListener;

    public SurfaceTexturePlatformViewRenderTarget(TextureRegistry.SurfaceTextureEntry surfaceTextureEntry2) {
        AnonymousClass1 r02 = new TextureRegistry.OnTrimMemoryListener() {
            public void onTrimMemory(int i6) {
                if (i6 == 80 && Build.VERSION.SDK_INT >= 29) {
                    boolean unused = SurfaceTexturePlatformViewRenderTarget.this.shouldRecreateSurfaceForLowMemory = true;
                }
            }
        };
        this.trimMemoryListener = r02;
        this.surfaceTextureEntry = surfaceTextureEntry2;
        this.surfaceTexture = surfaceTextureEntry2.surfaceTexture();
        surfaceTextureEntry2.setOnTrimMemoryListener(r02);
    }

    private void recreateSurfaceIfNeeded() {
        Surface surface2 = this.surface;
        if (surface2 == null || this.shouldRecreateSurfaceForLowMemory) {
            if (surface2 != null) {
                surface2.release();
                this.surface = null;
            }
            this.surface = createSurface();
            this.shouldRecreateSurfaceForLowMemory = false;
        }
    }

    public Surface createSurface() {
        return new Surface(this.surfaceTexture);
    }

    public int getHeight() {
        return this.bufferHeight;
    }

    public long getId() {
        return this.surfaceTextureEntry.id();
    }

    public Surface getSurface() {
        recreateSurfaceIfNeeded();
        SurfaceTexture surfaceTexture2 = this.surfaceTexture;
        if (surfaceTexture2 == null || surfaceTexture2.isReleased()) {
            return null;
        }
        return this.surface;
    }

    public int getWidth() {
        return this.bufferWidth;
    }

    public boolean isReleased() {
        if (this.surfaceTexture == null) {
            return true;
        }
        return false;
    }

    public void release() {
        this.surfaceTexture = null;
        Surface surface2 = this.surface;
        if (surface2 != null) {
            surface2.release();
            this.surface = null;
        }
    }

    public void resize(int i6, int i7) {
        this.bufferWidth = i6;
        this.bufferHeight = i7;
        SurfaceTexture surfaceTexture2 = this.surfaceTexture;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setDefaultBufferSize(i6, i7);
        }
    }
}
