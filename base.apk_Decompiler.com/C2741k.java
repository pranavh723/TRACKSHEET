package v0;

import Y4.l;
import android.content.Intent;
import androidx.work.impl.WorkDatabase_Impl;
import d5.a;
import e5.C2254g;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import n5.h;

/* renamed from: v0.k  reason: case insensitive filesystem */
public final class C2741k {

    /* renamed from: a  reason: collision with root package name */
    public final WorkDatabase_Impl f22024a;

    /* renamed from: b  reason: collision with root package name */
    public final String[] f22025b;

    /* renamed from: c  reason: collision with root package name */
    public final Q f22026c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f22027d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    public final ReentrantLock f22028e = new ReentrantLock();

    /* renamed from: f  reason: collision with root package name */
    public final C2737g f22029f = new C2737g(this, 0);

    /* renamed from: g  reason: collision with root package name */
    public final C2737g f22030g = new C2737g(this, 1);

    /* renamed from: h  reason: collision with root package name */
    public Intent f22031h;

    /* renamed from: i  reason: collision with root package name */
    public C2745o f22032i;
    public final Object j;

    public C2741k(WorkDatabase_Impl workDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.f22024a = workDatabase_Impl;
        String[] strArr2 = strArr;
        this.f22025b = strArr2;
        boolean z3 = workDatabase_Impl.j;
        String[] strArr3 = strArr2;
        boolean z6 = z3;
        Q q6 = new Q(workDatabase_Impl, linkedHashMap, linkedHashMap2, strArr3, z6, new C2738h(1, this, C2741k.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, 0));
        this.f22026c = q6;
        h.d("newSetFromMap(...)", Collections.newSetFromMap(new IdentityHashMap()));
        this.j = new Object();
        q6.f21991k = new C2737g(this, 2);
    }

    public final Object a(C2254g gVar) {
        Object f6;
        WorkDatabase_Impl workDatabase_Impl = this.f22024a;
        boolean k5 = workDatabase_Impl.k();
        l lVar = l.f6971a;
        if ((!k5 || workDatabase_Impl.m()) && (f6 = this.f22026c.f(gVar)) == a.f19221r) {
            return f6;
        }
        return lVar;
    }
}
