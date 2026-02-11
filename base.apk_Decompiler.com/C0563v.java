package androidx.fragment.app;

import java.util.ArrayList;

/* renamed from: androidx.fragment.app.v  reason: case insensitive filesystem */
public final /* synthetic */ class C0563v implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f8054r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f8055s;

    public /* synthetic */ C0563v(int i6, Object obj) {
        this.f8054r = i6;
        this.f8055s = obj;
    }

    public final void run() {
        switch (this.f8054r) {
            case 0:
                H h6 = (H) this.f8055s;
                A0 a02 = h6.mViewLifecycleOwner;
                a02.f7782v.b(h6.mSavedViewRegistryState);
                h6.mSavedViewRegistryState = null;
                return;
            default:
                s0.a(4, (ArrayList) this.f8055s);
                return;
        }
    }
}
