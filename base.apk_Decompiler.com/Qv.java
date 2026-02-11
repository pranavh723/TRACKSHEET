package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

public final class Qv extends C7 {

    /* renamed from: s  reason: collision with root package name */
    public static final Unsafe f11570s;

    /* renamed from: t  reason: collision with root package name */
    public static final long f11571t;

    /* renamed from: u  reason: collision with root package name */
    public static final long f11572u;

    /* renamed from: v  reason: collision with root package name */
    public static final long f11573v;

    /* renamed from: w  reason: collision with root package name */
    public static final long f11574w;

    /* renamed from: x  reason: collision with root package name */
    public static final long f11575x;

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x005a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0066, code lost:
        throw new java.lang.RuntimeException("Could not initialize intrinsics", r0.getCause());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:?, code lost:
        r1 = (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new java.lang.Object());
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0007 */
    static {
        /*
            java.lang.Class<com.google.android.gms.internal.ads.Rv> r0 = com.google.android.gms.internal.ads.Rv.class
            sun.misc.Unsafe r1 = sun.misc.Unsafe.getUnsafe()     // Catch:{ SecurityException -> 0x0007 }
            goto L_0x0012
        L_0x0007:
            com.google.android.gms.internal.ads.Vv r1 = new com.google.android.gms.internal.ads.Vv     // Catch:{ PrivilegedActionException -> 0x005a }
            r1.<init>()     // Catch:{ PrivilegedActionException -> 0x005a }
            java.lang.Object r1 = java.security.AccessController.doPrivileged(r1)     // Catch:{ PrivilegedActionException -> 0x005a }
            sun.misc.Unsafe r1 = (sun.misc.Unsafe) r1     // Catch:{ PrivilegedActionException -> 0x005a }
        L_0x0012:
            java.lang.Class<com.google.android.gms.internal.ads.Sv> r2 = com.google.android.gms.internal.ads.Sv.class
            java.lang.String r3 = "t"
            java.lang.reflect.Field r3 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r3 = r1.objectFieldOffset(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            f11572u = r3     // Catch:{ NoSuchFieldException -> 0x0053 }
            java.lang.String r3 = "s"
            java.lang.reflect.Field r3 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r3 = r1.objectFieldOffset(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            f11571t = r3     // Catch:{ NoSuchFieldException -> 0x0053 }
            java.lang.String r3 = "r"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r2 = r1.objectFieldOffset(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
            f11573v = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
            java.lang.String r2 = "a"
            java.lang.reflect.Field r2 = r0.getDeclaredField(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r2 = r1.objectFieldOffset(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
            f11574w = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
            java.lang.String r2 = "b"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r2 = r1.objectFieldOffset(r0)     // Catch:{ NoSuchFieldException -> 0x0053 }
            f11575x = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
            f11570s = r1     // Catch:{ NoSuchFieldException -> 0x0053 }
            return
        L_0x0053:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L_0x005a:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Could not initialize intrinsics"
            java.lang.Throwable r0 = r0.getCause()
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Qv.<clinit>():void");
    }

    public final Rv C(Sv sv) {
        Rv rv;
        Rv rv2 = Rv.f11686c;
        do {
            rv = sv.f11917t;
            if (rv2 == rv || r0(sv, rv, rv2)) {
                return rv;
            }
            rv = sv.f11917t;
            break;
        } while (r0(sv, rv, rv2));
        return rv;
    }

    public final void Q(Rv rv, Rv rv2) {
        f11570s.putObject(rv, f11575x, rv2);
    }

    public final void U(Rv rv, Thread thread) {
        f11570s.putObject(rv, f11574w, thread);
    }

    public final boolean e0(Sv sv, Lv lv, Lv lv2) {
        return Uv.a(f11570s, sv, f11571t, lv, lv2);
    }

    public final Lv j(Sv sv) {
        Lv lv;
        Lv lv2 = Lv.f10749d;
        do {
            lv = sv.f11916s;
            if (lv2 == lv || e0(sv, lv, lv2)) {
                return lv;
            }
            lv = sv.f11916s;
            break;
        } while (e0(sv, lv, lv2));
        return lv;
    }

    public final boolean l0(Sv sv, Object obj, Object obj2) {
        return Uv.a(f11570s, sv, f11573v, obj, obj2);
    }

    public final boolean r0(Sv sv, Rv rv, Rv rv2) {
        return Uv.a(f11570s, sv, f11572u, rv, rv2);
    }
}
