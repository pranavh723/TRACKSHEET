package v0;

import A5.G;
import C5.d;
import Y4.g;
import Z4.x;
import android.content.Context;
import android.content.Intent;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import n5.h;
import o4.C2533a0;
import u3.C2694i;
import x5.C2929t;
import z5.a;

/* renamed from: v0.o  reason: case insensitive filesystem */
public final class C2745o {

    /* renamed from: a  reason: collision with root package name */
    public final String f22041a;

    /* renamed from: b  reason: collision with root package name */
    public final C2741k f22042b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f22043c;

    /* renamed from: d  reason: collision with root package name */
    public final C2929t f22044d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f22045e;

    /* renamed from: f  reason: collision with root package name */
    public int f22046f;

    /* renamed from: g  reason: collision with root package name */
    public C2736f f22047g;

    /* renamed from: h  reason: collision with root package name */
    public final G f22048h;

    /* renamed from: i  reason: collision with root package name */
    public final C2694i f22049i;
    public final C2744n j;

    /* renamed from: k  reason: collision with root package name */
    public final C2533a0 f22050k;

    public C2745o(Context context, String str, C2741k kVar) {
        h.e("context", context);
        h.e(Constants.NAME, str);
        this.f22041a = str;
        this.f22042b = kVar;
        this.f22043c = context.getApplicationContext();
        d dVar = kVar.f22024a.f22087a;
        if (dVar != null) {
            this.f22044d = dVar;
            this.f22045e = new AtomicBoolean(true);
            a aVar = a.f23192r;
            this.f22048h = new G(0);
            this.f22049i = new C2694i(6, this, kVar.f22025b);
            this.j = new C2744n(this);
            this.f22050k = new C2533a0(1, this);
            return;
        }
        h.i("coroutineScope");
        throw null;
    }

    public final void a(Intent intent) {
        t tVar;
        h.e("serviceIntent", intent);
        if (this.f22045e.compareAndSet(true, false)) {
            this.f22043c.bindService(intent, this.f22050k, 1);
            C2741k kVar = this.f22042b;
            C2694i iVar = this.f22049i;
            h.e("observer", iVar);
            Q q6 = kVar.f22026c;
            g g6 = q6.g((String[]) iVar.f21744s);
            int[] iArr = (int[]) g6.f6964s;
            t tVar2 = new t(iVar, iArr, (String[]) g6.f6963r);
            ReentrantLock reentrantLock = kVar.f22028e;
            reentrantLock.lock();
            LinkedHashMap linkedHashMap = kVar.f22027d;
            try {
                if (linkedHashMap.containsKey(iVar)) {
                    tVar = (t) x.Y(iVar, linkedHashMap);
                } else {
                    tVar = (t) linkedHashMap.put(iVar, tVar2);
                }
                if (tVar == null) {
                    q6.f21989h.g(iArr);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}
