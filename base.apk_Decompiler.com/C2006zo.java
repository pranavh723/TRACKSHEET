package com.google.android.gms.internal.ads;

import M1.e1;
import android.os.Bundle;
import android.text.TextUtils;
import i2.y;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.zo  reason: case insensitive filesystem */
public final class C2006zo implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final e1 f18071a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18072b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f18073c;

    /* renamed from: d  reason: collision with root package name */
    public final String f18074d;

    /* renamed from: e  reason: collision with root package name */
    public final float f18075e;

    /* renamed from: f  reason: collision with root package name */
    public final int f18076f;

    /* renamed from: g  reason: collision with root package name */
    public final int f18077g;

    /* renamed from: h  reason: collision with root package name */
    public final String f18078h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f18079i;

    public C2006zo(e1 e1Var, String str, boolean z3, String str2, float f6, int i6, int i7, String str3, boolean z6) {
        y.i("the adSize must not be null", e1Var);
        this.f18071a = e1Var;
        this.f18072b = str;
        this.f18073c = z3;
        this.f18074d = str2;
        this.f18075e = f6;
        this.f18076f = i6;
        this.f18077g = i7;
        this.f18078h = str3;
        this.f18079i = z6;
    }

    public final void a(Bundle bundle) {
        boolean z3;
        boolean z6;
        e1 e1Var = this.f18071a;
        if (e1Var.f2972v == -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        J7.Y(bundle, "smart_w", "full", z3);
        int i6 = e1Var.f2969s;
        if (i6 == -2) {
            z6 = true;
        } else {
            z6 = false;
        }
        J7.Y(bundle, "smart_h", "auto", z6);
        J7.b0(bundle, "ene", true, e1Var.f2963A);
        J7.Y(bundle, "rafmt", "102", e1Var.f2966D);
        J7.Y(bundle, "rafmt", "103", e1Var.E);
        J7.Y(bundle, "rafmt", "105", e1Var.f2967F);
        J7.b0(bundle, "inline_adaptive_slot", true, this.f18079i);
        J7.b0(bundle, "interscroller_slot", true, e1Var.f2967F);
        J7.J("format", this.f18072b, bundle);
        J7.Y(bundle, "fluid", "height", this.f18073c);
        String str = this.f18074d;
        J7.Y(bundle, "sz", str, !TextUtils.isEmpty(str));
        bundle.putFloat("u_sd", this.f18075e);
        bundle.putInt("sw", this.f18076f);
        bundle.putInt("sh", this.f18077g);
        String str2 = this.f18078h;
        J7.Y(bundle, "sc", str2, true ^ TextUtils.isEmpty(str2));
        ArrayList arrayList = new ArrayList();
        e1[] e1VarArr = e1Var.f2974x;
        if (e1VarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", i6);
            bundle2.putInt("width", e1Var.f2972v);
            bundle2.putBoolean("is_fluid_height", e1Var.f2976z);
            arrayList.add(bundle2);
        } else {
            for (e1 e1Var2 : e1VarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", e1Var2.f2976z);
                bundle3.putInt("height", e1Var2.f2969s);
                bundle3.putInt("width", e1Var2.f2972v);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }

    public final /* synthetic */ void k(Object obj) {
        a(((C1384lh) obj).f15078b);
    }

    public final /* synthetic */ void p(Object obj) {
        a(((C1384lh) obj).f15077a);
    }
}
