package com.google.android.gms.internal.ads;

import N0.h;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.ne  reason: case insensitive filesystem */
public final class C1469ne implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15386r = 2;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f15387s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f15388t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f15389u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f15390v;

    public C1469ne(C1513oe oeVar, String str, String str2, int i6) {
        this.f15388t = str;
        this.f15389u = str2;
        this.f15387s = i6;
        this.f15390v = oeVar;
    }

    public final void run() {
        switch (this.f15386r) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("event", "precacheComplete");
                hashMap.put("src", (String) this.f15388t);
                hashMap.put("cachedSrc", (String) this.f15389u);
                hashMap.put("totalBytes", Integer.toString(this.f15387s));
                C1513oe.i((C1513oe) this.f15390v, hashMap);
                return;
            case 1:
                ((C0865Ye) this.f15388t).B((View) this.f15389u, (C0849Wc) this.f15390v, this.f15387s - 1);
                return;
            default:
                Ht ht = (Ht) this.f15388t;
                Dt dt = (Dt) this.f15389u;
                int i6 = this.f15387s;
                h hVar = (h) this.f15390v;
                try {
                    C0862Yb yb = ht.f10225a;
                    if (yb != null) {
                        C1967yt ytVar = (C1967yt) yb.f12871A;
                        if (ytVar != null) {
                            String str = ht.f10226b;
                            Bundle bundle = new Bundle();
                            bundle.putString("callerPackage", str);
                            bundle.putInt("displayMode", i6);
                            Ht.b(dt.f9390a, new Et(0, bundle));
                            Ht.b(dt.f9391b, new Et(5, bundle));
                            Gt gt = new Gt(ht, hVar);
                            C1879wt wtVar = (C1879wt) ytVar;
                            Parcel R6 = wtVar.R();
                            F5.c(R6, bundle);
                            F5.e(R6, gt);
                            wtVar.p3(R6, 3);
                            return;
                        }
                        return;
                    }
                    throw null;
                } catch (RemoteException e4) {
                    Ht.f10223c.c(e4, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(i6), ht.f10226b);
                    return;
                }
        }
    }

    public /* synthetic */ C1469ne(C0865Ye ye, View view, C0849Wc wc, int i6) {
        this.f15388t = ye;
        this.f15389u = view;
        this.f15390v = wc;
        this.f15387s = i6;
    }

    public /* synthetic */ C1469ne(Ht ht, Dt dt, int i6, h hVar) {
        this.f15388t = ht;
        this.f15389u = dt;
        this.f15387s = i6;
        this.f15390v = hVar;
    }
}
