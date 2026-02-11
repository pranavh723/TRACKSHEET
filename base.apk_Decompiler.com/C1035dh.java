package com.google.android.gms.internal.ads;

import M1.r;
import Q1.a;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.dh  reason: case insensitive filesystem */
public final class C1035dh implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13906a;

    /* renamed from: b  reason: collision with root package name */
    public final C1338kf f13907b;

    /* renamed from: c  reason: collision with root package name */
    public final C1338kf f13908c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f13909d;

    public /* synthetic */ C1035dh(C1338kf kfVar, C1338kf kfVar2, C1417mD mDVar, int i6) {
        this.f13906a = i6;
        this.f13907b = kfVar;
        this.f13908c = kfVar2;
        this.f13909d = mDVar;
    }

    public final Object e() {
        C1904xa xaVar;
        switch (this.f13906a) {
            case 0:
                a a6 = this.f13908c.a();
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new C0990ch(this.f13907b.b(), (C1789ur) this.f13909d.e(), a6, cd);
            case 1:
                Context b6 = this.f13907b.b();
                a a7 = this.f13908c.a();
                C1789ur urVar = (C1789ur) this.f13909d.e();
                synchronized (new Object()) {
                    Context applicationContext = b6.getApplicationContext();
                    if (applicationContext != null) {
                        b6 = applicationContext;
                    }
                    xaVar = new C1904xa(b6, a7, (String) r.f3035d.f3038c.a(H7.f9990a), urVar);
                }
                return xaVar;
            default:
                return new C1789ur(this.f13907b.b(), this.f13908c.a(), (Jk) this.f13909d.e(), new C1509oa(11));
        }
    }

    public C1035dh(C1338kf kfVar, C1417mD mDVar, C1338kf kfVar2) {
        this.f13906a = 0;
        this.f13907b = kfVar;
        this.f13909d = mDVar;
        this.f13908c = kfVar2;
    }
}
