package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Collections;

/* renamed from: com.google.android.gms.internal.ads.us  reason: case insensitive filesystem */
public final class C1790us {

    /* renamed from: d  reason: collision with root package name */
    public static final C1790us f17107d;

    /* renamed from: a  reason: collision with root package name */
    public WeakReference f17108a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f17109b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f17110c;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.google.android.gms.internal.ads.us] */
    static {
        ? obj = new Object();
        obj.f17109b = false;
        obj.f17110c = false;
        f17107d = obj;
    }

    public final void a(boolean z3, boolean z6) {
        boolean z7;
        boolean z8;
        boolean z9;
        String str;
        if (z6 || z3) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (this.f17110c || this.f17109b) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z7 != z8) {
            for (C1133fs fsVar : Collections.unmodifiableCollection(C1483ns.f15461c.f15462a)) {
                C1834vs vsVar = fsVar.f14211d;
                if (z6 || z3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (vsVar.f17306b.get() != null) {
                    if (true != z9) {
                        str = "unlocked";
                    } else {
                        str = "locked";
                    }
                    I7.z(vsVar.a(), "setDeviceLockState", str);
                }
            }
        }
    }
}
