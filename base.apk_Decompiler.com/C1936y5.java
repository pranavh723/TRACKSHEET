package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.google.android.gms.internal.ads.y5  reason: case insensitive filesystem */
public final class C1936y5 {

    /* renamed from: a  reason: collision with root package name */
    public final C1191h5 f17702a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17703b;

    /* renamed from: c  reason: collision with root package name */
    public final String f17704c;

    /* renamed from: d  reason: collision with root package name */
    public volatile Method f17705d = null;

    /* renamed from: e  reason: collision with root package name */
    public final Class[] f17706e;

    /* renamed from: f  reason: collision with root package name */
    public final CountDownLatch f17707f = new CountDownLatch(1);

    public C1936y5(C1191h5 h5Var, String str, String str2, Class... clsArr) {
        this.f17702a = h5Var;
        this.f17703b = str;
        this.f17704c = str2;
        this.f17706e = clsArr;
        h5Var.f14369b.submit(new O4(3, (Object) this));
    }
}
