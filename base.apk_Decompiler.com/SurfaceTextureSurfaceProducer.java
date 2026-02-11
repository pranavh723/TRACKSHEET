package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.view.TextureRegistry;

final class SurfaceTextureSurfaceProducer implements TextureRegistry.SurfaceProducer, TextureRegistry.GLTextureConsumer {
    private final FlutterJNI flutterJNI;
    private final Handler handler;
    private final long id;
    private boolean released;
    private int requestBufferWidth;
    private int requestedBufferHeight;
    private Surface surface;
    private final TextureRegistry.SurfaceTextureEntry texture;

    public SurfaceTextureSurfaceProducer(long j, Handler handler2, FlutterJNI flutterJNI2, TextureRegistry.SurfaceTextureEntry surfaceTextureEntry) {
        this.id = j;
        this.handler = handler2;
        this.flutterJNI = flutterJNI2;
        this.texture = surfaceTextureEntry;
    }

    public Surface createSurface(SurfaceTexture surfaceTexture) {
        return new Surface(surfaceTexture);
    }

    public void finalize() {
        try {
            if (!this.released) {
                release();
                this.handler.post(new FlutterRenderer.TextureFinalizerRunnable(this.id, this.flutterJNI));
                super.finalize();
            }
        } finally {
            super.finalize();
        }
    }

    public Surface getForcedNewSurface() {
        this.surface = null;
        return getSurface();
    }

    public int getHeight() {
        return this.requestedBufferHeight;
    }

    public Surface getSurface() {
        Surface surface2 = this.surface;
        if (surface2 == null || !surface2.isValid()) {
            this.surface = createSurface(this.texture.surfaceTexture());
        }
        return this.surface;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.texture.surfaceTexture();
    }

    public int getWidth() {
        return this.requestBufferWidth;
    }

    public boolean handlesCropAndRotation() {
        return true;
    }

    public long id() {
        return this.id;
    }

    public void release() {
        this.texture.release();
        this.surface.release();
        this.surface = null;
        this.released = true;
    }

    public void scheduleFrame() {
        this.flutterJNI.markTextureFrameAvailable(this.id);
    }

    public void setCallback(TextureRegistry.SurfaceProducer.Callback callback) {
    }

    public void setSize(int i6, int i7) {
        this.requestBufferWidth = i6;
        this.requestedBufferHeight = i7;
        getSurfaceTexture().setDefaultBufferSize(i6, i7);
    }
}
