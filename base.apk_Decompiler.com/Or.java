package com.google.android.gms.internal.ads;

import M1.r;
import Q1.a;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m2.C2399a;

public final class Or {

    /* renamed from: a  reason: collision with root package name */
    public final Cn f11256a;

    /* renamed from: b  reason: collision with root package name */
    public final String f11257b;

    /* renamed from: c  reason: collision with root package name */
    public final String f11258c;

    /* renamed from: d  reason: collision with root package name */
    public final String f11259d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f11260e;

    /* renamed from: f  reason: collision with root package name */
    public final C2008zq f11261f;

    /* renamed from: g  reason: collision with root package name */
    public final Aq f11262g;

    /* renamed from: h  reason: collision with root package name */
    public final C2399a f11263h;

    /* renamed from: i  reason: collision with root package name */
    public final T4 f11264i;

    public Or(Cn cn, a aVar, String str, String str2, Context context, C2008zq zqVar, Aq aq, C2399a aVar2, T4 t4) {
        this.f11256a = cn;
        this.f11257b = aVar.f5011r;
        this.f11258c = str;
        this.f11259d = str2;
        this.f11260e = context;
        this.f11261f = zqVar;
        this.f11262g = aq;
        this.f11263h = aVar2;
        this.f11264i = t4;
    }

    public static String a(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    public final ArrayList b(C1964yq yqVar, C1700sq sqVar, List list) {
        return c(yqVar, sqVar, false, "", "", list);
    }

    public final ArrayList c(C1964yq yqVar, C1700sq sqVar, boolean z3, String str, String str2, List list) {
        String str3;
        long j;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            boolean z6 = true;
            if (true != z3) {
                str3 = "0";
            } else {
                str3 = "1";
            }
            String a6 = a(a(a((String) it.next(), "@gw_adlocid@", ((Dq) yqVar.f17900a.f14604s).f9376f), "@gw_adnetrefresh@", str3), "@gw_sdkver@", this.f11257b);
            if (sqVar != null) {
                a6 = J7.I(a(a(a(a6, "@gw_qdata@", sqVar.f16640y), "@gw_adnetid@", sqVar.f16638x), "@gw_allocid@", sqVar.f16636w), this.f11260e, sqVar.f16591W, sqVar.f16637w0);
            }
            Cn cn = this.f11256a;
            String a7 = a(a6, "@gw_adnetstatus@", cn.b());
            synchronized (cn) {
                j = cn.f9226h;
            }
            String a8 = a(a(a(a7, "@gw_ttr@", Long.toString(j, 10)), "@gw_seqnum@", this.f11258c), "@gw_sessid@", this.f11259d);
            boolean z7 = false;
            if (((Boolean) r.f3035d.f3038c.a(H7.f9826A3)).booleanValue() && !TextUtils.isEmpty(str)) {
                z7 = true;
            }
            boolean isEmpty = TextUtils.isEmpty(str2);
            boolean z8 = !isEmpty;
            if (z7) {
                z6 = z8;
            } else if (isEmpty) {
                arrayList.add(a8);
            }
            if (this.f11264i.c(Uri.parse(a8))) {
                Uri.Builder buildUpon = Uri.parse(a8).buildUpon();
                if (z7) {
                    buildUpon = buildUpon.appendQueryParameter("ms", str);
                }
                if (z6) {
                    buildUpon = buildUpon.appendQueryParameter("attok", str2);
                }
                a8 = buildUpon.build().toString();
            }
            arrayList.add(a8);
        }
        return arrayList;
    }
}
