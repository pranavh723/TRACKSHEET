package com.google.android.gms.internal.ads;

public final class WF {

    /* renamed from: a  reason: collision with root package name */
    public final Object f12527a;

    /* renamed from: b  reason: collision with root package name */
    public final int f12528b;

    /* renamed from: c  reason: collision with root package name */
    public final int f12529c;

    /* renamed from: d  reason: collision with root package name */
    public final long f12530d;

    /* renamed from: e  reason: collision with root package name */
    public final int f12531e;

    public WF(Object obj, int i6, int i7, long j, int i8) {
        this.f12527a = obj;
        this.f12528b = i6;
        this.f12529c = i7;
        this.f12530d = j;
        this.f12531e = i8;
    }

    public final WF a(Object obj) {
        if (this.f12527a.equals(obj)) {
            return this;
        }
        return new WF(obj, this.f12528b, this.f12529c, this.f12530d, this.f12531e);
    }

    public final boolean b() {
        return this.f12528b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WF)) {
            return false;
        }
        WF wf = (WF) obj;
        if (this.f12527a.equals(wf.f12527a) && this.f12528b == wf.f12528b && this.f12529c == wf.f12529c && this.f12530d == wf.f12530d && this.f12531e == wf.f12531e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f12527a.hashCode() + 527) * 31) + this.f12528b) * 31) + this.f12529c) * 31) + ((int) this.f12530d)) * 31) + this.f12531e;
    }

    public WF(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public WF(Object obj, long j, int i6) {
        this(obj, -1, -1, j, i6);
    }
}
