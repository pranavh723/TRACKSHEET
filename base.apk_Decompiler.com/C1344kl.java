package com.google.android.gms.internal.ads;

import M1.b1;
import M1.e1;
import android.content.Context;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.kl  reason: case insensitive filesystem */
public final class C1344kl implements C1214hl {

    /* renamed from: a  reason: collision with root package name */
    public final long f14840a;

    /* renamed from: b  reason: collision with root package name */
    public final C1347ko f14841b;

    public C1344kl(long j, Context context, C1528ot otVar, C1558pf pfVar, String str) {
        this.f14840a = j;
        C1558pf pfVar2 = pfVar.f15873b;
        e1 e1Var = new e1();
        str.getClass();
        C1347ko koVar = (C1347ko) ((C1417mD) new Sn(pfVar2, context, str, e1Var).f11889s).e();
        this.f14841b = koVar;
        koVar.D0(new C1300jl(this, otVar));
    }

    public final void a() {
        this.f14841b.x();
    }

    public final void b(b1 b1Var) {
        this.f14841b.S2(b1Var);
    }

    public final void j() {
        this.f14841b.b3(new C2574b((Object) null));
    }
}
