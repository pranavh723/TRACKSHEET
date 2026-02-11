package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.rB  reason: case insensitive filesystem */
public final class C1634rB {

    /* renamed from: a  reason: collision with root package name */
    public static volatile C1634rB f16231a;

    /* renamed from: b  reason: collision with root package name */
    public static final C1634rB f16232b;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.rB, java.lang.Object] */
    static {
        ? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        f16232b = obj;
    }

    public static C1634rB a() {
        YB yb = YB.f12805c;
        return f16232b;
    }

    public static C1634rB b() {
        C1634rB rBVar = f16231a;
        if (rBVar != null) {
            return rBVar;
        }
        synchronized (C1634rB.class) {
            try {
                C1634rB rBVar2 = f16231a;
                if (rBVar2 != null) {
                    return rBVar2;
                }
                YB yb = YB.f12805c;
                C1634rB j = C1766uB.j();
                f16231a = j;
                return j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
