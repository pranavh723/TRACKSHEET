package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;

public final class LF implements C1683sG {

    /* renamed from: r  reason: collision with root package name */
    public final C0960bv f10669r;

    /* renamed from: s  reason: collision with root package name */
    public long f10670s;

    public LF(List list, List list2) {
        boolean z3;
        Ku ku = Mu.f10874s;
        I7.j(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i6 = 0;
        if (list.size() == list2.size()) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        int i7 = 0;
        while (i6 < list.size()) {
            KF kf = new KF((C1683sG) list.get(i6), (List) list2.get(i6));
            int length = objArr.length;
            int i8 = i7 + 1;
            int d6 = Gu.d(length, i8);
            if (d6 > length) {
                objArr = Arrays.copyOf(objArr, d6);
            }
            objArr[i7] = kf;
            i6++;
            i7 = i8;
        }
        this.f10669r = Mu.n(i7, objArr);
        this.f10670s = -9223372036854775807L;
    }

    public final void a(long j) {
        int i6 = 0;
        while (true) {
            C0960bv bvVar = this.f10669r;
            if (i6 < bvVar.f13575u) {
                ((KF) bvVar.get(i6)).a(j);
                i6++;
            } else {
                return;
            }
        }
    }

    public final long e() {
        int i6 = 0;
        long j = Long.MAX_VALUE;
        long j5 = Long.MAX_VALUE;
        while (true) {
            C0960bv bvVar = this.f10669r;
            if (i6 >= bvVar.f13575u) {
                break;
            }
            KF kf = (KF) bvVar.get(i6);
            long e4 = kf.f10538r.e();
            Mu mu = kf.f10539s;
            if ((mu.contains(1) || mu.contains(2) || mu.contains(4)) && e4 != Long.MIN_VALUE) {
                j = Math.min(j, e4);
            }
            if (e4 != Long.MIN_VALUE) {
                j5 = Math.min(j5, e4);
            }
            i6++;
        }
        if (j != Long.MAX_VALUE) {
            this.f10670s = j;
            return j;
        } else if (j5 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        } else {
            long j6 = this.f10670s;
            if (j6 != -9223372036854775807L) {
                return j6;
            }
            return j5;
        }
    }

    public final long j() {
        int i6 = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            C0960bv bvVar = this.f10669r;
            if (i6 >= bvVar.f13575u) {
                break;
            }
            long j5 = ((KF) bvVar.get(i6)).f10538r.j();
            if (j5 != Long.MIN_VALUE) {
                j = Math.min(j, j5);
            }
            i6++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    public final boolean n(YD yd) {
        boolean z3;
        boolean z6;
        boolean z7 = false;
        do {
            long j = j();
            if (j == Long.MIN_VALUE) {
                break;
            }
            int i6 = 0;
            z3 = false;
            while (true) {
                C0960bv bvVar = this.f10669r;
                if (i6 >= bvVar.f13575u) {
                    break;
                }
                long j5 = ((KF) bvVar.get(i6)).f10538r.j();
                if (j5 == Long.MIN_VALUE || j5 > yd.f12808a) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (j5 == j || z6) {
                    z3 |= ((KF) bvVar.get(i6)).f10538r.n(yd);
                }
                i6++;
            }
            z7 |= z3;
        } while (z3);
        return z7;
    }

    public final boolean s() {
        int i6 = 0;
        while (true) {
            C0960bv bvVar = this.f10669r;
            if (i6 >= bvVar.f13575u) {
                return false;
            }
            if (((KF) bvVar.get(i6)).f10538r.s()) {
                return true;
            }
            i6++;
        }
    }
}
