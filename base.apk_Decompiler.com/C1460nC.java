package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.AccessController;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.ads.nC  reason: case insensitive filesystem */
public abstract class C1460nC {

    /* renamed from: a  reason: collision with root package name */
    public static final Unsafe f15351a;

    /* renamed from: b  reason: collision with root package name */
    public static final Class f15352b = Memory.class;

    /* renamed from: c  reason: collision with root package name */
    public static final C1416mC f15353c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f15354d;

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f15355e;

    /* renamed from: f  reason: collision with root package name */
    public static final long f15356f = ((long) a(byte[].class));

    /* renamed from: g  reason: collision with root package name */
    public static final long f15357g;

    /* renamed from: h  reason: collision with root package name */
    public static final boolean f15358h;

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x007a, code lost:
        if (r0.getType() == r2) goto L_0x007e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x015e A[SYNTHETIC, Splitter:B:47:0x015e] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x018b  */
    static {
        /*
            java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
            sun.misc.Unsafe r0 = j()
            f15351a = r0
            int r2 = com.google.android.gms.internal.ads.C1065eB.f13997a
            java.lang.Class<libcore.io.Memory> r2 = libcore.io.Memory.class
            f15352b = r2
            java.lang.Class r2 = java.lang.Long.TYPE
            boolean r3 = q(r2)
            java.lang.Class r4 = java.lang.Integer.TYPE
            boolean r5 = q(r4)
            if (r0 != 0) goto L_0x001e
        L_0x001c:
            r3 = 0
            goto L_0x002d
        L_0x001e:
            if (r3 == 0) goto L_0x0026
            com.google.android.gms.internal.ads.lC r3 = new com.google.android.gms.internal.ads.lC
            r3.<init>((java.lang.Object) r0)
            goto L_0x002d
        L_0x0026:
            if (r5 == 0) goto L_0x001c
            com.google.android.gms.internal.ads.kC r3 = new com.google.android.gms.internal.ads.kC
            r3.<init>((java.lang.Object) r0)
        L_0x002d:
            f15353c = r3
            java.lang.String r5 = "logMissingMethod"
            java.lang.String r7 = "com.google.protobuf.UnsafeUtil"
            java.lang.String r8 = "platform method missing - proto runtime falling back to safer methods: "
            java.lang.Class<com.google.android.gms.internal.ads.nC> r9 = com.google.android.gms.internal.ads.C1460nC.class
            java.lang.String r10 = "address"
            java.lang.String r11 = "effectiveDirectAddress"
            java.lang.Class<java.nio.Buffer> r12 = java.nio.Buffer.class
            java.lang.String r13 = "getLong"
            java.lang.Class<java.lang.reflect.Field> r14 = java.lang.reflect.Field.class
            java.lang.String r15 = "objectFieldOffset"
            r16 = 1
            r17 = 0
            java.lang.Class<java.lang.Object> r6 = java.lang.Object.class
            if (r3 != 0) goto L_0x0050
        L_0x004b:
            r19 = r1
        L_0x004d:
            r0 = r17
            goto L_0x00a1
        L_0x0050:
            java.lang.Object r0 = r3.f15191r
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x0086 }
            java.lang.Class[] r3 = new java.lang.Class[]{r14}     // Catch:{ all -> 0x0086 }
            r0.getMethod(r15, r3)     // Catch:{ all -> 0x0086 }
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch:{ all -> 0x0086 }
            r0.getMethod(r13, r3)     // Catch:{ all -> 0x0086 }
            java.lang.reflect.Field r0 = r12.getDeclaredField(r11)     // Catch:{ all -> 0x006b }
            goto L_0x006c
        L_0x006b:
            r0 = 0
        L_0x006c:
            if (r0 != 0) goto L_0x007e
            java.lang.reflect.Field r0 = r12.getDeclaredField(r10)     // Catch:{ all -> 0x0073 }
            goto L_0x0074
        L_0x0073:
            r0 = 0
        L_0x0074:
            if (r0 == 0) goto L_0x007d
            java.lang.Class r3 = r0.getType()     // Catch:{ all -> 0x0086 }
            if (r3 != r2) goto L_0x007d
            goto L_0x007e
        L_0x007d:
            r0 = 0
        L_0x007e:
            if (r0 != 0) goto L_0x0081
            goto L_0x004b
        L_0x0081:
            r19 = r1
            r0 = r16
            goto L_0x00a1
        L_0x0086:
            r0 = move-exception
            java.lang.String r3 = r9.getName()
            java.util.logging.Logger r3 = java.util.logging.Logger.getLogger(r3)
            r18 = r0
            java.util.logging.Level r0 = java.util.logging.Level.WARNING
            r19 = r1
            java.lang.String r1 = r18.toString()
            java.lang.String r1 = r8.concat(r1)
            r3.logp(r0, r7, r5, r1)
            goto L_0x004d
        L_0x00a1:
            f15354d = r0
            com.google.android.gms.internal.ads.mC r0 = f15353c
            if (r0 != 0) goto L_0x00aa
        L_0x00a7:
            r0 = r17
            goto L_0x0119
        L_0x00aa:
            java.lang.Object r0 = r0.f15191r
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x0102 }
            java.lang.Class[] r1 = new java.lang.Class[]{r14}     // Catch:{ all -> 0x0102 }
            r0.getMethod(r15, r1)     // Catch:{ all -> 0x0102 }
            java.lang.String r1 = "arrayBaseOffset"
            java.lang.Class[] r3 = new java.lang.Class[]{r19}     // Catch:{ all -> 0x0102 }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x0102 }
            java.lang.String r1 = "arrayIndexScale"
            java.lang.Class[] r3 = new java.lang.Class[]{r19}     // Catch:{ all -> 0x0102 }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x0102 }
            java.lang.String r1 = "getInt"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch:{ all -> 0x0102 }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x0102 }
            java.lang.String r1 = "putInt"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2, r4}     // Catch:{ all -> 0x0102 }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x0102 }
            java.lang.Class[] r1 = new java.lang.Class[]{r6, r2}     // Catch:{ all -> 0x0102 }
            r0.getMethod(r13, r1)     // Catch:{ all -> 0x0102 }
            java.lang.String r1 = "putLong"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2, r2}     // Catch:{ all -> 0x0102 }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x0102 }
            java.lang.String r1 = "getObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch:{ all -> 0x0102 }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x0102 }
            java.lang.String r1 = "putObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2, r6}     // Catch:{ all -> 0x0102 }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x0102 }
            r0 = r16
            goto L_0x0119
        L_0x0102:
            r0 = move-exception
            java.lang.String r1 = r9.getName()
            java.util.logging.Logger r1 = java.util.logging.Logger.getLogger(r1)
            java.util.logging.Level r3 = java.util.logging.Level.WARNING
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r8.concat(r0)
            r1.logp(r3, r7, r5, r0)
            goto L_0x00a7
        L_0x0119:
            f15355e = r0
            java.lang.Class<byte[]> r0 = byte[].class
            int r0 = a(r0)
            long r0 = (long) r0
            f15356f = r0
            java.lang.Class<boolean[]> r0 = boolean[].class
            a(r0)
            b(r0)
            java.lang.Class<int[]> r0 = int[].class
            a(r0)
            b(r0)
            java.lang.Class<long[]> r0 = long[].class
            a(r0)
            b(r0)
            java.lang.Class<float[]> r0 = float[].class
            a(r0)
            b(r0)
            java.lang.Class<double[]> r0 = double[].class
            a(r0)
            b(r0)
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            a(r0)
            b(r0)
            int r0 = com.google.android.gms.internal.ads.C1065eB.f13997a
            java.lang.reflect.Field r0 = r12.getDeclaredField(r11)     // Catch:{ all -> 0x015b }
            goto L_0x015c
        L_0x015b:
            r0 = 0
        L_0x015c:
            if (r0 != 0) goto L_0x016c
            java.lang.reflect.Field r0 = r12.getDeclaredField(r10)     // Catch:{ all -> 0x0163 }
            goto L_0x0164
        L_0x0163:
            r0 = 0
        L_0x0164:
            if (r0 == 0) goto L_0x016e
            java.lang.Class r1 = r0.getType()
            if (r1 != r2) goto L_0x016e
        L_0x016c:
            r6 = r0
            goto L_0x016f
        L_0x016e:
            r6 = 0
        L_0x016f:
            r0 = -1
            if (r6 == 0) goto L_0x0180
            com.google.android.gms.internal.ads.mC r2 = f15353c
            if (r2 != 0) goto L_0x0178
            goto L_0x0180
        L_0x0178:
            java.lang.Object r0 = r2.f15191r
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0
            long r0 = r0.objectFieldOffset(r6)
        L_0x0180:
            f15357g = r0
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            if (r0 != r1) goto L_0x018b
            goto L_0x018d
        L_0x018b:
            r16 = r17
        L_0x018d:
            f15358h = r16
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1460nC.<clinit>():void");
    }

    public static int a(Class cls) {
        if (f15355e) {
            return ((Unsafe) f15353c.f15191r).arrayBaseOffset(cls);
        }
        return -1;
    }

    public static void b(Class cls) {
        if (f15355e) {
            ((Unsafe) f15353c.f15191r).arrayIndexScale(cls);
        }
    }

    public static void c(Object obj, long j, byte b6) {
        C1416mC mCVar = f15353c;
        long j5 = -4 & j;
        int i6 = ((Unsafe) mCVar.f15191r).getInt(obj, j5);
        int i7 = ((~((int) j)) & 3) << 3;
        ((Unsafe) mCVar.f15191r).putInt(obj, j5, ((255 & b6) << i7) | (i6 & (~(255 << i7))));
    }

    public static void d(Object obj, long j, byte b6) {
        C1416mC mCVar = f15353c;
        long j5 = -4 & j;
        int i6 = (((int) j) & 3) << 3;
        ((Unsafe) mCVar.f15191r).putInt(obj, j5, ((255 & b6) << i6) | (((Unsafe) mCVar.f15191r).getInt(obj, j5) & (~(255 << i6))));
    }

    public static int e(Object obj, long j) {
        return ((Unsafe) f15353c.f15191r).getInt(obj, j);
    }

    public static long f(ByteBuffer byteBuffer) {
        return ((Unsafe) f15353c.f15191r).getLong(byteBuffer, f15357g);
    }

    public static long g(Object obj, long j) {
        return ((Unsafe) f15353c.f15191r).getLong(obj, j);
    }

    public static Object h(Class cls) {
        try {
            return f15351a.allocateInstance(cls);
        } catch (InstantiationException e4) {
            throw new IllegalStateException(e4);
        }
    }

    public static Object i(Object obj, long j) {
        return ((Unsafe) f15353c.f15191r).getObject(obj, j);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(byte[] bArr, long j, byte b6) {
        f15353c.e1(bArr, f15356f + j, b6);
    }

    public static void l(long j, Object obj, int i6) {
        ((Unsafe) f15353c.f15191r).putInt(obj, j, i6);
    }

    public static void m(Object obj, long j, long j5) {
        ((Unsafe) f15353c.f15191r).putLong(obj, j, j5);
    }

    public static void n(Object obj, long j, Object obj2) {
        ((Unsafe) f15353c.f15191r).putObject(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean o(Object obj, long j) {
        if (((byte) ((((Unsafe) f15353c.f15191r).getInt(obj, -4 & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean p(Object obj, long j) {
        if (((byte) ((((Unsafe) f15353c.f15191r).getInt(obj, -4 & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static boolean q(Class cls) {
        Class<byte[]> cls2 = byte[].class;
        int i6 = C1065eB.f13997a;
        try {
            Class cls3 = f15352b;
            Class cls4 = Boolean.TYPE;
            cls3.getMethod("peekLong", new Class[]{cls, cls4});
            cls3.getMethod("pokeLong", new Class[]{cls, Long.TYPE, cls4});
            Class cls5 = Integer.TYPE;
            cls3.getMethod("pokeInt", new Class[]{cls, cls5, cls4});
            cls3.getMethod("peekInt", new Class[]{cls, cls4});
            cls3.getMethod("pokeByte", new Class[]{cls, Byte.TYPE});
            cls3.getMethod("peekByte", new Class[]{cls});
            cls3.getMethod("pokeByteArray", new Class[]{cls, cls2, cls5, cls5});
            cls3.getMethod("peekByteArray", new Class[]{cls, cls2, cls5, cls5});
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
