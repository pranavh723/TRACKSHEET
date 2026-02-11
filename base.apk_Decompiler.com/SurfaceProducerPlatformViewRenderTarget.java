package io.flutter.plugin.platform;

import android.view.Surface;
import io.flutter.view.TextureRegistry;

public class SurfaceProducerPlatformViewRenderTarget implements PlatformViewRenderTarget {
    private static final String TAG = "SurfaceProducerRenderTarget";
    private TextureRegistry.SurfaceProducer producer;

    public SurfaceProducerPlatformViewRenderTarget(TextureRegistry.SurfaceProducer surfaceProducer) {
        this.producer = surfaceProducer;
    }

    public int getHeight() {
        return this.producer.getHeight();
    }

    public long getId() {
        return this.producer.id();
    }

    public Surface getSurface() {
        return this.producer.getSurface();
    }

    public int getWidth() {
        return this.producer.getWidth();
    }

    public boolean isReleased() {
        if (this.producer == null) {
            return true;
        }
        return false;
    }

    public void release() {
        this.producer.release();
        this.producer = null;
    }

    public void resize(int i6, int i7) {
        this.producer.setSize(i6, i7);
    }

    public void scheduleFrame() {
        this.producer.scheduleFrame();
    }
}
