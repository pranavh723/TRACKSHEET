package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import Q1.j;
import android.net.Uri;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.r9  reason: case insensitive filesystem */
public final /* synthetic */ class C1632r9 implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16229a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f16230b;

    public /* synthetic */ C1632r9(String str, int i6) {
        this.f16229a = i6;
        this.f16230b = str;
    }

    public final Object apply(Object obj) {
        String str = this.f16230b;
        switch (this.f16229a) {
            case 0:
                String str2 = (String) obj;
                C1676s9 s9Var = C1808v9.f17164a;
                if (str2 == null) {
                    return str;
                }
                if (((Boolean) C1238i8.f14526f.p()).booleanValue()) {
                    String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                    String host = Uri.parse(str).getHost();
                    int i6 = 0;
                    while (i6 < 3) {
                        if (!host.endsWith(strArr[i6])) {
                            i6++;
                        }
                    }
                    return str;
                }
                String str3 = (String) C1238i8.f14521a.p();
                String str4 = (String) C1238i8.f14522b.p();
                if (!TextUtils.isEmpty(str3)) {
                    str = str.replace(str3, str2);
                }
                if (TextUtils.isEmpty(str4)) {
                    return str;
                }
                Uri parse = Uri.parse(str);
                if (TextUtils.isEmpty(parse.getQueryParameter(str4))) {
                    return parse.buildUpon().appendQueryParameter(str4, str2).toString();
                }
                return str;
            case 1:
                Throwable th = (Throwable) obj;
                C1676s9 s9Var2 = C1808v9.f17164a;
                if (((Boolean) C1238i8.f14529i.p()).booleanValue()) {
                    m.f2706B.f2714g.h("prepareClickUrl.attestation2", th);
                }
                return str;
            case 2:
                return new Vj(str, (B8) obj);
            default:
                Throwable th2 = (Throwable) obj;
                Vo vo = C1392lp.f15113k;
                j.f("Error calling adapter: ".concat(String.valueOf(str)));
                if (((Boolean) r.f3035d.f3038c.a(H7.Hc)).booleanValue()) {
                    m.f2706B.f2714g.g("rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str)), th2);
                    return null;
                }
                m.f2706B.f2714g.h("rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str)), th2);
                return null;
        }
    }
}
