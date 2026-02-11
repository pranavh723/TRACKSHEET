package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import n.C2477s;

/* renamed from: androidx.datastore.preferences.protobuf.w  reason: case insensitive filesystem */
public abstract class C0532w extends C0511a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, C0532w> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected d0 unknownFields = d0.f7690f;

    public C0532w() {
        this.memoizedHashCode = 0;
    }

    public static C0532w d(Class cls) {
        C0532w wVar = defaultInstanceMap.get(cls);
        if (wVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                wVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException("Class initialization cannot fail.", e4);
            }
        }
        if (wVar != null) {
            return wVar;
        }
        C0532w wVar2 = (C0532w) ((C0532w) j0.d(cls)).c(6);
        if (wVar2 != null) {
            defaultInstanceMap.put(cls, wVar2);
            return wVar2;
        }
        throw new IllegalStateException();
    }

    public static Object e(Method method, C0511a aVar, Object... objArr) {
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

    public static final boolean f(C0532w wVar, boolean z3) {
        byte byteValue = ((Byte) wVar.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        T t4 = T.f7654c;
        t4.getClass();
        boolean c2 = t4.a(wVar.getClass()).c(wVar);
        if (z3) {
            wVar.c(2);
        }
        return c2;
    }

    public static void j(Class cls, C0532w wVar) {
        wVar.h();
        defaultInstanceMap.put(cls, wVar);
    }

    public final int a(W w6) {
        int i6;
        int i7;
        if (g()) {
            if (w6 == null) {
                T t4 = T.f7654c;
                t4.getClass();
                i7 = t4.a(getClass()).i(this);
            } else {
                i7 = w6.i(this);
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
        if (w6 == null) {
            T t6 = T.f7654c;
            t6.getClass();
            i6 = t6.a(getClass()).i(this);
        } else {
            i6 = w6.i(this);
        }
        k(i6);
        return i6;
    }

    public final void b(C0523m mVar) {
        T t4 = T.f7654c;
        t4.getClass();
        W a6 = t4.a(getClass());
        F f6 = mVar.f7736c;
        if (f6 == null) {
            f6 = new F(mVar);
        }
        a6.e(this, f6);
    }

    public abstract Object c(int i6);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        T t4 = T.f7654c;
        t4.getClass();
        return t4.a(getClass()).g(this, (C0532w) obj);
    }

    public final boolean g() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0) {
            return true;
        }
        return false;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            T t4 = T.f7654c;
            t4.getClass();
            return t4.a(getClass()).f(this);
        }
        if (this.memoizedHashCode == 0) {
            T t6 = T.f7654c;
            t6.getClass();
            this.memoizedHashCode = t6.a(getClass()).f(this);
        }
        return this.memoizedHashCode;
    }

    public final C0532w i() {
        return (C0532w) c(4);
    }

    public final void k(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        throw new IllegalStateException(C2477s.c(i6, "serialized size must be non-negative, was "));
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = M.f7634a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        M.c(this, sb, 0);
        return sb.toString();
    }
}
