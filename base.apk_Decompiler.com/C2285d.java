package g;

import Y0.P;
import android.os.Bundle;
import androidx.lifecycle.C0606n;
import androidx.lifecycle.C0610s;
import androidx.lifecycle.C0612u;
import h.C2316b;
import java.util.LinkedHashMap;

/* renamed from: g.d  reason: case insensitive filesystem */
public final /* synthetic */ class C2285d implements C0610s {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C2289h f19495r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f19496s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2283b f19497t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2316b f19498u;

    public /* synthetic */ C2285d(C2289h hVar, String str, C2283b bVar, C2316b bVar2) {
        this.f19495r = hVar;
        this.f19496s = str;
        this.f19497t = bVar;
        this.f19498u = bVar2;
    }

    public final void onStateChanged(C0612u uVar, C0606n nVar) {
        C0606n nVar2 = C0606n.ON_START;
        C2289h hVar = this.f19495r;
        String str = this.f19496s;
        if (nVar2 == nVar) {
            LinkedHashMap linkedHashMap = hVar.f19510e;
            C2283b bVar = this.f19497t;
            C2316b bVar2 = this.f19498u;
            linkedHashMap.put(str, new C2286e(bVar2, bVar));
            LinkedHashMap linkedHashMap2 = hVar.f19511f;
            if (linkedHashMap2.containsKey(str)) {
                Object obj = linkedHashMap2.get(str);
                linkedHashMap2.remove(str);
                bVar.a(obj);
            }
            Bundle bundle = hVar.f19512g;
            C2282a aVar = (C2282a) P.p(bundle, str, C2282a.class);
            if (aVar != null) {
                bundle.remove(str);
                bVar.a(bVar2.c(aVar.f19493r, aVar.f19494s));
            }
        } else if (C0606n.ON_STOP == nVar) {
            hVar.f19510e.remove(str);
        } else if (C0606n.ON_DESTROY == nVar) {
            hVar.f(str);
        }
    }
}
