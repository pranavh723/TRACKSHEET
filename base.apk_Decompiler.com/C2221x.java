package com.google.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.protobuf.x  reason: case insensitive filesystem */
public final class C2221x {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f19132c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final C2217t0 f19133a = new C2217t0(16);

    /* renamed from: b  reason: collision with root package name */
    public boolean f19134b;

    static {
        new C2221x(0);
    }

    public C2221x() {
    }

    public static void b(r rVar, S0 s02, int i6, Object obj) {
        if (s02 == S0.GROUP) {
            rVar.V(i6, 3);
            ((C2179a) obj).e(rVar);
            rVar.V(i6, 4);
            return;
        }
        rVar.V(i6, s02.f19000s);
        switch (s02.ordinal()) {
            case 0:
                rVar.O(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                rVar.M(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                rVar.Z(((Long) obj).longValue());
                return;
            case 3:
                rVar.Z(((Long) obj).longValue());
                return;
            case 4:
                rVar.Q(((Integer) obj).intValue());
                return;
            case 5:
                rVar.O(((Long) obj).longValue());
                return;
            case 6:
                rVar.M(((Integer) obj).intValue());
                return;
            case 7:
                rVar.G(((Boolean) obj).booleanValue() ? (byte) 1 : 0);
                return;
            case 8:
                if (obj instanceof C2201l) {
                    rVar.K((C2201l) obj);
                    return;
                } else {
                    rVar.U((String) obj);
                    return;
                }
            case 9:
                ((C2179a) obj).e(rVar);
                return;
            case 10:
                rVar.S((C2179a) obj);
                return;
            case 11:
                if (obj instanceof C2201l) {
                    rVar.K((C2201l) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                rVar.I(bArr.length, bArr);
                return;
            case 12:
                rVar.X(((Integer) obj).intValue());
                return;
            case 13:
                if (obj instanceof I) {
                    rVar.Q(((I) obj).a());
                    return;
                } else {
                    rVar.Q(((Integer) obj).intValue());
                    return;
                }
            case 14:
                rVar.M(((Integer) obj).intValue());
                return;
            case 15:
                rVar.O(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                rVar.X((intValue >> 31) ^ (intValue << 1));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                rVar.Z((longValue >> 63) ^ (longValue << 1));
                return;
            default:
                return;
        }
    }

    public final void a() {
        C2217t0 t0Var;
        Map map;
        Map map2;
        if (!this.f19134b) {
            int i6 = 0;
            while (true) {
                t0Var = this.f19133a;
                if (i6 >= t0Var.f19121s.size()) {
                    break;
                }
                Map.Entry c2 = t0Var.c(i6);
                if (c2.getValue() instanceof D) {
                    D d6 = (D) c2.getValue();
                    d6.getClass();
                    C2204m0 m0Var = C2204m0.f19069c;
                    m0Var.getClass();
                    m0Var.a(d6.getClass()).b(d6);
                    d6.m();
                }
                i6++;
            }
            if (!t0Var.f19123u) {
                if (t0Var.f19121s.size() <= 0) {
                    Iterator it = t0Var.d().iterator();
                    if (it.hasNext()) {
                        ((Map.Entry) it.next()).getKey().getClass();
                        throw new ClassCastException();
                    }
                } else {
                    t0Var.c(0).getKey().getClass();
                    throw new ClassCastException();
                }
            }
            if (!t0Var.f19123u) {
                if (t0Var.f19122t.isEmpty()) {
                    map = Collections.EMPTY_MAP;
                } else {
                    map = Collections.unmodifiableMap(t0Var.f19122t);
                }
                t0Var.f19122t = map;
                if (t0Var.f19125w.isEmpty()) {
                    map2 = Collections.EMPTY_MAP;
                } else {
                    map2 = Collections.unmodifiableMap(t0Var.f19125w);
                }
                t0Var.f19125w = map2;
                t0Var.f19123u = true;
            }
            this.f19134b = true;
        }
    }

    public final Object clone() {
        C2221x xVar = new C2221x();
        C2217t0 t0Var = this.f19133a;
        if (t0Var.f19121s.size() <= 0) {
            Iterator it = t0Var.d().iterator();
            if (!it.hasNext()) {
                return xVar;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() == null) {
                entry.getValue();
                throw null;
            }
            throw new ClassCastException();
        }
        Map.Entry c2 = t0Var.c(0);
        if (c2.getKey() == null) {
            c2.getValue();
            throw null;
        }
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2221x)) {
            return false;
        }
        return this.f19133a.equals(((C2221x) obj).f19133a);
    }

    public final int hashCode() {
        return this.f19133a.hashCode();
    }

    public C2221x(int i6) {
        a();
        a();
    }
}
