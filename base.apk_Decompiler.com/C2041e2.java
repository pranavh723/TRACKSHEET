package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.e2  reason: case insensitive filesystem */
public final class C2041e2 {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f18421c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final M2 f18422a = new M2();

    /* renamed from: b  reason: collision with root package name */
    public boolean f18423b;

    static {
        new C2041e2(0);
    }

    public C2041e2() {
    }

    public static void b(C2026b2 b2Var, W2 w22, int i6, Object obj) {
        if (w22 != W2.GROUP) {
            b2Var.P(i6, w22.f18274s);
            X2 x22 = X2.f18284r;
            switch (w22.ordinal()) {
                case 0:
                    b2Var.b0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                    return;
                case 1:
                    b2Var.Z(Float.floatToRawIntBits(((Float) obj).floatValue()));
                    return;
                case 2:
                    b2Var.a0(((Long) obj).longValue());
                    return;
                case 3:
                    b2Var.a0(((Long) obj).longValue());
                    return;
                case 4:
                    b2Var.X(((Integer) obj).intValue());
                    return;
                case 5:
                    b2Var.b0(((Long) obj).longValue());
                    return;
                case 6:
                    b2Var.Z(((Integer) obj).intValue());
                    return;
                case 7:
                    b2Var.W(((Boolean) obj).booleanValue() ? (byte) 1 : 0);
                    return;
                case 8:
                    if (obj instanceof C2021a2) {
                        b2Var.V((C2021a2) obj);
                        return;
                    } else {
                        b2Var.d0((String) obj);
                        return;
                    }
                case 9:
                    ((C2066j2) ((V1) obj)).d(b2Var);
                    return;
                case 10:
                    b2Var.getClass();
                    C2066j2 j2Var = (C2066j2) ((V1) obj);
                    b2Var.Y(j2Var.k());
                    j2Var.d(b2Var);
                    return;
                case 11:
                    if (obj instanceof C2021a2) {
                        b2Var.V((C2021a2) obj);
                        return;
                    }
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    b2Var.Y(length);
                    b2Var.c0(length, bArr);
                    return;
                case 12:
                    b2Var.Y(((Integer) obj).intValue());
                    return;
                case 13:
                    if (obj instanceof C2076l2) {
                        b2Var.X(((C2076l2) obj).a());
                        return;
                    } else {
                        b2Var.X(((Integer) obj).intValue());
                        return;
                    }
                case 14:
                    b2Var.Z(((Integer) obj).intValue());
                    return;
                case 15:
                    b2Var.b0(((Long) obj).longValue());
                    return;
                case 16:
                    int intValue = ((Integer) obj).intValue();
                    b2Var.Y((intValue >> 31) ^ (intValue + intValue));
                    return;
                case 17:
                    long longValue = ((Long) obj).longValue();
                    b2Var.a0((longValue >> 63) ^ (longValue + longValue));
                    return;
                default:
                    return;
            }
        } else {
            Charset charset = C2101q2.f18518a;
            b2Var.P(i6, 3);
            ((C2066j2) ((V1) obj)).d(b2Var);
            b2Var.P(i6, 4);
        }
    }

    public final void a() {
        Map map;
        Map map2;
        if (!this.f18423b) {
            M2 m22 = this.f18422a;
            int i6 = m22.f18181s;
            for (int i7 = 0; i7 < i6; i7++) {
                Object obj = m22.a(i7).f18189s;
                if (obj instanceof C2066j2) {
                    ((C2066j2) obj).g();
                }
            }
            for (Map.Entry value : m22.b()) {
                Object value2 = value.getValue();
                if (value2 instanceof C2066j2) {
                    ((C2066j2) value2).g();
                }
            }
            if (!m22.f18183u) {
                if (m22.f18181s <= 0) {
                    Iterator it = m22.b().iterator();
                    if (it.hasNext()) {
                        ((Map.Entry) it.next()).getKey().getClass();
                        throw new ClassCastException();
                    }
                } else {
                    m22.a(0).f18188r.getClass();
                    throw new ClassCastException();
                }
            }
            if (!m22.f18183u) {
                if (m22.f18182t.isEmpty()) {
                    map = Collections.EMPTY_MAP;
                } else {
                    map = Collections.unmodifiableMap(m22.f18182t);
                }
                m22.f18182t = map;
                if (m22.f18185w.isEmpty()) {
                    map2 = Collections.EMPTY_MAP;
                } else {
                    map2 = Collections.unmodifiableMap(m22.f18185w);
                }
                m22.f18185w = map2;
                m22.f18183u = true;
            }
            this.f18423b = true;
        }
    }

    public final Object clone() {
        C2041e2 e2Var = new C2041e2();
        M2 m22 = this.f18422a;
        if (m22.f18181s <= 0) {
            Iterator it = m22.b().iterator();
            if (!it.hasNext()) {
                return e2Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() == null) {
                entry.getValue();
                throw null;
            }
            throw new ClassCastException();
        }
        N2 a6 = m22.a(0);
        if (a6.f18188r == null) {
            Object obj = a6.f18189s;
            throw null;
        }
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2041e2)) {
            return false;
        }
        return this.f18422a.equals(((C2041e2) obj).f18422a);
    }

    public final int hashCode() {
        return this.f18422a.hashCode();
    }

    public C2041e2(int i6) {
        a();
        a();
    }
}
