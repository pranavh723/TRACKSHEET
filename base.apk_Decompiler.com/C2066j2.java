package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.measurement.j2  reason: case insensitive filesystem */
public abstract class C2066j2 extends V1 {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected O2 zzc = O2.f18199f;

    public C2066j2() {
        this.zza = 0;
    }

    public static C2066j2 l(Class cls) {
        Map map = zzd;
        C2066j2 j2Var = (C2066j2) map.get(cls);
        if (j2Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                j2Var = (C2066j2) map.get(cls);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException("Class initialization cannot fail.", e4);
            }
        }
        if (j2Var != null) {
            return j2Var;
        }
        C2066j2 j2Var2 = (C2066j2) ((C2066j2) T2.d(cls)).o(6);
        if (j2Var2 != null) {
            map.put(cls, j2Var2);
            return j2Var2;
        }
        throw new IllegalStateException();
    }

    public static void m(Class cls, C2066j2 j2Var) {
        j2Var.f();
        zzd.put(cls, j2Var);
    }

    public static Object n(Method method, V1 v12, Object... objArr) {
        try {
            return method.invoke(v12, objArr);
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

    public final int b(K2 k22) {
        if (e()) {
            int d6 = k22.d(this);
            if (d6 >= 0) {
                return d6;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(d6).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(d6);
            throw new IllegalStateException(sb.toString());
        }
        int i6 = this.zzb & Integer.MAX_VALUE;
        if (i6 != Integer.MAX_VALUE) {
            return i6;
        }
        int d7 = k22.d(this);
        if (d7 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | d7;
            return d7;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(d7).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(d7);
        throw new IllegalStateException(sb2.toString());
    }

    public final void d(C2026b2 b2Var) {
        K2 a6 = H2.f18146c.a(getClass());
        C2135x2 x2Var = b2Var.f18328a;
        if (x2Var == null) {
            x2Var = new C2135x2(b2Var);
        }
        a6.g(this, x2Var);
    }

    public final boolean e() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return H2.f18146c.a(getClass()).e(this, (C2066j2) obj);
    }

    public final void f() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final void g() {
        H2.f18146c.a(getClass()).c(this);
        f();
    }

    public final C2061i2 h() {
        return (C2061i2) o(5);
    }

    public final int hashCode() {
        if (e()) {
            return H2.f18146c.a(getClass()).h(this);
        }
        int i6 = this.zza;
        if (i6 != 0) {
            return i6;
        }
        int h6 = H2.f18146c.a(getClass()).h(this);
        this.zza = h6;
        return h6;
    }

    public final C2061i2 i() {
        C2061i2 i2Var = (C2061i2) o(5);
        i2Var.f(this);
        return i2Var;
    }

    public final void j() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final int k() {
        if (e()) {
            int d6 = H2.f18146c.a(getClass()).d(this);
            if (d6 >= 0) {
                return d6;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(d6).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(d6);
            throw new IllegalStateException(sb.toString());
        }
        int i6 = this.zzb & Integer.MAX_VALUE;
        if (i6 != Integer.MAX_VALUE) {
            return i6;
        }
        int d7 = H2.f18146c.a(getClass()).d(this);
        if (d7 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | d7;
            return d7;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(d7).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(d7);
        throw new IllegalStateException(sb2.toString());
    }

    public abstract Object o(int i6);

    public final String toString() {
        String obj = super.toString();
        char[] cArr = C2.f18105a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        C2.b(this, sb, 0);
        return sb.toString();
    }
}
