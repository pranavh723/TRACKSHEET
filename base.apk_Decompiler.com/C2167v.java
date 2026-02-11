package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0520j;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import n.C2477s;

/* renamed from: com.google.crypto.tink.shaded.protobuf.v  reason: case insensitive filesystem */
public abstract class C2167v extends C2147a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Class<?>, C2167v> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected a0 unknownFields = a0.f18705f;

    public C2167v() {
        this.memoizedHashCode = 0;
    }

    public static void h(C2167v vVar) {
        if (vVar != null && !o(vVar, true)) {
            throw new IOException(new Z().getMessage());
        }
    }

    public static C2167v k(Class cls) {
        C2167v vVar = defaultInstanceMap.get(cls);
        if (vVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                vVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException("Class initialization cannot fail.", e4);
            }
        }
        if (vVar != null) {
            return vVar;
        }
        C2167v l5 = ((C2167v) g0.b(cls)).a();
        if (l5 != null) {
            defaultInstanceMap.put(cls, l5);
            return l5;
        }
        throw new IllegalStateException();
    }

    public static Object n(Method method, C2147a aVar, Object... objArr) {
        try {
            return method.invoke(aVar, objArr);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e4);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    public static final boolean o(C2167v vVar, boolean z3) {
        byte byteValue = ((Byte) vVar.j(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        U u6 = U.f18691c;
        u6.getClass();
        boolean c2 = u6.a(vVar.getClass()).c(vVar);
        if (z3) {
            vVar.j(2);
        }
        return c2;
    }

    public static C2167v t(C2167v vVar, C2154h hVar, C2160n nVar) {
        C2153g gVar = (C2153g) hVar;
        C2155i f6 = C0520j.f(gVar.f18719u, gVar.j(), gVar.size(), true);
        C2167v v6 = v(vVar, f6, nVar);
        f6.a(0);
        h(v6);
        return v6;
    }

    /* JADX WARNING: type inference failed for: r7v2, types: [java.io.IOException] */
    /* JADX WARNING: type inference failed for: r5v0, types: [androidx.glance.appwidget.protobuf.d, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.crypto.tink.shaded.protobuf.C2167v u(com.google.crypto.tink.shaded.protobuf.C2167v r6, byte[] r7, com.google.crypto.tink.shaded.protobuf.C2160n r8) {
        /*
            int r4 = r7.length
            if (r4 != 0) goto L_0x0004
            goto L_0x0026
        L_0x0004:
            com.google.crypto.tink.shaded.protobuf.v r1 = r6.s()
            com.google.crypto.tink.shaded.protobuf.U r6 = com.google.crypto.tink.shaded.protobuf.U.f18691c     // Catch:{ B -> 0x0030, Z -> 0x002d, IOException -> 0x002a, IndexOutOfBoundsException -> 0x0033 }
            r6.getClass()     // Catch:{ B -> 0x0030, Z -> 0x002d, IOException -> 0x002a, IndexOutOfBoundsException -> 0x0033 }
            java.lang.Class r0 = r1.getClass()     // Catch:{ B -> 0x0030, Z -> 0x002d, IOException -> 0x002a, IndexOutOfBoundsException -> 0x0033 }
            com.google.crypto.tink.shaded.protobuf.X r0 = r6.a(r0)     // Catch:{ B -> 0x0030, Z -> 0x002d, IOException -> 0x002a, IndexOutOfBoundsException -> 0x0033 }
            androidx.glance.appwidget.protobuf.d r5 = new androidx.glance.appwidget.protobuf.d     // Catch:{ B -> 0x0030, Z -> 0x002d, IOException -> 0x002a, IndexOutOfBoundsException -> 0x0033 }
            r5.<init>()     // Catch:{ B -> 0x0030, Z -> 0x002d, IOException -> 0x002a, IndexOutOfBoundsException -> 0x0033 }
            r8.getClass()     // Catch:{ B -> 0x0030, Z -> 0x002d, IOException -> 0x002a, IndexOutOfBoundsException -> 0x0033 }
            r3 = 0
            r2 = r7
            r0.f(r1, r2, r3, r4, r5)     // Catch:{ B -> 0x0030, Z -> 0x002d, IOException -> 0x002a, IndexOutOfBoundsException -> 0x0033 }
            r0.b(r1)     // Catch:{ B -> 0x0030, Z -> 0x002d, IOException -> 0x002a, IndexOutOfBoundsException -> 0x0033 }
            r6 = r1
        L_0x0026:
            h(r6)
            return r6
        L_0x002a:
            r0 = move-exception
            r6 = r0
            goto L_0x0038
        L_0x002d:
            r0 = move-exception
            r6 = r0
            goto L_0x0051
        L_0x0030:
            r0 = move-exception
            r6 = r0
            goto L_0x005b
        L_0x0033:
            com.google.crypto.tink.shaded.protobuf.B r6 = com.google.crypto.tink.shaded.protobuf.B.g()
            throw r6
        L_0x0038:
            java.lang.Throwable r7 = r6.getCause()
            boolean r7 = r7 instanceof com.google.crypto.tink.shaded.protobuf.B
            if (r7 == 0) goto L_0x0047
            java.lang.Throwable r6 = r6.getCause()
            com.google.crypto.tink.shaded.protobuf.B r6 = (com.google.crypto.tink.shaded.protobuf.B) r6
            throw r6
        L_0x0047:
            com.google.crypto.tink.shaded.protobuf.B r7 = new com.google.crypto.tink.shaded.protobuf.B
            java.lang.String r8 = r6.getMessage()
            r7.<init>(r8, r6)
            throw r7
        L_0x0051:
            com.google.crypto.tink.shaded.protobuf.B r7 = new com.google.crypto.tink.shaded.protobuf.B
            java.lang.String r6 = r6.getMessage()
            r7.<init>(r6)
            throw r7
        L_0x005b:
            boolean r7 = r6.f18649r
            if (r7 == 0) goto L_0x0069
            com.google.crypto.tink.shaded.protobuf.B r7 = new com.google.crypto.tink.shaded.protobuf.B
            java.lang.String r8 = r6.getMessage()
            r7.<init>(r8, r6)
            r6 = r7
        L_0x0069:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C2167v.u(com.google.crypto.tink.shaded.protobuf.v, byte[], com.google.crypto.tink.shaded.protobuf.n):com.google.crypto.tink.shaded.protobuf.v");
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [java.io.IOException] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.crypto.tink.shaded.protobuf.C2167v v(com.google.crypto.tink.shaded.protobuf.C2167v r3, androidx.datastore.preferences.protobuf.C0520j r4, com.google.crypto.tink.shaded.protobuf.C2160n r5) {
        /*
            com.google.crypto.tink.shaded.protobuf.v r3 = r3.s()
            com.google.crypto.tink.shaded.protobuf.U r0 = com.google.crypto.tink.shaded.protobuf.U.f18691c     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
            r0.getClass()     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
            java.lang.Class r1 = r3.getClass()     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
            com.google.crypto.tink.shaded.protobuf.X r0 = r0.a(r1)     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
            java.lang.Object r1 = r4.f7720b     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
            androidx.datastore.preferences.protobuf.k r1 = (androidx.datastore.preferences.protobuf.C0521k) r1     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
            if (r1 == 0) goto L_0x0018
            goto L_0x001e
        L_0x0018:
            androidx.datastore.preferences.protobuf.k r1 = new androidx.datastore.preferences.protobuf.k     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
            r2 = 0
            r1.<init>((androidx.datastore.preferences.protobuf.C0520j) r4, (char) r2)     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
        L_0x001e:
            r0.j(r3, r1, r5)     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
            r0.b(r3)     // Catch:{ B -> 0x002b, Z -> 0x0029, IOException -> 0x0027, RuntimeException -> 0x0025 }
            return r3
        L_0x0025:
            r3 = move-exception
            goto L_0x002d
        L_0x0027:
            r3 = move-exception
            goto L_0x003d
        L_0x0029:
            r3 = move-exception
            goto L_0x0056
        L_0x002b:
            r3 = move-exception
            goto L_0x0060
        L_0x002d:
            java.lang.Throwable r4 = r3.getCause()
            boolean r4 = r4 instanceof com.google.crypto.tink.shaded.protobuf.B
            if (r4 == 0) goto L_0x003c
            java.lang.Throwable r3 = r3.getCause()
            com.google.crypto.tink.shaded.protobuf.B r3 = (com.google.crypto.tink.shaded.protobuf.B) r3
            throw r3
        L_0x003c:
            throw r3
        L_0x003d:
            java.lang.Throwable r4 = r3.getCause()
            boolean r4 = r4 instanceof com.google.crypto.tink.shaded.protobuf.B
            if (r4 == 0) goto L_0x004c
            java.lang.Throwable r3 = r3.getCause()
            com.google.crypto.tink.shaded.protobuf.B r3 = (com.google.crypto.tink.shaded.protobuf.B) r3
            throw r3
        L_0x004c:
            com.google.crypto.tink.shaded.protobuf.B r4 = new com.google.crypto.tink.shaded.protobuf.B
            java.lang.String r5 = r3.getMessage()
            r4.<init>(r5, r3)
            throw r4
        L_0x0056:
            com.google.crypto.tink.shaded.protobuf.B r4 = new com.google.crypto.tink.shaded.protobuf.B
            java.lang.String r3 = r3.getMessage()
            r4.<init>(r3)
            throw r4
        L_0x0060:
            boolean r4 = r3.f18649r
            if (r4 == 0) goto L_0x006e
            com.google.crypto.tink.shaded.protobuf.B r4 = new com.google.crypto.tink.shaded.protobuf.B
            java.lang.String r5 = r3.getMessage()
            r4.<init>(r5, r3)
            r3 = r4
        L_0x006e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C2167v.v(com.google.crypto.tink.shaded.protobuf.v, androidx.datastore.preferences.protobuf.j, com.google.crypto.tink.shaded.protobuf.n):com.google.crypto.tink.shaded.protobuf.v");
    }

    public static void w(Class cls, C2167v vVar) {
        vVar.q();
        defaultInstanceMap.put(cls, vVar);
    }

    public final int b(X x6) {
        int i6;
        int i7;
        if (p()) {
            if (x6 == null) {
                U u6 = U.f18691c;
                u6.getClass();
                i7 = u6.a(getClass()).e(this);
            } else {
                i7 = x6.e(this);
            }
            if (i7 >= 0) {
                return i7;
            }
            throw new IllegalStateException(C2477s.c(i7, "serialized size must be non-negative, was "));
        }
        int i8 = this.memoizedSerializedSize;
        if ((i8 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i8 & Integer.MAX_VALUE;
        }
        if (x6 == null) {
            U u7 = U.f18691c;
            u7.getClass();
            i6 = u7.a(getClass()).e(this);
        } else {
            i6 = x6.e(this);
        }
        x(i6);
        return i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        U u6 = U.f18691c;
        u6.getClass();
        return u6.a(getClass()).g(this, (C2167v) obj);
    }

    public final void g(C2157k kVar) {
        U u6 = U.f18691c;
        u6.getClass();
        X a6 = u6.a(getClass());
        H h6 = kVar.f18748d;
        if (h6 == null) {
            h6 = new H(kVar);
        }
        a6.h(this, h6);
    }

    public final int hashCode() {
        if (p()) {
            U u6 = U.f18691c;
            u6.getClass();
            return u6.a(getClass()).i(this);
        }
        if (this.memoizedHashCode == 0) {
            U u7 = U.f18691c;
            u7.getClass();
            this.memoizedHashCode = u7.a(getClass()).i(this);
        }
        return this.memoizedHashCode;
    }

    public final C2165t i() {
        return (C2165t) j(5);
    }

    public abstract Object j(int i6);

    /* renamed from: l */
    public final C2167v a() {
        return (C2167v) j(6);
    }

    public final T m() {
        return (T) j(7);
    }

    public final boolean p() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0) {
            return true;
        }
        return false;
    }

    public final void q() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    /* renamed from: r */
    public final C2165t d() {
        return (C2165t) j(5);
    }

    public final C2167v s() {
        return (C2167v) j(4);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = N.f18671a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        N.c(this, sb, 0);
        return sb.toString();
    }

    public final void x(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        throw new IllegalStateException(C2477s.c(i6, "serialized size must be non-negative, was "));
    }

    public final C2165t y() {
        C2165t tVar = (C2165t) j(5);
        tVar.f(this);
        return tVar;
    }
}
