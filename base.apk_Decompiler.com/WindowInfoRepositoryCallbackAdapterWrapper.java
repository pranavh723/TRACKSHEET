package io.flutter.embedding.android;

import A.j;
import A5.C0002c;
import A5.C0006g;
import B5.c;
import C5.o;
import E5.e;
import R0.a;
import S0.b;
import S0.k;
import android.app.Activity;
import c5.C0686c;
import c5.C0692i;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import n5.h;
import x5.C2928s;
import x5.C2930u;
import x5.C2931v;
import x5.E;
import x5.W;
import x5.r;
import y5.d;

public class WindowInfoRepositoryCallbackAdapterWrapper {
    final a adapter;

    public WindowInfoRepositoryCallbackAdapterWrapper(a aVar) {
        this.adapter = aVar;
    }

    public void addWindowLayoutInfoListener(Activity activity, Executor executor, M.a aVar) {
        a aVar2 = this.adapter;
        aVar2.getClass();
        h.e("activity", activity);
        h.e("executor", executor);
        h.e("consumer", aVar);
        b bVar = aVar2.f5376b;
        bVar.getClass();
        k kVar = new k(bVar, activity, (C0686c) null);
        C0692i iVar = C0692i.f8569r;
        C0002c cVar = new C0002c(kVar, iVar, -2, z5.a.f23192r);
        e eVar = E.f22977a;
        d dVar = o.f1735a;
        if (dVar.B(r.f23050s) == null) {
            C0006g gVar = cVar;
            if (!dVar.equals(iVar)) {
                gVar = c.a(cVar, dVar, 0, (z5.a) null, 6);
            }
            j jVar = aVar2.f5377c;
            jVar.getClass();
            h.e("flow", gVar);
            ReentrantLock reentrantLock = (ReentrantLock) jVar.f99s;
            reentrantLock.lock();
            LinkedHashMap linkedHashMap = (LinkedHashMap) jVar.f100t;
            try {
                if (linkedHashMap.get(aVar) == null) {
                    linkedHashMap.put(aVar, C2931v.p(C2931v.b(C2931v.j(executor)), (C2928s) null, (C2930u) null, new Q0.b(gVar, aVar, (C0686c) null), 3));
                }
            } finally {
                reentrantLock.unlock();
            }
        } else {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + dVar).toString());
        }
    }

    public void removeWindowLayoutInfoListener(M.a aVar) {
        a aVar2 = this.adapter;
        aVar2.getClass();
        h.e("consumer", aVar);
        j jVar = aVar2.f5377c;
        jVar.getClass();
        ReentrantLock reentrantLock = (ReentrantLock) jVar.f99s;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = (LinkedHashMap) jVar.f100t;
        try {
            W w6 = (W) linkedHashMap.get(aVar);
            if (w6 != null) {
                w6.f((CancellationException) null);
            }
            W w7 = (W) linkedHashMap.remove(aVar);
        } finally {
            reentrantLock.unlock();
        }
    }
}
