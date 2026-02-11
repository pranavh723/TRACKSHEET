package com.google.android.gms.internal.ads;

import java.util.Map;

public final /* synthetic */ class Yj implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f12927r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0904ak f12928s;

    public /* synthetic */ Yj(C0904ak akVar, int i6) {
        this.f12927r = i6;
        this.f12928s = akVar;
    }

    public final void b(Object obj, Map map) {
        C0767Ke ke = (C0767Ke) obj;
        switch (this.f12927r) {
            case 0:
                C1383lg lgVar = this.f12928s.f13290b;
                lgVar.f15074v = true;
                lgVar.a();
                return;
            default:
                this.f12928s.f13290b.f15074v = false;
                return;
        }
    }
}
