package j0;

import Y0.V;
import androidx.lifecycle.C0612u;
import androidx.lifecycle.b0;
import androidx.lifecycle.d0;
import java.io.PrintWriter;
import s.k;

/* renamed from: j0.c  reason: case insensitive filesystem */
public final class C2366c extends C2364a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f20177a;

    /* renamed from: b  reason: collision with root package name */
    public final C2365b f20178b;

    public C2366c(C0612u uVar, d0 d0Var) {
        this.f20177a = uVar;
        V v6 = new V(d0Var, (b0) C2365b.f20175e);
        Class<C2365b> cls = C2365b.class;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            this.f20178b = (C2365b) v6.n(cls, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final void b(String str, PrintWriter printWriter) {
        k kVar = this.f20178b.f20176d;
        if (kVar.f21309t > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (kVar.f21309t > 0) {
                if (kVar.f21308s[0] == null) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(kVar.f21307r[0]);
                    printWriter.print(": ");
                    throw null;
                }
                throw new ClassCastException();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x002c, code lost:
        r2 = r1.getClass().getName();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 128(0x80, float:1.794E-43)
            r0.<init>(r1)
            java.lang.String r1 = "LoaderManager{"
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r4)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " in "
            r0.append(r1)
            java.lang.Object r1 = r4.f20177a
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getSimpleName()
            int r3 = r2.length()
            if (r3 > 0) goto L_0x0042
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getName()
            r3 = 46
            int r3 = r2.lastIndexOf(r3)
            if (r3 <= 0) goto L_0x0042
            int r3 = r3 + 1
            java.lang.String r2 = r2.substring(r3)
        L_0x0042:
            r0.append(r2)
            r2 = 123(0x7b, float:1.72E-43)
            r0.append(r2)
            int r1 = java.lang.System.identityHashCode(r1)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "}}"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.C2366c.toString():java.lang.String");
    }
}
