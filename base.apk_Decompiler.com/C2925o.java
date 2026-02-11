package x5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: x5.o  reason: case insensitive filesystem */
public class C2925o {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f23041b = AtomicIntegerFieldUpdater.newUpdater(C2925o.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f23042a;

    public C2925o(Throwable th, boolean z3) {
        this.f23042a = th;
        this._handled$volatile = z3 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f23042a + ']';
    }
}
