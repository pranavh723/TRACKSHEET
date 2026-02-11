package com.google.android.gms.internal.ads;

import A.j;
import N2.c;
import Q1.a;
import android.content.Context;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.pk  reason: case insensitive filesystem */
public final class C1563pk {

    /* renamed from: a  reason: collision with root package name */
    public final C1299jk f15955a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final j f15956b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f15957c;

    /* renamed from: d  reason: collision with root package name */
    public final Yk f15958d;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f15959e;

    /* renamed from: f  reason: collision with root package name */
    public final T4 f15960f;

    /* renamed from: g  reason: collision with root package name */
    public final a f15961g;

    /* renamed from: h  reason: collision with root package name */
    public final C1720t9 f15962h = new C1720t9();

    /* renamed from: i  reason: collision with root package name */
    public final C2004zm f15963i;
    public final Qr j;

    /* renamed from: k  reason: collision with root package name */
    public final Em f15964k;

    /* renamed from: l  reason: collision with root package name */
    public final Eq f15965l;

    /* renamed from: m  reason: collision with root package name */
    public Xv f15966m;

    /* JADX WARNING: type inference failed for: r0v5, types: [com.google.android.gms.internal.ads.jk, java.lang.Object] */
    public C1563pk(C1475nk nkVar) {
        this.f15957c = nkVar.f15422b;
        this.f15959e = nkVar.f15425e;
        this.f15960f = nkVar.f15426f;
        this.f15961g = nkVar.f15427g;
        this.f15956b = nkVar.f15421a;
        this.f15963i = nkVar.f15424d;
        this.j = nkVar.f15428h;
        this.f15958d = nkVar.f15423c;
        this.f15964k = nkVar.f15429i;
        this.f15965l = nkVar.j;
    }

    public final synchronized c a(String str, JSONObject jSONObject) {
        Xv xv = this.f15966m;
        if (xv == null) {
            return C1662rw.f16339s;
        }
        return C7.E0(xv, new C0818Rg(this, str, jSONObject, 1), this.f15959e);
    }

    public final synchronized void b(Map map) {
        Xv xv = this.f15966m;
        if (xv != null) {
            C1528ot otVar = new C1528ot(18, (Object) map);
            xv.a(new C1575pw(0, xv, otVar), this.f15959e);
        }
    }

    public final synchronized void c(String str, C1852w9 w9Var) {
        Xv xv = this.f15966m;
        if (xv != null) {
            Xi xi = new Xi(20, (Object) str, (Object) w9Var);
            xv.a(new C1575pw(0, xv, xi), this.f15959e);
        }
    }

    public final synchronized void d(String str, C1852w9 w9Var) {
        Xv xv = this.f15966m;
        if (xv != null) {
            C0841Vb vb = new C0841Vb(20, str, w9Var);
            xv.a(new C1575pw(0, xv, vb), this.f15959e);
        }
    }
}
