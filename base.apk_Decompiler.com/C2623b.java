package r3;

import A3.e;
import L5.l;
import N0.h;
import Z4.m;
import android.util.Log;
import io.flutter.plugins.firebase.firebaseremoteconfig.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import n4.C2492c;
import n4.C2493d;
import v3.C2756c;
import w3.C2786b;
import w3.C2798n;

/* renamed from: r3.b  reason: case insensitive filesystem */
public final class C2623b {

    /* renamed from: a  reason: collision with root package name */
    public final e f21268a;

    public C2623b(e eVar) {
        this.f21268a = eVar;
    }

    public final void a(C2493d dVar) {
        e eVar = this.f21268a;
        HashSet hashSet = dVar.f20821a;
        ArrayList arrayList = new ArrayList(m.T(hashSet));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            C2492c cVar = (C2492c) ((n4.e) it.next());
            String str = cVar.f20816b;
            String str2 = cVar.f20818d;
            String str3 = cVar.f20819e;
            String str4 = cVar.f20817c;
            long j = cVar.f20820f;
            h hVar = C2798n.f22299a;
            if (str3.length() > 256) {
                str3 = str3.substring(0, 256);
            }
            arrayList.add(new C2786b(str, str2, str3, str4, j));
        }
        synchronized (((l) eVar.f294w)) {
            try {
                if (((l) eVar.f294w).c(arrayList)) {
                    ((C2756c) eVar.f291t).f22115b.a(new b(13, eVar, ((l) eVar.f294w).a()));
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Updated Crashlytics Rollout State", (Throwable) null);
        }
    }
}
