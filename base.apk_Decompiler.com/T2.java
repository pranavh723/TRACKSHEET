package com.google.android.gms.internal.measurement;

import java.security.AccessController;
import libcore.io.Memory;
import sun.misc.Unsafe;

public abstract class T2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Unsafe f18242a;

    /* renamed from: b  reason: collision with root package name */
    public static final Class f18243b = Memory.class;

    /* renamed from: c  reason: collision with root package name */
    public static final S2 f18244c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f18245d;

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f18246e;

    /* renamed from: f  reason: collision with root package name */
    public static final long f18247f = ((long) o(byte[].class));

    /* renamed from: g  reason: collision with root package name */
    public static final boolean f18248g;

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0078, code lost:
        if (r0.getType() == r2) goto L_0x007c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x015a A[SYNTHETIC, Splitter:B:47:0x015a] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x017f  */
    static {
        /*
            java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
            sun.misc.Unsafe r0 = k()
            f18242a = r0
            int r2 = com.google.android.gms.internal.measurement.X1.f18282a
            java.lang.Class<libcore.io.Memory> r2 = libcore.io.Memory.class
            f18243b = r2
            java.lang.Class r2 = java.lang.Long.TYPE
            boolean r3 = l(r2)
            java.lang.Class r4 = java.lang.Integer.TYPE
            boolean r5 = l(r4)
            if (r0 != 0) goto L_0x001e
        L_0x001c:
            r3 = 0
            goto L_0x002d
        L_0x001e:
            if (r3 == 0) goto L_0x0026
            com.google.android.gms.internal.measurement.R2 r3 = new com.google.android.gms.internal.measurement.R2
            r3.<init>(r0)
            goto L_0x002d
        L_0x0026:
            if (r5 == 0) goto L_0x001c
            com.google.android.gms.internal.measurement.Q2 r3 = new com.google.android.gms.internal.measurement.Q2
            r3.<init>(r0)
        L_0x002d:
            f18244c = r3
            java.lang.String r5 = "logMissingMethod"
            java.lang.String r7 = "com.google.protobuf.UnsafeUtil"
            java.lang.String r8 = "platform method missing - proto runtime falling back to safer methods: "
            java.lang.Class<com.google.android.gms.internal.measurement.T2> r9 = com.google.android.gms.internal.measurement.T2.class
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
            goto L_0x009f
        L_0x0050:
            sun.misc.Unsafe r0 = r3.f18231a
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x0084 }
            java.lang.Class[] r3 = new java.lang.Class[]{r14}     // Catch:{ all -> 0x0084 }
            r0.getMethod(r15, r3)     // Catch:{ all -> 0x0084 }
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch:{ all -> 0x0084 }
            r0.getMethod(r13, r3)     // Catch:{ all -> 0x0084 }
            java.lang.reflect.Field r0 = r12.getDeclaredField(r11)     // Catch:{ all -> 0x0069 }
            goto L_0x006a
        L_0x0069:
            r0 = 0
        L_0x006a:
            if (r0 != 0) goto L_0x007c
            java.lang.reflect.Field r0 = r12.getDeclaredField(r10)     // Catch:{ all -> 0x0071 }
            goto L_0x0072
        L_0x0071:
            r0 = 0
        L_0x0072:
            if (r0 == 0) goto L_0x007b
            java.lang.Class r3 = r0.getType()     // Catch:{ all -> 0x0084 }
            if (r3 != r2) goto L_0x007b
            goto L_0x007c
        L_0x007b:
            r0 = 0
        L_0x007c:
            if (r0 != 0) goto L_0x007f
            goto L_0x004b
        L_0x007f:
            r19 = r1
            r0 = r16
            goto L_0x009f
        L_0x0084:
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
        L_0x009f:
            f18245d = r0
            com.google.android.gms.internal.measurement.S2 r0 = f18244c
            if (r0 != 0) goto L_0x00a8
        L_0x00a5:
            r0 = r17
            goto L_0x0115
        L_0x00a8:
            sun.misc.Unsafe r0 = r0.f18231a
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x00fe }
            java.lang.Class[] r1 = new java.lang.Class[]{r14}     // Catch:{ all -> 0x00fe }
            r0.getMethod(r15, r1)     // Catch:{ all -> 0x00fe }
            java.lang.String r1 = "arrayBaseOffset"
            java.lang.Class[] r3 = new java.lang.Class[]{r19}     // Catch:{ all -> 0x00fe }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x00fe }
            java.lang.String r1 = "arrayIndexScale"
            java.lang.Class[] r3 = new java.lang.Class[]{r19}     // Catch:{ all -> 0x00fe }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x00fe }
            java.lang.String r1 = "getInt"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch:{ all -> 0x00fe }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x00fe }
            java.lang.String r1 = "putInt"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2, r4}     // Catch:{ all -> 0x00fe }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x00fe }
            java.lang.Class[] r1 = new java.lang.Class[]{r6, r2}     // Catch:{ all -> 0x00fe }
            r0.getMethod(r13, r1)     // Catch:{ all -> 0x00fe }
            java.lang.String r1 = "putLong"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2, r2}     // Catch:{ all -> 0x00fe }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x00fe }
            java.lang.String r1 = "getObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch:{ all -> 0x00fe }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x00fe }
            java.lang.String r1 = "putObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2, r6}     // Catch:{ all -> 0x00fe }
            r0.getMethod(r1, r3)     // Catch:{ all -> 0x00fe }
            r0 = r16
            goto L_0x0115
        L_0x00fe:
            r0 = move-exception
            java.lang.String r1 = r9.getName()
            java.util.logging.Logger r1 = java.util.logging.Logger.getLogger(r1)
            java.util.logging.Level r3 = java.util.logging.Level.WARNING
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r8.concat(r0)
            r1.logp(r3, r7, r5, r0)
            goto L_0x00a5
        L_0x0115:
            f18246e = r0
            java.lang.Class<byte[]> r0 = byte[].class
            int r0 = o(r0)
            long r0 = (long) r0
            f18247f = r0
            java.lang.Class<boolean[]> r0 = boolean[].class
            o(r0)
            a(r0)
            java.lang.Class<int[]> r0 = int[].class
            o(r0)
            a(r0)
            java.lang.Class<long[]> r0 = long[].class
            o(r0)
            a(r0)
            java.lang.Class<float[]> r0 = float[].class
            o(r0)
            a(r0)
            java.lang.Class<double[]> r0 = double[].class
            o(r0)
            a(r0)
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            o(r0)
            a(r0)
            int r0 = com.google.android.gms.internal.measurement.X1.f18282a
            java.lang.reflect.Field r0 = r12.getDeclaredField(r11)     // Catch:{ all -> 0x0157 }
            goto L_0x0158
        L_0x0157:
            r0 = 0
        L_0x0158:
            if (r0 != 0) goto L_0x0168
            java.lang.reflect.Field r0 = r12.getDeclaredField(r10)     // Catch:{ all -> 0x015f }
            goto L_0x0160
        L_0x015f:
            r0 = 0
        L_0x0160:
            if (r0 == 0) goto L_0x016a
            java.lang.Class r1 = r0.getType()
            if (r1 != r2) goto L_0x016a
        L_0x0168:
            r6 = r0
            goto L_0x016b
        L_0x016a:
            r6 = 0
        L_0x016b:
            if (r6 == 0) goto L_0x0176
            com.google.android.gms.internal.measurement.S2 r0 = f18244c
            if (r0 == 0) goto L_0x0176
            sun.misc.Unsafe r0 = r0.f18231a
            r0.objectFieldOffset(r6)
        L_0x0176:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            if (r0 != r1) goto L_0x017f
            goto L_0x0181
        L_0x017f:
            r16 = r17
        L_0x0181:
            f18248g = r16
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.T2.<clinit>():void");
    }

    public static void a(Class cls) {
        if (f18246e) {
            f18244c.f18231a.arrayIndexScale(cls);
        }
    }

    public static void b(Object obj, long j, byte b6) {
        Unsafe unsafe = f18244c.f18231a;
        long j5 = -4 & j;
        int i6 = unsafe.getInt(obj, j5);
        int i7 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j5, ((255 & b6) << i7) | (i6 & (~(255 << i7))));
    }

    public static void c(Object obj, long j, byte b6) {
        Unsafe unsafe = f18244c.f18231a;
        long j5 = -4 & j;
        int i6 = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j5, ((255 & b6) << i6) | (unsafe.getInt(obj, j5) & (~(255 << i6))));
    }

    public static Object d(Class cls) {
        try {
            return f18242a.allocateInstance(cls);
        } catch (InstantiationException e4) {
            throw new IllegalStateException(e4);
        }
    }

    public static int e(Object obj, long j) {
        return f18244c.f18231a.getInt(obj, j);
    }

    public static void f(long j, Object obj, int i6) {
        f18244c.f18231a.putInt(obj, j, i6);
    }

    public static long g(Object obj, long j) {
        return f18244c.f18231a.getLong(obj, j);
    }

    public static void h(Object obj, long j, long j5) {
        f18244c.f18231a.putLong(obj, j, j5);
    }

    public static Object i(Object obj, long j) {
        return f18244c.f18231a.getObject(obj, j);
    }

    public static void j(Object obj, long j, Object obj2) {
        f18244c.f18231a.putObject(obj, j, obj2);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe k() {
        try {
            return (Unsafe) AccessController.doPrivileged(new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean l(Class cls) {
        Class<byte[]> cls2 = byte[].class;
        int i6 = X1.f18282a;
        try {
            Class cls3 = f18243b;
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

    public static /* synthetic */ boolean m(Object obj, long j) {
        if (((byte) ((f18244c.f18231a.getInt(obj, -4 & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean n(Object obj, long j) {
        if (((byte) ((f18244c.f18231a.getInt(obj, -4 & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0) {
            return true;
        }
        return false;
    }

    public static int o(Class cls) {
        if (f18246e) {
            return f18244c.f18231a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
