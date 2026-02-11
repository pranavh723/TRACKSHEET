package com.google.android.gms.internal.ads;

import java.util.List;
import m2.C2399a;

public final class Xo implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12757a;

    /* renamed from: b  reason: collision with root package name */
    public final X7 f12758b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f12759c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f12760d;

    public /* synthetic */ Xo(X7 x7, C1417mD mDVar, C1417mD mDVar2, int i6) {
        this.f12757a = i6;
        this.f12758b = x7;
        this.f12759c = mDVar;
        this.f12760d = mDVar2;
    }

    public final Object e() {
        switch (this.f12757a) {
            case 0:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new Ro(this.f12758b.a(), 2147483647L, (C2399a) this.f12759c.e(), cd, (Yk) this.f12760d.e());
            default:
                Object a6 = this.f12758b.a();
                Object obj = (Ro) this.f12759c.e();
                if (true == ((List) this.f12760d.e()).contains("29")) {
                    a6 = obj;
                }
                I7.A(a6);
                return a6;
        }
    }
}
