package B2;

public abstract class K0 extends J0 {

    /* renamed from: t  reason: collision with root package name */
    public boolean f773t;

    public K0(C0088z0 z0Var) {
        super(z0Var);
        ((C0088z0) this.f768s).f1406R++;
    }

    public abstract boolean s();

    public final void t() {
        if (!this.f773t) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void u() {
        if (this.f773t) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!s()) {
            ((C0088z0) this.f768s).f1408T.incrementAndGet();
            this.f773t = true;
        }
    }
}
