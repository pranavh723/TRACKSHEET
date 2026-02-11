package io.flutter.plugin.platform;

import I4.a;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.Log;
import io.flutter.view.TextureRegistry;

public class ImageReaderPlatformViewRenderTarget implements PlatformViewRenderTarget {
    private static final int MAX_IMAGES = 4;
    private static final String TAG = "ImageReaderPlatformViewRenderTarget";
    private int bufferHeight = 0;
    private int bufferWidth = 0;
    private final Handler onImageAvailableHandler = new Handler();
    private final ImageReader.OnImageAvailableListener onImageAvailableListener = new ImageReader.OnImageAvailableListener() {
        public void onImageAvailable(ImageReader imageReader) {
            Image image;
            try {
                image = imageReader.acquireLatestImage();
            } catch (IllegalStateException e4) {
                Log.e(ImageReaderPlatformViewRenderTarget.TAG, "onImageAvailable acquireLatestImage failed: " + e4);
                image = null;
            }
            if (image != null) {
                ImageReaderPlatformViewRenderTarget.this.textureEntry.pushImage(image);
            }
        }
    };
    private ImageReader reader;
    /* access modifiers changed from: private */
    public TextureRegistry.ImageTextureEntry textureEntry;

    public ImageReaderPlatformViewRenderTarget(TextureRegistry.ImageTextureEntry imageTextureEntry) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.textureEntry = imageTextureEntry;
            return;
        }
        throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
    }

    private void closeReader() {
        if (this.reader != null) {
            this.textureEntry.pushImage((Image) null);
            this.reader.close();
            this.reader = null;
        }
    }

    public ImageReader createImageReader() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            return createImageReader33();
        }
        if (i6 >= 29) {
            return createImageReader29();
        }
        throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
    }

    public ImageReader createImageReader29() {
        ImageReader c2 = ImageReader.newInstance(this.bufferWidth, this.bufferHeight, 34, 4, 256);
        c2.setOnImageAvailableListener(this.onImageAvailableListener, this.onImageAvailableHandler);
        return c2;
    }

    public ImageReader createImageReader33() {
        a.q();
        ImageReader.Builder h6 = a.h(this.bufferWidth, this.bufferHeight);
        h6.setMaxImages(4);
        h6.setImageFormat(34);
        h6.setUsage(256);
        ImageReader i6 = h6.build();
        i6.setOnImageAvailableListener(this.onImageAvailableListener, this.onImageAvailableHandler);
        return i6;
    }

    public int getHeight() {
        return this.bufferHeight;
    }

    public long getId() {
        return this.textureEntry.id();
    }

    public Surface getSurface() {
        return this.reader.getSurface();
    }

    public int getWidth() {
        return this.bufferWidth;
    }

    public boolean isReleased() {
        if (this.textureEntry == null) {
            return true;
        }
        return false;
    }

    public void release() {
        closeReader();
        this.textureEntry = null;
    }

    public void resize(int i6, int i7) {
        if (this.reader == null || this.bufferWidth != i6 || this.bufferHeight != i7) {
            closeReader();
            this.bufferWidth = i6;
            this.bufferHeight = i7;
            this.reader = createImageReader();
        }
    }
}
