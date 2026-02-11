package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import n.C2477s;

public abstract class Pu extends Hu implements Set {

    /* renamed from: t  reason: collision with root package name */
    public static final /* synthetic */ int f11444t = 0;

    /* renamed from: s  reason: collision with root package name */
    public transient Mu f11445s;

    public static int l(int i6) {
        boolean z3;
        int max = Math.max(i6, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1);
            do {
                highestOneBit += highestOneBit;
            } while (((double) highestOneBit) * 0.7d < ((double) max));
            return highestOneBit;
        }
        if (max < 1073741824) {
            z3 = true;
        } else {
            z3 = false;
        }
        I7.O("collection too large", z3);
        return 1073741824;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Ou, com.google.android.gms.internal.ads.Gu] */
    public static Ou p(int i6) {
        ? gu = new Gu(i6);
        gu.f11266d = new Object[l(i6)];
        return gu;
    }

    public static Pu q(int i6, Object... objArr) {
        if (i6 == 0) {
            return C1224hv.f14462A;
        }
        if (i6 != 1) {
            int l5 = l(i6);
            Object[] objArr2 = new Object[l5];
            int i7 = l5 - 1;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (i8 < i6) {
                Object obj = objArr[i8];
                if (obj != null) {
                    int hashCode = obj.hashCode();
                    int a6 = I7.a(hashCode);
                    while (true) {
                        int i11 = a6 & i7;
                        Object obj2 = objArr2[i11];
                        if (obj2 != null) {
                            if (obj2.equals(obj)) {
                                break;
                            }
                            a6++;
                        } else {
                            objArr[i10] = obj;
                            objArr2[i11] = obj;
                            i9 += hashCode;
                            i10++;
                            break;
                        }
                    }
                    i8++;
                } else {
                    throw new NullPointerException(C2477s.c(i8, "at index "));
                }
            }
            Arrays.fill(objArr, i10, i6, (Object) null);
            if (i10 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                return new C1530ov(obj3);
            }
            if (l(i10) < l5 / 2) {
                return q(i10, objArr);
            }
            int length = objArr.length;
            if (i10 < (length >> 1) + (length >> 2)) {
                objArr = Arrays.copyOf(objArr, i10);
            }
            return new C1224hv(i9, i7, i10, objArr, objArr2);
        }
        Object obj4 = objArr[0];
        Objects.requireNonNull(obj4);
        return new C1530ov(obj4);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof Pu) && (this instanceof C1224hv)) {
            Pu pu = (Pu) obj;
            pu.getClass();
            if ((pu instanceof C1224hv) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return C7.Y(this, obj);
    }

    public Mu g() {
        Mu mu = this.f11445s;
        if (mu != null) {
            return mu;
        }
        Mu n6 = n();
        this.f11445s = n6;
        return n6;
    }

    public int hashCode() {
        return C7.c(this);
    }

    public Mu n() {
        Object[] array = toArray(Hu.f10227r);
        Ku ku = Mu.f10874s;
        return Mu.n(array.length, array);
    }
}
