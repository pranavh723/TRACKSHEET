package com.google.android.gms.internal.ads;

import P1.C0341j;
import Q1.a;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.gh  reason: case insensitive filesystem */
public final /* synthetic */ class C1166gh implements Pt {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14286a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f14287b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f14288c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f14289d;

    public /* synthetic */ C1166gh(Object obj, Object obj2, Object obj3, int i6) {
        this.f14286a = i6;
        this.f14287b = obj;
        this.f14288c = obj2;
        this.f14289d = obj3;
    }

    public final Object apply(Object obj) {
        switch (this.f14286a) {
            case 0:
                C1700sq sqVar = (C1700sq) obj;
                C0341j jVar = new C0341j((Context) this.f14287b);
                jVar.f4557c = sqVar.f16573B;
                jVar.f4560f = sqVar.f16574C.toString();
                jVar.f4559e = ((a) this.f14288c).f5011r;
                jVar.f4558d = ((Dq) this.f14289d).f9376f;
                return jVar;
            case 1:
                C0767Ke ke = (C0767Ke) this.f14287b;
                if (((C1700sq) this.f14288c).f16582M) {
                    ke.s0();
                }
                ke.O0();
                ke.onPause();
                return ((C1602qf) this.f14289d).U();
            case 2:
                C0767Ke ke2 = (C0767Ke) this.f14287b;
                if (((C1700sq) this.f14288c).f16582M) {
                    ke2.s0();
                }
                ke2.O0();
                ke2.onPause();
                return ((C1909xf) this.f14289d).U();
            default:
                C0767Ke ke3 = (C0767Ke) this.f14287b;
                if (((C1700sq) this.f14288c).f16582M) {
                    ke3.s0();
                }
                ke3.O0();
                ke3.onPause();
                return ((C1997zf) this.f14289d).U();
        }
    }
}
