package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;

public final class MD implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ PD f10801r;

    public /* synthetic */ MD(PD pd) {
        this.f10801r = pd;
    }

    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i6, int i7) {
        Surface surface = new Surface(surfaceTexture);
        PD pd = this.f10801r;
        pd.y1(surface);
        pd.f11337b0 = surface;
        pd.w1(i6, i7);
    }

    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        PD pd = this.f10801r;
        pd.y1((Surface) null);
        pd.w1(0, 0);
        return true;
    }

    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i6, int i7) {
        this.f10801r.w1(i6, i7);
    }

    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i6, int i7, int i8) {
        this.f10801r.w1(i7, i8);
    }

    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f10801r.w1(0, 0);
    }
}
