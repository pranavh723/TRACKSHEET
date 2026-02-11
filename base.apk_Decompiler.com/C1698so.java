package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import Q1.a;
import android.content.Context;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.so  reason: case insensitive filesystem */
public final class C1698so implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16562a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f16563b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f16564c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f16565d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f16566e;

    public C1698so(Context context, C0710Cd cd, Dq dq, a aVar) {
        this.f16562a = 6;
        this.f16564c = context;
        this.f16565d = cd;
        this.f16563b = dq;
        this.f16566e = aVar;
    }

    public final int a() {
        switch (this.f16562a) {
            case 0:
                return 3;
            case 1:
                return 7;
            case 2:
                return 1;
            case 3:
                return 17;
            case 4:
                return 22;
            case 5:
                return 26;
            case 6:
                return 53;
            default:
                return 35;
        }
    }

    public final c e() {
        Co co;
        switch (this.f16562a) {
            case 0:
                H7.a((Context) this.f16564c);
                return ((C0710Cd) this.f16565d).b(new V4(7, this));
            case 1:
                return C7.C0(((Ro) this.f16565d).e(), new C1379lc(3, this), C0724Ed.f9487g);
            case 2:
                D7 d7 = H7.pb;
                r rVar = r.f3035d;
                boolean booleanValue = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
                Do doR = (Do) this.f16566e;
                if (booleanValue && (co = doR.f9369b) != null) {
                    return C7.t0(co);
                }
                D7 d72 = H7.f10115t1;
                F7 f7 = rVar.f3038c;
                if (C7.w((String) f7.a(d72)) || (!((Boolean) f7.a(d7)).booleanValue() && (doR.f9368a.get() || !((C1651rl) this.f16563b).f16284b))) {
                    return C7.t0(new Co(0, new Bundle()));
                }
                doR.f9368a.set(true);
                return ((C0710Cd) this.f16565d).b(new V4(9, this));
            case 3:
                return ((C0710Cd) this.f16565d).b(new V4(15, this));
            case 4:
                return ((C0710Cd) this.f16565d).b(new V4(19, this));
            case 5:
                return ((C0710Cd) this.f16565d).b(new V4(21, this));
            case 6:
                return ((C0710Cd) this.f16565d).b(new V4(23, this));
            default:
                return ((C0710Cd) this.f16565d).b(new V4(25, this));
        }
    }

    public /* synthetic */ C1698so(C0710Cd cd, Object obj, Object obj2, Object obj3, int i6) {
        this.f16562a = i6;
        this.f16565d = cd;
        this.f16564c = obj;
        this.f16563b = obj2;
        this.f16566e = obj3;
    }

    public /* synthetic */ C1698so(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f16562a = i6;
        this.f16565d = obj;
        this.f16563b = obj2;
        this.f16564c = obj3;
        this.f16566e = obj4;
    }
}
