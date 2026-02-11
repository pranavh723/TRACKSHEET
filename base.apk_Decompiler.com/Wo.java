package com.google.android.gms.internal.ads;

import java.util.List;
import m2.C2399a;

public final class Wo implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12647a;

    /* renamed from: b  reason: collision with root package name */
    public final C1294jf f12648b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f12649c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f12650d;

    public /* synthetic */ Wo(C1294jf jfVar, C1417mD mDVar, C1417mD mDVar2, int i6) {
        this.f12647a = i6;
        this.f12648b = jfVar;
        this.f12649c = mDVar;
        this.f12650d = mDVar2;
    }

    public final Object e() {
        switch (this.f12647a) {
            case 0:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new Ro(new C1611qo(0, this.f12648b.f14687b.b()), 2147483647L, (C2399a) this.f12649c.e(), cd, (Yk) this.f12650d.e());
            default:
                Object qoVar = new C1611qo(0, this.f12648b.f14687b.b());
                Object obj = (Ro) this.f12649c.e();
                if (true == ((List) this.f12650d.e()).contains("2")) {
                    qoVar = obj;
                }
                I7.A(qoVar);
                return qoVar;
        }
    }
}
