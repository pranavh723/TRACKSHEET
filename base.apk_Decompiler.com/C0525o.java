package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.o  reason: case insensitive filesystem */
public final class C0525o {

    /* renamed from: a  reason: collision with root package name */
    public static volatile C0525o f7743a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0525o f7744b;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.datastore.preferences.protobuf.o, java.lang.Object] */
    static {
        ? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        f7744b = obj;
    }

    public static C0525o a() {
        C0525o oVar;
        T t4 = T.f7654c;
        C0525o oVar2 = f7743a;
        if (oVar2 != null) {
            return oVar2;
        }
        synchronized (C0525o.class) {
            try {
                oVar = f7743a;
                if (oVar == null) {
                    Class cls = C0524n.f7742a;
                    C0525o oVar3 = null;
                    if (cls != null) {
                        try {
                            oVar3 = (C0525o) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke((Object) null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    if (oVar3 != null) {
                        oVar = oVar3;
                    } else {
                        oVar = f7744b;
                    }
                    f7743a = oVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }
}
