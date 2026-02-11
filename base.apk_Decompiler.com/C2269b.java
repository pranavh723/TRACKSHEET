package f3;

import com.google.android.gms.internal.ads.C1211hi;
import com.google.android.gms.internal.ads.C1385li;

/* renamed from: f3.b  reason: case insensitive filesystem */
public final class C2269b implements C1385li {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f19455r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f19456s;

    public /* synthetic */ C2269b(int i6) {
        this.f19455r = i6;
    }

    public synchronized void a() {
        boolean z3 = false;
        while (!this.f19456s) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z3 = true;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean b() {
        if (this.f19456s) {
            return false;
        }
        this.f19456s = true;
        notifyAll();
        return true;
    }

    public void k(Object obj) {
        C1211hi hiVar = (C1211hi) obj;
        switch (this.f19455r) {
            case 2:
                hiVar.k(this.f19456s);
                return;
            default:
                hiVar.o0(this.f19456s);
                return;
        }
    }

    public /* synthetic */ C2269b(int i6, boolean z3) {
        this.f19455r = i6;
        this.f19456s = z3;
    }
}
