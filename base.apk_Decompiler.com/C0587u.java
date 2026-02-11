package androidx.glance.appwidget.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import n.C2477s;

/* renamed from: androidx.glance.appwidget.protobuf.u  reason: case insensitive filesystem */
public abstract class C0587u extends C0568a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, C0587u> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected X unknownFields = X.f8127f;

    public C0587u() {
        this.memoizedHashCode = 0;
    }

    public static C0587u c(Class cls) {
        C0587u uVar = defaultInstanceMap.get(cls);
        if (uVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                uVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException("Class initialization cannot fail.", e4);
            }
        }
        if (uVar != null) {
            return uVar;
        }
        C0587u uVar2 = (C0587u) ((C0587u) d0.b(cls)).b(6);
        if (uVar2 != null) {
            defaultInstanceMap.put(cls, uVar2);
            return uVar2;
        }
        throw new IllegalStateException();
    }

    public static Object d(Method method, C0568a aVar, Object... objArr) {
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

    public static final boolean e(C0587u uVar, boolean z3) {
        byte byteValue = ((Byte) uVar.b(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        S s6 = S.f8117c;
        s6.getClass();
        boolean c2 = s6.a(uVar.getClass()).c(uVar);
        if (z3) {
            uVar.b(2);
        }
        return c2;
    }

    public static void i(Class cls, C0587u uVar) {
        uVar.g();
        defaultInstanceMap.put(cls, uVar);
    }

    public final int a(U u6) {
        int i6;
        int i7;
        if (f()) {
            if (u6 == null) {
                S s6 = S.f8117c;
                s6.getClass();
                i7 = s6.a(getClass()).e(this);
            } else {
                i7 = u6.e(this);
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
        if (u6 == null) {
            S s7 = S.f8117c;
            s7.getClass();
            i6 = s7.a(getClass()).e(this);
        } else {
            i6 = u6.e(this);
        }
        j(i6);
        return i6;
    }

    public abstract Object b(int i6);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        S s6 = S.f8117c;
        s6.getClass();
        return s6.a(getClass()).i(this, (C0587u) obj);
    }

    public final boolean f() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0) {
            return true;
        }
        return false;
    }

    public final void g() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final C0587u h() {
        return (C0587u) b(4);
    }

    public final int hashCode() {
        if (f()) {
            S s6 = S.f8117c;
            s6.getClass();
            return s6.a(getClass()).h(this);
        }
        if (this.memoizedHashCode == 0) {
            S s7 = S.f8117c;
            s7.getClass();
            this.memoizedHashCode = s7.a(getClass()).h(this);
        }
        return this.memoizedHashCode;
    }

    public final void j(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        throw new IllegalStateException(C2477s.c(i6, "serialized size must be non-negative, was "));
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = L.f8098a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        L.c(this, sb, 0);
        return sb.toString();
    }
}
