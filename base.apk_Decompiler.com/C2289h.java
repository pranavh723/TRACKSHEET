package g;

import F0.c;
import Y0.P;
import Z4.a;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.C0564w;
import androidx.fragment.app.C0565x;
import androidx.lifecycle.C0607o;
import androidx.lifecycle.C0608p;
import androidx.lifecycle.C0610s;
import androidx.lifecycle.C0612u;
import androidx.lifecycle.C0614w;
import h.C2316b;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import n5.h;
import u5.C2705a;
import u5.C2708d;

/* renamed from: g.h  reason: case insensitive filesystem */
public abstract class C2289h {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f19506a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f19507b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f19508c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f19509d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final transient LinkedHashMap f19510e = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f19511f = new LinkedHashMap();

    /* renamed from: g  reason: collision with root package name */
    public final Bundle f19512g = new Bundle();

    public final boolean a(int i6, int i7, Intent intent) {
        C2283b bVar;
        String str = (String) this.f19506a.get(Integer.valueOf(i6));
        if (str == null) {
            return false;
        }
        C2286e eVar = (C2286e) this.f19510e.get(str);
        if (eVar != null) {
            bVar = eVar.f19499a;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            ArrayList arrayList = this.f19509d;
            if (arrayList.contains(str)) {
                eVar.f19499a.a(eVar.f19500b.c(i7, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f19511f.remove(str);
        this.f19512g.putParcelable(str, new C2282a(i7, intent));
        return true;
    }

    public abstract void b(int i6, C2316b bVar, Object obj);

    /* JADX WARNING: type inference failed for: r5v4, types: [java.lang.Object, androidx.fragment.app.x] */
    public final C0565x c(String str, C0612u uVar, C2316b bVar, C2283b bVar2) {
        h.e(Constants.KEY, str);
        h.e("lifecycleOwner", uVar);
        h.e("contract", bVar);
        h.e("callback", bVar2);
        C0608p lifecycle = uVar.getLifecycle();
        C0614w wVar = (C0614w) lifecycle;
        if (wVar.f8261c.compareTo(C0607o.f8253u) < 0) {
            e(str);
            LinkedHashMap linkedHashMap = this.f19508c;
            C2287f fVar = (C2287f) linkedHashMap.get(str);
            if (fVar == null) {
                fVar = new C2287f(lifecycle);
            }
            C2285d dVar = new C2285d(this, str, bVar2, bVar);
            fVar.f19501a.a(dVar);
            fVar.f19502b.add(dVar);
            linkedHashMap.put(str, fVar);
            return new Object();
        }
        throw new IllegalStateException(("LifecycleOwner " + uVar + " is attempting to register while current state is " + wVar.f8261c + ". LifecycleOwners must call register before they are STARTED.").toString());
    }

    public final C2288g d(String str, C2316b bVar, C2283b bVar2) {
        h.e(Constants.KEY, str);
        e(str);
        this.f19510e.put(str, new C2286e(bVar, bVar2));
        LinkedHashMap linkedHashMap = this.f19511f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            bVar2.a(obj);
        }
        Bundle bundle = this.f19512g;
        C2282a aVar = (C2282a) P.p(bundle, str, C2282a.class);
        if (aVar != null) {
            bundle.remove(str);
            bVar2.a(bVar.c(aVar.f19493r, aVar.f19494s));
        }
        return new C2288g(this, str, bVar);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.f19507b;
        if (((Integer) linkedHashMap.get(str)) == null) {
            c cVar = new c(2);
            Iterator it = new C2705a(new C2708d(cVar, new a(2, (Object) cVar), 0)).iterator();
            while (it.hasNext()) {
                Number number = (Number) it.next();
                int intValue = number.intValue();
                LinkedHashMap linkedHashMap2 = this.f19506a;
                if (!linkedHashMap2.containsKey(Integer.valueOf(intValue))) {
                    int intValue2 = number.intValue();
                    linkedHashMap2.put(Integer.valueOf(intValue2), str);
                    linkedHashMap.put(str, Integer.valueOf(intValue2));
                    return;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
    }

    public final void f(String str) {
        Integer num;
        h.e(Constants.KEY, str);
        if (!this.f19509d.contains(str) && (num = (Integer) this.f19507b.remove(str)) != null) {
            this.f19506a.remove(num);
        }
        this.f19510e.remove(str);
        LinkedHashMap linkedHashMap = this.f19511f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder n6 = C0564w.n("Dropping pending result for request ", str, ": ");
            n6.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", n6.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f19512g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C2282a) P.p(bundle, str, C2282a.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f19508c;
        C2287f fVar = (C2287f) linkedHashMap2.get(str);
        if (fVar != null) {
            ArrayList arrayList = fVar.f19502b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fVar.f19501a.b((C0610s) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
