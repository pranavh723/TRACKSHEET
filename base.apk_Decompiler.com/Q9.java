package com.google.android.gms.internal.ads;

import java.util.Objects;

public final class Q9 {

    /* renamed from: a  reason: collision with root package name */
    public Integer f11486a;

    /* renamed from: b  reason: collision with root package name */
    public Object f11487b;

    /* renamed from: c  reason: collision with root package name */
    public int f11488c;

    /* renamed from: d  reason: collision with root package name */
    public long f11489d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f11490e;

    /* renamed from: f  reason: collision with root package name */
    public C1410m6 f11491f = C1410m6.f15174b;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public final long a(int i6, int i7) {
        C0875a a6 = this.f11491f.a(i6);
        if (a6.f13127a != -1) {
            return a6.f13131e[i7];
        }
        return -9223372036854775807L;
    }

    public final void b(Integer num, Object obj, int i6, long j, boolean z3) {
        C1410m6 m6Var = C1410m6.f15174b;
        this.f11486a = num;
        this.f11487b = obj;
        this.f11488c = i6;
        this.f11489d = j;
        this.f11491f = m6Var;
        this.f11490e = z3;
    }

    public final void c(int i6) {
        this.f11491f.a(i6).getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!Q9.class.equals(obj.getClass())) {
            return false;
        }
        Q9 q9 = (Q9) obj;
        Integer num = this.f11486a;
        Integer num2 = q9.f11486a;
        int i6 = So.f11890a;
        if (!Objects.equals(num, num2) || !Objects.equals(this.f11487b, q9.f11487b) || this.f11488c != q9.f11488c || this.f11489d != q9.f11489d || this.f11490e != q9.f11490e || !Objects.equals(this.f11491f, q9.f11491f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        Integer num = this.f11486a;
        int i7 = 0;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        Object obj = this.f11487b;
        if (obj != null) {
            i7 = obj.hashCode();
        }
        int i8 = ((((i6 + 217) * 31) + i7) * 31) + this.f11488c;
        long j = this.f11489d;
        return this.f11491f.hashCode() + (((((i8 * 31) + ((int) (j ^ (j >>> 32)))) * 961) + (this.f11490e ? 1 : 0)) * 31);
    }
}
