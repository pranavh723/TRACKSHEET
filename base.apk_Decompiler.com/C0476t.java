package Y0;

import java.util.concurrent.atomic.AtomicBoolean;
import m5.C2402a;
import u.h;

/* renamed from: Y0.t  reason: case insensitive filesystem */
public final /* synthetic */ class C0476t implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f6856r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f6857s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ h f6858t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C2402a f6859u;

    public /* synthetic */ C0476t(AtomicBoolean atomicBoolean, h hVar, C2402a aVar, int i6) {
        this.f6856r = i6;
        this.f6857s = atomicBoolean;
        this.f6858t = hVar;
        this.f6859u = aVar;
    }

    public final void run() {
        switch (this.f6856r) {
            case 0:
                h hVar = this.f6858t;
                C2402a aVar = this.f6859u;
                if (!this.f6857s.get()) {
                    try {
                        hVar.a(aVar.a());
                        return;
                    } catch (Throwable th) {
                        hVar.b(th);
                        return;
                    }
                } else {
                    return;
                }
            default:
                h hVar2 = this.f6858t;
                C2402a aVar2 = this.f6859u;
                if (!this.f6857s.get()) {
                    try {
                        hVar2.a(aVar2.a());
                        return;
                    } catch (Throwable th2) {
                        hVar2.b(th2);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
