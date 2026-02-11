package B2;

public abstract class U1 extends Q1 {

    /* renamed from: u  reason: collision with root package name */
    public boolean f863u;

    public U1(Z1 z12) {
        super(z12);
        this.f835t.I++;
    }

    public final void s() {
        if (!this.f863u) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void t() {
        if (!this.f863u) {
            u();
            this.f835t.f929J++;
            this.f863u = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    public abstract void u();
}
