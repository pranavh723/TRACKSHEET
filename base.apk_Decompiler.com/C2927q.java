package x5;

import C5.b;
import Y0.C0466i;
import c5.C0684a;
import c5.C0687d;
import c5.C0688e;
import c5.C0689f;
import c5.C0690g;
import c5.C0691h;
import io.flutter.plugins.firebase.crashlytics.Constants;
import n5.h;

/* renamed from: x5.q  reason: case insensitive filesystem */
public abstract class C2927q extends C0684a implements C0688e {

    /* renamed from: s  reason: collision with root package name */
    public static final C2926p f23047s = new C2926p(C0687d.f8568r, new C0466i(17));

    public C2927q() {
        super(C0687d.f8568r);
    }

    public final C0689f B(C0690g gVar) {
        C0689f fVar;
        h.e(Constants.KEY, gVar);
        if (gVar instanceof C2926p) {
            C2926p pVar = (C2926p) gVar;
            C0690g gVar2 = this.f8565r;
            if ((gVar2 == pVar || pVar.f23045s == gVar2) && (fVar = (C0689f) pVar.f23044r.d(this)) != null) {
                return fVar;
            }
            return null;
        } else if (C0687d.f8568r == gVar) {
            return this;
        } else {
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r4 = (x5.C2926p) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final c5.C0691h P(c5.C0690g r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            n5.h.e(r0, r4)
            boolean r0 = r4 instanceof x5.C2926p
            c5.i r1 = c5.C0692i.f8569r
            if (r0 == 0) goto L_0x0022
            x5.p r4 = (x5.C2926p) r4
            c5.g r0 = r3.f8565r
            if (r0 == r4) goto L_0x0017
            c5.g r2 = r4.f23045s
            if (r2 != r0) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            return r3
        L_0x0017:
            m5.l r4 = r4.f23044r
            java.lang.Object r4 = r4.d(r3)
            c5.f r4 = (c5.C0689f) r4
            if (r4 == 0) goto L_0x0027
            goto L_0x0026
        L_0x0022:
            c5.d r0 = c5.C0687d.f8568r
            if (r0 != r4) goto L_0x0027
        L_0x0026:
            return r1
        L_0x0027:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: x5.C2927q.P(c5.g):c5.h");
    }

    public abstract void W(C0691h hVar, Runnable runnable);

    public void X(C0691h hVar, Runnable runnable) {
        b.i(this, hVar, runnable);
    }

    public boolean Y(C0691h hVar) {
        return !(this instanceof o0);
    }

    public C2927q Z(int i6) {
        b.a(i6);
        return new C5.h(this, i6);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + C2931v.l(this);
    }
}
