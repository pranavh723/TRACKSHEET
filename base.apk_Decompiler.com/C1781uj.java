package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.F;
import P1.K;
import io.flutter.Build;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;

/* renamed from: com.google.android.gms.internal.ads.uj  reason: case insensitive filesystem */
public final class C1781uj implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17057a;

    public /* synthetic */ C1781uj(int i6) {
        this.f17057a = i6;
    }

    public final Object e() {
        switch (this.f17057a) {
            case 0:
                return new C1260io();
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return new C1694sk();
            case 5:
                return new Object();
            case 6:
                return new Jk();
            case 7:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new Mk(cd);
            case 8:
                return new Pk(11, 12, 1007);
            case 9:
                return new Pk(19, 20, 1008);
            case 10:
                return new Pk(13, 14, 1004);
            case 11:
                return new Pk(1001, 1002, 1003);
            case 12:
                return new Pk(15, 16, 1005);
            case 13:
                return new Pk(17, 18, 1006);
            case 14:
                return new Zk(C1350kr.SIGNALS, "ttc");
            case 15:
                return new Zk(C1350kr.PRELOADED_LOADER, "t_load_as");
            case 16:
                return new C1695sl();
            case 17:
                K k5 = m.f2706B.f2710c;
                String uuid = UUID.randomUUID().toString();
                I7.A(uuid);
                return uuid;
            case 18:
                return new C1740tm();
            case 19:
                C0710Cd cd2 = C0724Ed.f9481a;
                I7.A(cd2);
                return new Xn(cd2);
            case 20:
                return new Object();
            case 21:
                return new Do();
            case Build.API_LEVELS.API_22 /*22*/:
                C0710Cd cd3 = C0724Ed.f9481a;
                I7.A(cd3);
                return new To(cd3, 0);
            case Build.API_LEVELS.API_23 /*23*/:
                Object arrayList = new ArrayList();
                D7 d7 = H7.vb;
                r rVar = r.f3035d;
                if (!((String) rVar.f3038c.a(d7)).isEmpty()) {
                    arrayList = Arrays.asList(((String) rVar.f3038c.a(d7)).split(","));
                }
                I7.A(arrayList);
                return arrayList;
            case 24:
                C0710Cd cd4 = C0724Ed.f9481a;
                I7.A(cd4);
                return new To(cd4, 1);
            case Build.API_LEVELS.API_25 /*25*/:
                C0710Cd cd5 = C0724Ed.f9481a;
                I7.A(cd5);
                return new To(cd5, 2);
            case Build.API_LEVELS.API_26 /*26*/:
                C0710Cd cd6 = C0724Ed.f9481a;
                I7.A(cd6);
                return new To(cd6, 4);
            case Build.API_LEVELS.API_27 /*27*/:
                return new Object();
            case Build.API_LEVELS.API_28 /*28*/:
                return new Object();
            default:
                Object obj = new Object();
                try {
                    Xw.a();
                } catch (GeneralSecurityException e4) {
                    F.m("Failed to Configure Aead. ".concat(e4.toString()));
                    m.f2706B.f2714g.h("CryptoUtils.registerAead", e4);
                }
                return obj;
        }
    }
}
