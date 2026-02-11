package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0159q;
import M1.r;
import android.content.Intent;
import android.net.Uri;
import io.flutter.Build;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Set;

public final class P5 implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11310a;

    public /* synthetic */ P5(int i6) {
        this.f11310a = i6;
    }

    /* JADX WARNING: type inference failed for: r0v20, types: [com.google.android.gms.internal.ads.fi, java.lang.Object] */
    public final Object e() {
        switch (this.f11310a) {
            case 0:
                return new Object();
            case 1:
                return m.f2706B.f2714g;
            case 2:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setPackage("com.android.vending");
                intent.setData(Uri.parse("https://play.google.com/d"));
                return intent;
            case 3:
                String str = C0159q.f3029f.f3032c;
                I7.A(str);
                return str;
            case 4:
                return new ArrayDeque();
            case 5:
                return new C1712t1(28);
            case 6:
                return new C1509oa(9);
            case 7:
                return new C1509oa(12);
            case 8:
                return m.f2706B.f2730x;
            case 9:
                return new Object();
            case 10:
                return A6.APP_OPEN;
            case 11:
                return "app_open_ad";
            case 12:
                return A6.BANNER;
            case 13:
                return "banner";
            case 14:
                return new C0946bh();
            case 15:
                return new Zh();
            case 16:
                ? obj = new Object();
                D7 d7 = H7.f10052j1;
                r rVar = r.f3035d;
                obj.f14176r = ((Integer) rVar.f3038c.a(d7)).intValue();
                obj.f14177s = ((Integer) rVar.f3038c.a(H7.yc)).intValue();
                return obj;
            case 17:
                Set set = Collections.EMPTY_SET;
                I7.A(set);
                return set;
            case 18:
                Set set2 = Collections.EMPTY_SET;
                I7.A(set2);
                return set2;
            case 19:
                Set set3 = Collections.EMPTY_SET;
                I7.A(set3);
                return set3;
            case 20:
                Set set4 = Collections.EMPTY_SET;
                I7.A(set4);
                return set4;
            case 21:
                Set set5 = Collections.EMPTY_SET;
                I7.A(set5);
                return set5;
            case Build.API_LEVELS.API_22 /*22*/:
                Set set6 = Collections.EMPTY_SET;
                I7.A(set6);
                return set6;
            case Build.API_LEVELS.API_23 /*23*/:
                Set set7 = Collections.EMPTY_SET;
                I7.A(set7);
                return set7;
            case 24:
                return new Object();
            case Build.API_LEVELS.API_25 /*25*/:
                return A6.INTERSTITIAL;
            case Build.API_LEVELS.API_26 /*26*/:
                return "interstitial";
            case Build.API_LEVELS.API_27 /*27*/:
                return A6.AD_LOADER;
            case Build.API_LEVELS.API_28 /*28*/:
                return "native";
            default:
                return null;
        }
    }

    public P5(C1473ni niVar) {
        this.f11310a = 18;
    }
}
