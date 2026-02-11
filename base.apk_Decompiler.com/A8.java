package com.google.android.gms.internal.ads;

import android.graphics.drawable.AnimationDrawable;
import android.widget.RelativeLayout;

public final class A8 extends RelativeLayout {

    /* renamed from: s  reason: collision with root package name */
    public static final float[] f8731s = {5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f};

    /* renamed from: r  reason: collision with root package name */
    public AnimationDrawable f8732r;

    public final void onAttachedToWindow() {
        AnimationDrawable animationDrawable = this.f8732r;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        super.onAttachedToWindow();
    }
}
