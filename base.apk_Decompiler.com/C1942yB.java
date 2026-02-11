package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0520j;
import androidx.datastore.preferences.protobuf.C0521k;
import androidx.glance.appwidget.protobuf.C0571d;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.yB  reason: case insensitive filesystem */
public abstract class C1942yB extends C0976cB {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static Map<Class<?>, C1942yB> zzc = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzd = -1;
    protected C1198hC zzt = C1198hC.f14393f;

    public C1942yB() {
        this.zzq = 0;
    }

    public static Object i(Method method, C0976cB cBVar, Object... objArr) {
        try {
            return method.invoke(cBVar, objArr);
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

    public static void k(Class cls, C1942yB yBVar) {
        yBVar.j();
        zzc.put(cls, yBVar);
    }

    public static C1942yB m(Class cls) {
        C1942yB yBVar = zzc.get(cls);
        if (yBVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                yBVar = zzc.get(cls);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException("Class initialization cannot fail.", e4);
            }
        }
        if (yBVar != null) {
            return yBVar;
        }
        C1942yB yBVar2 = (C1942yB) ((C1942yB) C1460nC.h(cls)).s(6, (C1942yB) null);
        if (yBVar2 != null) {
            zzc.put(cls, yBVar2);
            return yBVar2;
        }
        throw new IllegalStateException();
    }

    public static C1942yB o(C1942yB yBVar, C1283jB jBVar, C1634rB rBVar) {
        C0520j q6 = jBVar.q();
        C1942yB p6 = p(yBVar, q6, rBVar);
        q6.b0();
        t(p6);
        return p6;
    }

    public static C1942yB p(C1942yB yBVar, C0520j jVar, C1634rB rBVar) {
        C1942yB n6 = yBVar.n();
        try {
            C1066eC a6 = YB.f12805c.a(n6.getClass());
            C0521k kVar = (C0521k) jVar.f7720b;
            if (kVar == null) {
                kVar = new C0521k(jVar, (byte) 0);
            }
            a6.i(n6, kVar, rBVar);
            a6.a(n6);
            return n6;
        } catch (IB e4) {
            if (e4.f10261r) {
                throw new IOException(e4.getMessage(), e4);
            }
            throw e4;
        } catch (C1154gC e6) {
            throw new IOException(e6.getMessage());
        } catch (IOException e7) {
            if (e7.getCause() instanceof IB) {
                throw ((IB) e7.getCause());
            }
            throw new IOException(e7.getMessage(), e7);
        } catch (RuntimeException e8) {
            if (e8.getCause() instanceof IB) {
                throw ((IB) e8.getCause());
            }
            throw e8;
        }
    }

    public static void t(C1942yB yBVar) {
        if (yBVar != null && !v(yBVar, true)) {
            throw new IOException(new C1154gC().getMessage());
        }
    }

    public static C1942yB u(C1942yB yBVar, byte[] bArr, int i6, C1634rB rBVar) {
        if (i6 == 0) {
            return yBVar;
        }
        C1942yB n6 = yBVar.n();
        try {
            C1066eC a6 = YB.f12805c.a(n6.getClass());
            a6.h(n6, bArr, 0, i6, new C0571d(rBVar));
            a6.a(n6);
            return n6;
        } catch (IB e4) {
            IB ib = e4;
            if (ib.f10261r) {
                throw new IOException(ib.getMessage(), ib);
            }
            throw ib;
        } catch (C1154gC e6) {
            throw new IOException(e6.getMessage());
        } catch (IOException e7) {
            IOException iOException = e7;
            if (iOException.getCause() instanceof IB) {
                throw ((IB) iOException.getCause());
            }
            throw new IOException(iOException.getMessage(), iOException);
        } catch (IndexOutOfBoundsException unused) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static final boolean v(C1942yB yBVar, boolean z3) {
        C1942yB yBVar2 = null;
        byte byteValue = ((Byte) yBVar.s(1, (C1942yB) null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean g6 = YB.f12805c.a(yBVar.getClass()).g(yBVar);
        if (z3) {
            if (true == g6) {
                yBVar2 = yBVar;
            }
            yBVar.s(2, yBVar2);
        }
        return g6;
    }

    public final int a(C1066eC eCVar) {
        int i6;
        int i7;
        if (r()) {
            if (eCVar == null) {
                i7 = YB.f12805c.a(getClass()).d(this);
            } else {
                i7 = eCVar.d(this);
            }
            if (i7 >= 0) {
                return i7;
            }
            throw new IllegalStateException(C2477s.c(i7, "serialized size must be non-negative, was "));
        }
        int i8 = this.zzd;
        if ((i8 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i8 & Integer.MAX_VALUE;
        }
        if (eCVar == null) {
            i6 = YB.f12805c.a(getClass()).d(this);
        } else {
            i6 = eCVar.d(this);
        }
        f(i6);
        return i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return YB.f12805c.a(getClass()).f(this, (C1942yB) obj);
    }

    public final void f(int i6) {
        if (i6 >= 0) {
            this.zzd = i6 | (this.zzd & zza);
            return;
        }
        throw new IllegalStateException(C2477s.c(i6, "serialized size must be non-negative, was "));
    }

    public final C1854wB g() {
        return (C1854wB) s(5, (C1942yB) null);
    }

    public final VB h() {
        return (VB) s(7, (C1942yB) null);
    }

    public final int hashCode() {
        if (r()) {
            return YB.f12805c.a(getClass()).e(this);
        }
        if (this.zzq == 0) {
            this.zzq = YB.f12805c.a(getClass()).e(this);
        }
        return this.zzq;
    }

    public final void j() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final C1854wB l() {
        C1854wB wBVar = (C1854wB) s(5, (C1942yB) null);
        if (wBVar.f17337r.equals(this)) {
            return wBVar;
        }
        wBVar.d();
        C1942yB yBVar = wBVar.f17338s;
        YB.f12805c.a(yBVar.getClass()).c(yBVar, this);
        return wBVar;
    }

    public final C1942yB n() {
        return (C1942yB) s(4, (C1942yB) null);
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, com.google.android.gms.internal.ads.Wt] */
    public final void q(C1591qB qBVar) {
        C1066eC a6 = YB.f12805c.a(getClass());
        Wt wt = qBVar.f16055c;
        Wt wt2 = wt;
        if (wt == null) {
            ? obj = new Object();
            Charset charset = GB.f9722a;
            obj.f12653r = qBVar;
            qBVar.f16055c = obj;
            wt2 = obj;
        }
        a6.j(this, wt2);
    }

    public final boolean r() {
        return (this.zzd & zza) != 0;
    }

    public abstract Object s(int i6, C1942yB yBVar);

    public final String toString() {
        String obj = super.toString();
        char[] cArr = RB.f11618a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        RB.c(this, sb, 0);
        return sb.toString();
    }
}
