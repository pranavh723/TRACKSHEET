package x3;

/* renamed from: x3.P  reason: case insensitive filesystem */
public final class C2868P extends K0 {

    /* renamed from: a  reason: collision with root package name */
    public final long f22727a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22728b;

    /* renamed from: c  reason: collision with root package name */
    public final C2869Q f22729c;

    /* renamed from: d  reason: collision with root package name */
    public final C2875c0 f22730d;

    /* renamed from: e  reason: collision with root package name */
    public final C2877d0 f22731e;

    /* renamed from: f  reason: collision with root package name */
    public final C2885h0 f22732f;

    public C2868P(long j, String str, C2869Q q6, C2875c0 c0Var, C2877d0 d0Var, C2885h0 h0Var) {
        this.f22727a = j;
        this.f22728b = str;
        this.f22729c = q6;
        this.f22730d = c0Var;
        this.f22731e = d0Var;
        this.f22732f = h0Var;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, x3.O] */
    public final C2867O a() {
        ? obj = new Object();
        obj.f22719a = this.f22727a;
        obj.f22720b = this.f22728b;
        obj.f22721c = this.f22729c;
        obj.f22722d = this.f22730d;
        obj.f22723e = this.f22731e;
        obj.f22724f = this.f22732f;
        obj.f22725g = 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        C2868P p6 = (C2868P) ((K0) obj);
        if (this.f22727a != p6.f22727a) {
            return false;
        }
        if (!this.f22728b.equals(p6.f22728b) || !this.f22729c.equals(p6.f22729c) || !this.f22730d.equals(p6.f22730d)) {
            return false;
        }
        C2877d0 d0Var = p6.f22731e;
        C2877d0 d0Var2 = this.f22731e;
        if (d0Var2 == null) {
            if (d0Var != null) {
                return false;
            }
        } else if (!d0Var2.equals(d0Var)) {
            return false;
        }
        C2885h0 h0Var = p6.f22732f;
        C2885h0 h0Var2 = this.f22732f;
        if (h0Var2 == null) {
            if (h0Var == null) {
                return true;
            }
            return false;
        } else if (h0Var2.equals(h0Var)) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int i6;
        long j = this.f22727a;
        int hashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f22728b.hashCode()) * 1000003) ^ this.f22729c.hashCode()) * 1000003) ^ this.f22730d.hashCode()) * 1000003;
        int i7 = 0;
        C2877d0 d0Var = this.f22731e;
        if (d0Var == null) {
            i6 = 0;
        } else {
            i6 = d0Var.hashCode();
        }
        int i8 = (hashCode ^ i6) * 1000003;
        C2885h0 h0Var = this.f22732f;
        if (h0Var != null) {
            i7 = h0Var.hashCode();
        }
        return i8 ^ i7;
    }

    public final String toString() {
        return "Event{timestamp=" + this.f22727a + ", type=" + this.f22728b + ", app=" + this.f22729c + ", device=" + this.f22730d + ", log=" + this.f22731e + ", rollouts=" + this.f22732f + "}";
    }
}
