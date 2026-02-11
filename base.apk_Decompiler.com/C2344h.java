package i2;

import android.accounts.Account;
import g2.C2302c;
import java.util.Collections;
import java.util.Set;

/* renamed from: i2.h  reason: case insensitive filesystem */
public abstract class C2344h extends C2341e implements C2302c {

    /* renamed from: P  reason: collision with root package name */
    public final Set f19882P;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C2344h(android.content.Context r10, android.os.Looper r11, int r12, L1.k r13, g2.C2306g r14, g2.C2307h r15) {
        /*
            r9 = this;
            i2.J r3 = i2.J.a(r10)
            f2.e r4 = f2.e.f19413d
            i2.y.h(r14)
            i2.y.h(r15)
            i2.k r6 = new i2.k
            r6.<init>(r14)
            i2.k r7 = new i2.k
            r7.<init>(r15)
            java.lang.Object r14 = r13.f2693u
            r8 = r14
            java.lang.String r8 = (java.lang.String) r8
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = r13.f2694v
            java.util.Set r10 = (java.util.Set) r10
            java.util.Iterator r11 = r10.iterator()
        L_0x002a:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x0045
            java.lang.Object r12 = r11.next()
            com.google.android.gms.common.api.Scope r12 = (com.google.android.gms.common.api.Scope) r12
            boolean r12 = r10.contains(r12)
            if (r12 == 0) goto L_0x003d
            goto L_0x002a
        L_0x003d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Expanding scopes is not permitted, use implied scopes instead"
            r10.<init>(r11)
            throw r10
        L_0x0045:
            r0.f19882P = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.C2344h.<init>(android.content.Context, android.os.Looper, int, L1.k, g2.g, g2.h):void");
    }

    public final Set b() {
        if (m()) {
            return this.f19882P;
        }
        return Collections.EMPTY_SET;
    }

    public final Account p() {
        return null;
    }

    public final Set s() {
        return this.f19882P;
    }
}
