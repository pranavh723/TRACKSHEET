package o4;

import java.util.Locale;
import java.util.UUID;
import n5.h;
import v5.m;

/* renamed from: o4.U  reason: case insensitive filesystem */
public final class C2526U {

    /* renamed from: a  reason: collision with root package name */
    public final C2541e0 f20975a;

    /* renamed from: b  reason: collision with root package name */
    public final C2543f0 f20976b;

    /* renamed from: c  reason: collision with root package name */
    public final String f20977c = a();

    /* renamed from: d  reason: collision with root package name */
    public int f20978d = -1;

    /* renamed from: e  reason: collision with root package name */
    public C2519M f20979e;

    public C2526U(C2541e0 e0Var, C2543f0 f0Var) {
        h.e("timeProvider", e0Var);
        h.e("uuidGenerator", f0Var);
        this.f20975a = e0Var;
        this.f20976b = f0Var;
    }

    public final String a() {
        this.f20976b.getClass();
        UUID randomUUID = UUID.randomUUID();
        h.d("randomUUID()", randomUUID);
        String uuid = randomUUID.toString();
        h.d("uuidGenerator.next().toString()", uuid);
        String lowerCase = m.R(uuid, "-", "").toLowerCase(Locale.ROOT);
        h.d("toLowerCase(...)", lowerCase);
        return lowerCase;
    }
}
