package com.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.protobuf.u  reason: case insensitive filesystem */
public final class C2218u {

    /* renamed from: a  reason: collision with root package name */
    public static volatile C2218u f19126a;

    /* renamed from: b  reason: collision with root package name */
    public static final C2218u f19127b;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.google.protobuf.u] */
    static {
        ? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        f19127b = obj;
    }

    public static C2218u a() {
        C2218u uVar;
        C2218u uVar2 = f19126a;
        if (uVar2 != null) {
            return uVar2;
        }
        synchronized (C2218u.class) {
            try {
                uVar = f19126a;
                if (uVar == null) {
                    Class cls = C2216t.f19118a;
                    C2218u uVar3 = null;
                    if (cls != null) {
                        try {
                            uVar3 = (C2218u) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke((Object) null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    if (uVar3 != null) {
                        uVar = uVar3;
                    } else {
                        uVar = f19127b;
                    }
                    f19126a = uVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }
}
