package C;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* renamed from: C.g  reason: case insensitive filesystem */
public final class C0097g {

    /* renamed from: a  reason: collision with root package name */
    public final IconCompat f1583a;

    /* renamed from: b  reason: collision with root package name */
    public final CharSequence f1584b;

    /* renamed from: c  reason: collision with root package name */
    public final PendingIntent f1585c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1586d = true;

    /* renamed from: e  reason: collision with root package name */
    public final Bundle f1587e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f1588f;

    /* renamed from: g  reason: collision with root package name */
    public int f1589g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1590h = true;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1591i;

    public C0097g(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        this.f1583a = iconCompat;
        this.f1584b = C0104n.b(charSequence);
        this.f1585c = pendingIntent;
        this.f1587e = bundle;
        this.f1588f = null;
        this.f1586d = true;
        this.f1589g = 0;
        this.f1590h = true;
        this.f1591i = false;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final C.C0098h a() {
        /*
            r15 = this;
            boolean r0 = r15.f1591i
            if (r0 != 0) goto L_0x0005
            goto L_0x0009
        L_0x0005:
            android.app.PendingIntent r0 = r15.f1585c
            if (r0 == 0) goto L_0x0084
        L_0x0009:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = r15.f1588f
            if (r2 == 0) goto L_0x0042
            java.util.Iterator r2 = r2.iterator()
        L_0x001b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0042
            java.lang.Object r3 = r2.next()
            C.Y r3 = (C.Y) r3
            boolean r4 = r3.f1579c
            if (r4 != 0) goto L_0x003e
            java.lang.CharSequence[] r4 = r3.f1578b
            if (r4 == 0) goto L_0x0032
            int r4 = r4.length
            if (r4 != 0) goto L_0x003e
        L_0x0032:
            java.util.HashSet r4 = r3.f1581e
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x003e
            r0.add(r3)
            goto L_0x001b
        L_0x003e:
            r1.add(r3)
            goto L_0x001b
        L_0x0042:
            boolean r2 = r0.isEmpty()
            r3 = 0
            if (r2 == 0) goto L_0x004b
            r10 = r3
            goto L_0x0058
        L_0x004b:
            int r2 = r0.size()
            C.Y[] r2 = new C.Y[r2]
            java.lang.Object[] r0 = r0.toArray(r2)
            C.Y[] r0 = (C.Y[]) r0
            r10 = r0
        L_0x0058:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x0060
        L_0x005e:
            r9 = r3
            goto L_0x006e
        L_0x0060:
            int r0 = r1.size()
            C.Y[] r0 = new C.Y[r0]
            java.lang.Object[] r0 = r1.toArray(r0)
            r3 = r0
            C.Y[] r3 = (C.Y[]) r3
            goto L_0x005e
        L_0x006e:
            C.h r4 = new C.h
            boolean r11 = r15.f1586d
            int r12 = r15.f1589g
            boolean r13 = r15.f1590h
            boolean r14 = r15.f1591i
            android.app.PendingIntent r7 = r15.f1585c
            android.os.Bundle r8 = r15.f1587e
            androidx.core.graphics.drawable.IconCompat r5 = r15.f1583a
            java.lang.CharSequence r6 = r15.f1584b
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r4
        L_0x0084:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Contextual Actions must contain a valid PendingIntent"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C.C0097g.a():C.h");
    }
}
