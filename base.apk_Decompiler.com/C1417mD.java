package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.mD  reason: case insensitive filesystem */
public final class C1417mD implements C1636rD, C1329kD {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f15192c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile C1636rD f15193a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f15194b = f15192c;

    public C1417mD(C1636rD rDVar) {
        this.f15193a = rDVar;
    }

    public static C1329kD a(C1636rD rDVar) {
        if (rDVar instanceof C1329kD) {
            return (C1329kD) rDVar;
        }
        return new C1417mD(rDVar);
    }

    public static C1417mD b(C1636rD rDVar) {
        if (rDVar instanceof C1417mD) {
            return (C1417mD) rDVar;
        }
        return new C1417mD(rDVar);
    }

    public final Object e() {
        Object obj = this.f15194b;
        Object obj2 = f15192c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.f15194b;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object e4 = this.f15193a.e();
                Object obj4 = this.f15194b;
                if (obj4 != obj2) {
                    if (obj4 != e4) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + e4 + ". This is likely due to a circular dependency.");
                    }
                }
                this.f15194b = e4;
                this.f15193a = null;
                return e4;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }
}
