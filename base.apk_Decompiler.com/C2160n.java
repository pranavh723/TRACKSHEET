package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.crypto.tink.shaded.protobuf.n  reason: case insensitive filesystem */
public final class C2160n {

    /* renamed from: a  reason: collision with root package name */
    public static volatile C2160n f18754a;

    /* renamed from: b  reason: collision with root package name */
    public static final C2160n f18755b;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.n, java.lang.Object] */
    static {
        ? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        f18755b = obj;
    }

    public static C2160n a() {
        C2160n nVar;
        U u6 = U.f18691c;
        C2160n nVar2 = f18754a;
        if (nVar2 != null) {
            return nVar2;
        }
        synchronized (C2160n.class) {
            try {
                nVar = f18754a;
                if (nVar == null) {
                    Class cls = C2159m.f18753a;
                    C2160n nVar3 = null;
                    if (cls != null) {
                        try {
                            nVar3 = (C2160n) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke((Object) null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    if (nVar3 != null) {
                        nVar = nVar3;
                    } else {
                        nVar = f18755b;
                    }
                    f18754a = nVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVar;
    }
}
