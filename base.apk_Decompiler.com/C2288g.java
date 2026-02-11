package g;

import h.C2316b;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: g.g  reason: case insensitive filesystem */
public final class C2288g extends C2284c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C2289h f19503a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f19504b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C2316b f19505c;

    public C2288g(C2289h hVar, String str, C2316b bVar) {
        this.f19503a = hVar;
        this.f19504b = str;
        this.f19505c = bVar;
    }

    public final void a(Object obj) {
        C2289h hVar = this.f19503a;
        LinkedHashMap linkedHashMap = hVar.f19507b;
        String str = this.f19504b;
        Object obj2 = linkedHashMap.get(str);
        C2316b bVar = this.f19505c;
        if (obj2 != null) {
            int intValue = ((Number) obj2).intValue();
            ArrayList arrayList = hVar.f19509d;
            arrayList.add(str);
            try {
                hVar.b(intValue, bVar, obj);
            } catch (Exception e4) {
                arrayList.remove(str);
                throw e4;
            }
        } else {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
    }

    public final void b() {
        this.f19503a.f(this.f19504b);
    }
}
