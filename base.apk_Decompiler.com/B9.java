package com.google.android.gms.internal.ads;

import M1.C0127a;
import O1.a;
import java.util.HashMap;
import java.util.Map;

public final class B9 implements a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f8954a = false;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f8955b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0127a f8956c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ HashMap f8957d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Map f8958e;

    public B9(boolean z3, C0127a aVar, HashMap hashMap, Map map) {
        this.f8955b = z3;
        this.f8956c = aVar;
        this.f8957d = hashMap;
        this.f8958e = map;
    }

    public final void A(int i6) {
    }

    public final void B(boolean z3) {
        if (!this.f8954a) {
            C0127a aVar = this.f8956c;
            if (z3 && this.f8955b) {
                ((Ci) aVar).A();
            }
            this.f8954a = true;
            Boolean valueOf = Boolean.valueOf(z3);
            HashMap hashMap = this.f8957d;
            hashMap.put((String) this.f8958e.get("event_id"), valueOf);
            ((C0983ca) aVar).a("openIntentAsync", hashMap);
        }
    }
}
