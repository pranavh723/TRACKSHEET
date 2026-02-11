package com.google.android.gms.internal.ads;

import L1.m;
import P1.K;
import Q1.a;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ej  reason: case insensitive filesystem */
public final class C1080ej implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14030a;

    /* renamed from: b  reason: collision with root package name */
    public final C1338kf f14031b;

    public /* synthetic */ C1080ej(C1338kf kfVar, int i6) {
        this.f14030a = i6;
        this.f14031b = kfVar;
    }

    public C1786uo a() {
        a a6 = this.f14031b.a();
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new C1786uo(a6, cd);
    }

    public final Object e() {
        switch (this.f14030a) {
            case 0:
                a a6 = this.f14031b.a();
                K k5 = m.f2706B.f2710c;
                return new J5(UUID.randomUUID().toString(), a6, "native", new JSONObject(), true);
            default:
                return a();
        }
    }
}
