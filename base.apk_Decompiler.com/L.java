package N3;

import W3.j;
import android.content.Context;
import com.google.firebase.firestore.FirebaseFirestore;
import f3.C2274g;
import f3.C2275h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import o3.n;
import x3.u0;

public final class L implements C2275h {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3413a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final C2274g f3414b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f3415c;

    /* renamed from: d  reason: collision with root package name */
    public final n f3416d;

    /* renamed from: e  reason: collision with root package name */
    public final n f3417e;

    /* renamed from: f  reason: collision with root package name */
    public final j f3418f;

    public L(Context context, C2274g gVar, n nVar, n nVar2, j jVar) {
        this.f3415c = context;
        this.f3414b = gVar;
        this.f3416d = nVar;
        this.f3417e = nVar2;
        this.f3418f = jVar;
        gVar.a();
        gVar.j.add(this);
    }

    public final synchronized void a() {
        Iterator it = new ArrayList(this.f3413a.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ((FirebaseFirestore) entry.getValue()).j();
            u0.l("terminate() should have removed its entry from `instances` for key: %s", !this.f3413a.containsKey(entry.getKey()), entry.getKey());
        }
    }
}
