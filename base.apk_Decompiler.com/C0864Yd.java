package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;

/* renamed from: com.google.android.gms.internal.ads.Yd  reason: case insensitive filesystem */
public final class C0864Yd implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final AudioManager f12884a;

    /* renamed from: b  reason: collision with root package name */
    public final C0787Nd f12885b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f12886c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f12887d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f12888e;

    /* renamed from: f  reason: collision with root package name */
    public float f12889f = 1.0f;

    public C0864Yd(Context context, C0787Nd nd) {
        this.f12884a = (AudioManager) context.getSystemService("audio");
        this.f12885b = nd;
    }

    public final void a() {
        boolean z3 = this.f12887d;
        C0787Nd nd = this.f12885b;
        boolean z6 = false;
        AudioManager audioManager = this.f12884a;
        if (!z3 || this.f12888e || this.f12889f <= 0.0f) {
            if (this.f12886c) {
                if (audioManager != null) {
                    if (audioManager.abandonAudioFocus(this) == 0) {
                        z6 = true;
                    }
                    this.f12886c = z6;
                }
                nd.n();
            }
        } else if (!this.f12886c) {
            if (audioManager != null) {
                if (audioManager.requestAudioFocus(this, 3, 2) == 1) {
                    z6 = true;
                }
                this.f12886c = z6;
            }
            nd.n();
        }
    }

    public final void onAudioFocusChange(int i6) {
        boolean z3;
        if (i6 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f12886c = z3;
        this.f12885b.n();
    }
}
