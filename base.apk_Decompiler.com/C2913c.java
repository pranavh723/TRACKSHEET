package x5;

import c5.C0691h;
import java.util.concurrent.locks.LockSupport;
import n5.h;

/* renamed from: x5.c  reason: case insensitive filesystem */
public final class C2913c extends C2911a {

    /* renamed from: u  reason: collision with root package name */
    public final Thread f23010u;

    /* renamed from: v  reason: collision with root package name */
    public final O f23011v;

    public C2913c(C0691h hVar, Thread thread, O o6) {
        super(hVar, true);
        this.f23010u = thread;
        this.f23011v = o6;
    }

    public final void l(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f23010u;
        if (!h.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
