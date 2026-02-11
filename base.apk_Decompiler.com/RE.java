package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

public final class RE {

    /* renamed from: a  reason: collision with root package name */
    public final C1451n3 f11623a;

    /* renamed from: b  reason: collision with root package name */
    public int f11624b;

    /* renamed from: c  reason: collision with root package name */
    public long f11625c;

    /* renamed from: d  reason: collision with root package name */
    public long f11626d;

    /* renamed from: e  reason: collision with root package name */
    public long f11627e;

    /* renamed from: f  reason: collision with root package name */
    public long f11628f;

    public RE(AudioTrack audioTrack) {
        this.f11623a = new C1451n3(audioTrack);
        a(0);
    }

    public final void a(int i6) {
        this.f11624b = i6;
        long j = 10000;
        if (i6 == 0) {
            this.f11627e = 0;
            this.f11628f = -1;
            this.f11625c = System.nanoTime() / 1000;
        } else if (i6 == 1) {
            this.f11626d = 10000;
            return;
        } else if (i6 == 2 || i6 == 3) {
            j = 10000000;
        } else {
            j = 500000;
        }
        this.f11626d = j;
    }
}
