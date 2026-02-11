package y0;

import D0.a;
import java.util.Locale;
import n5.h;
import v5.e;

/* renamed from: y0.a  reason: case insensitive filesystem */
public final class C2938a implements a {

    /* renamed from: r  reason: collision with root package name */
    public final E0.a f23116r;

    public C2938a(E0.a aVar) {
        h.e("db", aVar);
        this.f23116r = aVar;
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [y0.h, y0.f] */
    /* renamed from: a */
    public final C2945h V(String str) {
        h.e("sql", str);
        E0.a aVar = this.f23116r;
        h.e("db", aVar);
        String obj = e.j0(str).toString();
        if (obj.length() >= 3) {
            String substring = obj.substring(0, 3);
            h.d("substring(...)", substring);
            String upperCase = substring.toUpperCase(Locale.ROOT);
            h.d("toUpperCase(...)", upperCase);
            int hashCode = upperCase.hashCode();
            if (hashCode == 79487 ? upperCase.equals("PRA") : !(hashCode == 81978 ? !upperCase.equals("SEL") : !(hashCode == 85954 && upperCase.equals("WIT")))) {
                ? hVar = new C2945h(aVar, str);
                hVar.f23125u = new int[0];
                hVar.f23126v = new long[0];
                hVar.f23127w = new double[0];
                hVar.f23128x = new String[0];
                hVar.f23129y = new byte[0][];
                return hVar;
            }
        }
        return new C2944g(aVar, str);
    }

    public final void close() {
        this.f23116r.close();
    }
}
