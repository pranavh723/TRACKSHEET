package M4;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w4.C2801C;

/* renamed from: M4.s  reason: case insensitive filesystem */
public final class C0195s {

    /* renamed from: d  reason: collision with root package name */
    public static final C0178a f3225d = new C0178a("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");

    /* renamed from: a  reason: collision with root package name */
    public final List f3226a;

    /* renamed from: b  reason: collision with root package name */
    public final C0179b f3227b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3228c;

    public C0195s(SocketAddress socketAddress) {
        C0179b bVar = C0179b.f3104b;
        List singletonList = Collections.singletonList(socketAddress);
        C2801C.f("addrs is empty", !singletonList.isEmpty());
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(singletonList));
        this.f3226a = unmodifiableList;
        C2801C.i("attrs", bVar);
        this.f3227b = bVar;
        this.f3228c = unmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0195s)) {
            return false;
        }
        C0195s sVar = (C0195s) obj;
        List list = this.f3226a;
        if (list.size() != sVar.f3226a.size()) {
            return false;
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (!((SocketAddress) list.get(i6)).equals(sVar.f3226a.get(i6))) {
                return false;
            }
        }
        if (!this.f3227b.equals(sVar.f3227b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f3228c;
    }

    public final String toString() {
        return "[" + this.f3226a + "/" + this.f3227b + "]";
    }
}
