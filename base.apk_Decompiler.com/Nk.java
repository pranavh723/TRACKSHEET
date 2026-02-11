package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final class Nk {

    /* renamed from: a  reason: collision with root package name */
    public final An f11132a;

    /* renamed from: b  reason: collision with root package name */
    public final Yn f11133b;

    /* renamed from: c  reason: collision with root package name */
    public final C1914xk f11134c;

    /* renamed from: d  reason: collision with root package name */
    public final CopyOnWriteArraySet f11135d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayDeque f11136e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayDeque f11137f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f11138g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f11139h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f11140i;

    public Nk(Looper looper, An an, C1914xk xkVar) {
        this(new CopyOnWriteArraySet(), looper, an, xkVar, true);
    }

    public final void a(Object obj) {
        synchronized (this.f11138g) {
            try {
                if (!this.f11139h) {
                    this.f11135d.add(new Hk(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        e();
        ArrayDeque arrayDeque = this.f11137f;
        if (!arrayDeque.isEmpty()) {
            Yn yn = this.f11133b;
            if (!yn.f12948a.hasMessages(1)) {
                yn.getClass();
                Jn e4 = Yn.e();
                Handler handler = yn.f12948a;
                Message obtainMessage = handler.obtainMessage(1);
                e4.f10452a = obtainMessage;
                obtainMessage.getClass();
                handler.sendMessageAtFrontOfQueue(obtainMessage);
                e4.f10452a = null;
                Yn.d(e4);
            }
            ArrayDeque arrayDeque2 = this.f11136e;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque2.addAll(arrayDeque);
            arrayDeque.clear();
            if (isEmpty) {
                while (!arrayDeque2.isEmpty()) {
                    ((Runnable) arrayDeque2.peekFirst()).run();
                    arrayDeque2.removeFirst();
                }
            }
        }
    }

    public final void c(int i6, C1343kk kkVar) {
        e();
        this.f11137f.add(new Zj(i6, 0, new CopyOnWriteArraySet(this.f11135d), kkVar));
    }

    public final void d() {
        e();
        synchronized (this.f11138g) {
            this.f11139h = true;
        }
        Iterator it = this.f11135d.iterator();
        while (it.hasNext()) {
            Hk hk = (Hk) it.next();
            C1914xk xkVar = this.f11134c;
            hk.f10198d = true;
            if (hk.f10197c) {
                hk.f10197c = false;
                xkVar.e(hk.f10195a, hk.f10196b.c());
            }
        }
        this.f11135d.clear();
    }

    public final void e() {
        boolean z3;
        if (this.f11140i) {
            if (Thread.currentThread() == this.f11133b.f12948a.getLooper().getThread()) {
                z3 = true;
            } else {
                z3 = false;
            }
            C7.k0(z3);
        }
    }

    public Nk(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, An an, C1914xk xkVar, boolean z3) {
        this.f11132a = an;
        this.f11135d = copyOnWriteArraySet;
        this.f11134c = xkVar;
        this.f11138g = new Object();
        this.f11136e = new ArrayDeque();
        this.f11137f = new ArrayDeque();
        this.f11133b = an.a(looper, new Rj(this));
        this.f11140i = z3;
    }
}
