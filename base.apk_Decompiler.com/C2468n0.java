package n;

/* renamed from: n.n0  reason: case insensitive filesystem */
public final class C2468n0 {

    /* renamed from: a  reason: collision with root package name */
    public int f20765a;

    /* renamed from: b  reason: collision with root package name */
    public int f20766b;

    /* renamed from: c  reason: collision with root package name */
    public int f20767c;

    /* renamed from: d  reason: collision with root package name */
    public int f20768d;

    /* renamed from: e  reason: collision with root package name */
    public int f20769e;

    /* renamed from: f  reason: collision with root package name */
    public int f20770f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f20771g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f20772h;

    public final void a(int i6, int i7) {
        this.f20767c = i6;
        this.f20768d = i7;
        this.f20772h = true;
        if (this.f20771g) {
            if (i7 != Integer.MIN_VALUE) {
                this.f20765a = i7;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f20766b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f20765a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f20766b = i7;
        }
    }
}
