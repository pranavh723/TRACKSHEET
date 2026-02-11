package o4;

import Y4.l;
import android.util.Log;
import c5.C0686c;
import d5.a;
import e5.C2254g;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import m5.p;
import p4.C2588c;
import p4.C2589d;
import p4.C2590e;
import u3.C2692g;
import u3.C2693h;
import w4.C2801C;
import x5.C2929t;

/* renamed from: o4.X  reason: case insensitive filesystem */
public final class C2529X extends C2254g implements p {

    /* renamed from: r  reason: collision with root package name */
    public int f20990r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ String f20991s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2529X(String str, C0686c cVar) {
        super(2, cVar);
        this.f20991s = str;
    }

    public final C0686c create(Object obj, C0686c cVar) {
        return new C2529X(this.f20991s, cVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C2529X) create((C2929t) obj, (C0686c) obj2)).invokeSuspend(l.f6971a);
    }

    public final Object invokeSuspend(Object obj) {
        a aVar = a.f19221r;
        int i6 = this.f20990r;
        if (i6 == 0) {
            C2801C.A(obj);
            C2588c cVar = C2588c.f21171a;
            this.f20990r = 1;
            obj = cVar.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            C2801C.A(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Collection<C2693h> values = ((Map) obj).values();
        String str = this.f20991s;
        for (C2693h hVar : values) {
            C2590e eVar = new C2590e(str);
            hVar.getClass();
            String str2 = "App Quality Sessions session changed: " + eVar;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, (Throwable) null);
            }
            C2692g gVar = hVar.f21742b;
            synchronized (gVar) {
                if (!Objects.equals(gVar.f21740c, str)) {
                    C2692g.a(gVar.f21738a, gVar.f21739b, str);
                    gVar.f21740c = str;
                }
            }
            Log.d("SessionLifecycleClient", "Notified " + C2589d.f21173r + " of new session " + str);
        }
        return l.f6971a;
    }
}
