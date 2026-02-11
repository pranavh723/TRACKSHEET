package O4;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: O4.f  reason: case insensitive filesystem */
public final class C0268f implements A0 {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicLong f4117a;

    public C0268f(int i6) {
        switch (i6) {
            case 1:
                this.f4117a = new AtomicLong();
                return;
            default:
                this.f4117a = new AtomicLong();
                return;
        }
    }

    public void a() {
        this.f4117a.getAndAdd(1);
    }
}
