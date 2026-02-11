package com.google.android.gms.internal.ads;

import M1.C0153n;
import N2.c;
import android.os.Bundle;

public final /* synthetic */ class Ol implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11248a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1423mc f11249b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f11250c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f11251d;

    public /* synthetic */ Ol(Object obj, C1423mc mcVar, int i6, int i7) {
        this.f11248a = i7;
        this.f11251d = obj;
        this.f11249b = mcVar;
        this.f11250c = i6;
    }

    public final c k(Object obj) {
        Bundle bundle;
        Bundle bundle2;
        switch (this.f11248a) {
            case 0:
                C1127fm fmVar = (C1127fm) obj;
                C1423mc mcVar = this.f11249b;
                if (!(mcVar == null || (bundle = mcVar.f15204D) == null)) {
                    bundle.putBoolean("ls", true);
                }
                C0986cd cdVar = (C0986cd) this.f11251d;
                return C7.E0(((C1433mm) ((C1329kD) cdVar.f13674v).e()).d4(mcVar, this.f11250c), new Nl(mcVar, 0), (C0710Cd) cdVar.f13672t);
            default:
                Throwable th = (Throwable) obj;
                C1423mc mcVar2 = this.f11249b;
                if (!(mcVar2 == null || (bundle2 = mcVar2.f15204D) == null)) {
                    bundle2.putBoolean("ls", true);
                }
                C0153n nVar = (C0153n) this.f11251d;
                return C7.E0(((C1433mm) ((C1329kD) nVar.f3026w).e()).e4(mcVar2, this.f11250c), new Nl(mcVar2, 1), (C0710Cd) nVar.f3023t);
        }
    }
}
