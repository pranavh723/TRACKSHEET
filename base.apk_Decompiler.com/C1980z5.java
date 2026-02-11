package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.ads.z5  reason: case insensitive filesystem */
public abstract class C1980z5 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final C1191h5 f17966a;

    /* renamed from: b  reason: collision with root package name */
    public final String f17967b;

    /* renamed from: c  reason: collision with root package name */
    public final String f17968c;

    /* renamed from: d  reason: collision with root package name */
    public final C1190h4 f17969d;

    /* renamed from: e  reason: collision with root package name */
    public Method f17970e;

    /* renamed from: f  reason: collision with root package name */
    public final int f17971f;

    /* renamed from: g  reason: collision with root package name */
    public final int f17972g;

    public C1980z5(C1191h5 h5Var, String str, String str2, C1190h4 h4Var, int i6, int i7) {
        this.f17966a = h5Var;
        this.f17967b = str;
        this.f17968c = str2;
        this.f17969d = h4Var;
        this.f17971f = i6;
        this.f17972g = i7;
    }

    public abstract void a();

    public final Object call() {
        int i6;
        C1191h5 h5Var = this.f17966a;
        try {
            long nanoTime = System.nanoTime();
            Method d6 = h5Var.d(this.f17967b, this.f17968c);
            this.f17970e = d6;
            if (d6 == null) {
                return null;
            }
            a();
            Q4 q42 = h5Var.f14377k;
            if (q42 == null || (i6 = this.f17971f) == Integer.MIN_VALUE) {
                return null;
            }
            q42.a(this.f17972g, i6, (System.nanoTime() - nanoTime) / 1000, (String) null, (Exception) null);
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }
}
