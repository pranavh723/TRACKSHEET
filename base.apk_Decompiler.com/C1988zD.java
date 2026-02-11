package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.zD  reason: case insensitive filesystem */
public final class C1988zD {

    /* renamed from: a  reason: collision with root package name */
    public final long f17995a;

    /* renamed from: b  reason: collision with root package name */
    public final long f17996b;

    /* renamed from: c  reason: collision with root package name */
    public long f17997c = -9223372036854775807L;

    /* renamed from: d  reason: collision with root package name */
    public long f17998d = -9223372036854775807L;

    /* renamed from: e  reason: collision with root package name */
    public long f17999e = -9223372036854775807L;

    /* renamed from: f  reason: collision with root package name */
    public long f18000f = -9223372036854775807L;

    /* renamed from: g  reason: collision with root package name */
    public long f18001g = -9223372036854775807L;

    /* renamed from: h  reason: collision with root package name */
    public long f18002h = -9223372036854775807L;

    /* renamed from: i  reason: collision with root package name */
    public float f18003i = 1.0f;
    public long j = -9223372036854775807L;

    /* renamed from: k  reason: collision with root package name */
    public long f18004k = -9223372036854775807L;

    /* renamed from: l  reason: collision with root package name */
    public long f18005l = -9223372036854775807L;

    public /* synthetic */ C1988zD(long j5, long j6) {
        this.f17995a = j5;
        this.f17996b = j6;
    }

    public final void a() {
        long j5;
        long j6 = this.f17997c;
        if (j6 != -9223372036854775807L) {
            j5 = this.f17998d;
            if (j5 == -9223372036854775807L) {
                long j7 = this.f18000f;
                if (j7 != -9223372036854775807L && j6 < j7) {
                    j6 = j7;
                }
                j5 = this.f18001g;
                if (j5 == -9223372036854775807L || j6 <= j5) {
                    j5 = j6;
                }
            }
        } else {
            j5 = -9223372036854775807L;
        }
        if (this.f17999e != j5) {
            this.f17999e = j5;
            this.f18002h = j5;
            this.f18004k = -9223372036854775807L;
            this.f18005l = -9223372036854775807L;
            this.j = -9223372036854775807L;
        }
    }
}
