package com.google.android.gms.internal.ads;

import A.d;

public final class Is {

    /* renamed from: a  reason: collision with root package name */
    public final String f10364a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f10365b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f10366c;

    /* renamed from: d  reason: collision with root package name */
    public final long f10367d;

    /* renamed from: e  reason: collision with root package name */
    public final long f10368e;

    public Is(String str, boolean z3, boolean z6, long j, long j5) {
        this.f10364a = str;
        this.f10365b = z3;
        this.f10366c = z6;
        this.f10367d = j;
        this.f10368e = j5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Is)) {
            return false;
        }
        Is is = (Is) obj;
        if (this.f10364a.equals(is.f10364a) && this.f10365b == is.f10365b && this.f10366c == is.f10366c && this.f10367d == is.f10367d && this.f10368e == is.f10368e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f10364a.hashCode() ^ 1000003;
        int i7 = 1231;
        if (true != this.f10365b) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i8 = ((hashCode * 1000003) ^ i6) * 1000003;
        if (true != this.f10366c) {
            i7 = 1237;
        }
        return ((((((((i8 ^ i7) * 1000003) ^ 1237) * 1000003) ^ ((int) this.f10367d)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.f10368e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdShield2Options{clientVersion=");
        sb.append(this.f10364a);
        sb.append(", shouldGetAdvertisingId=");
        sb.append(this.f10365b);
        sb.append(", isGooglePlayServicesAvailable=");
        sb.append(this.f10366c);
        sb.append(", enableQuerySignalsTimeout=false, querySignalsTimeoutMs=");
        sb.append(this.f10367d);
        sb.append(", enableQuerySignalsCache=false, querySignalsCacheTtlSeconds=");
        return d.m(sb, this.f10368e, "}");
    }
}
