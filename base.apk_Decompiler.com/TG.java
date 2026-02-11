package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class TG {

    /* renamed from: a  reason: collision with root package name */
    public int f11963a;

    /* renamed from: b  reason: collision with root package name */
    public int f11964b;

    /* renamed from: c  reason: collision with root package name */
    public int f11965c = 0;

    /* renamed from: d  reason: collision with root package name */
    public QG[] f11966d = new QG[100];

    public final synchronized void a(int i6) {
        int i7 = this.f11963a;
        this.f11963a = i6;
        if (i6 < i7) {
            b();
        }
    }

    public final synchronized void b() {
        int i6 = this.f11963a;
        int i7 = So.f11890a;
        int max = Math.max(0, ((i6 + 65535) / 65536) - this.f11964b);
        int i8 = this.f11965c;
        if (max < i8) {
            Arrays.fill(this.f11966d, max, i8, (Object) null);
            this.f11965c = max;
        }
    }
}
