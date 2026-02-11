package com.google.android.gms.internal.ads;

public final class Ip implements M4 {

    /* renamed from: a  reason: collision with root package name */
    public final long f10360a;

    /* renamed from: b  reason: collision with root package name */
    public final long f10361b;

    /* renamed from: c  reason: collision with root package name */
    public final long f10362c;

    public Ip(long j, long j5, long j6) {
        this.f10360a = j;
        this.f10361b = j5;
        this.f10362c = j6;
    }

    public final /* synthetic */ void a(C1014d4 d4Var) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ip)) {
            return false;
        }
        Ip ip = (Ip) obj;
        if (this.f10360a == ip.f10360a && this.f10361b == ip.f10361b && this.f10362c == ip.f10362c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f10360a;
        long j5 = this.f10361b;
        return ((((((int) (j ^ (j >>> 32))) + 527) * 31) + ((int) ((j5 >>> 32) ^ j5))) * 31) + ((int) this.f10362c);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f10360a + ", modification time=" + this.f10361b + ", timescale=" + this.f10362c;
    }
}
