package S3;

import X3.h;

/* renamed from: S3.o  reason: case insensitive filesystem */
public final /* synthetic */ class C0393o implements h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5616a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0395q f5617b;

    public /* synthetic */ C0393o(C0395q qVar, int i6) {
        this.f5616a = i6;
        this.f5617b = qVar;
    }

    public final void accept(Object obj) {
        switch (this.f5616a) {
            case 0:
                this.f5617b.a(Long.valueOf(((X) obj).f5564c));
                return;
            default:
                this.f5617b.a((Long) obj);
                return;
        }
    }
}
