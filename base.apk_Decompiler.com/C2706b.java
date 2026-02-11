package u5;

import Z4.b;
import java.util.Iterator;

/* renamed from: u5.b  reason: case insensitive filesystem */
public final class C2706b implements C2709e {

    /* renamed from: a  reason: collision with root package name */
    public final C2709e f21852a;

    /* renamed from: b  reason: collision with root package name */
    public final int f21853b;

    public C2706b(C2709e eVar, int i6) {
        this.f21852a = eVar;
        this.f21853b = i6;
        if (i6 < 0) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + i6 + '.').toString());
        }
    }

    public final Iterator iterator() {
        return new b(this);
    }
}
