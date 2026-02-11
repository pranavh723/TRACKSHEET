package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class Qu extends C1618qv {

    /* renamed from: s  reason: collision with root package name */
    public Object f11565s;

    /* renamed from: t  reason: collision with root package name */
    public int f11566t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ int f11567u;

    /* renamed from: v  reason: collision with root package name */
    public final Iterator f11568v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Object f11569w;

    public Qu() {
        super(0);
        this.f11566t = 2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0016, code lost:
        r1 = r4.f11568v;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        if (r1.hasNext() == false) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        r1 = r1.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (((com.google.android.gms.internal.ads.Pu) r4.f11569w).contains(r1) == false) goto L_0x0016;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
        r4.f11566t = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0030, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0032, code lost:
        r1 = r4.f11568v;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0038, code lost:
        if (r1.hasNext() == false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003a, code lost:
        r1 = r1.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0046, code lost:
        if (((com.google.android.gms.internal.ads.Tt) r4.f11569w).k(r1) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0049, code lost:
        r4.f11566t = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004d, code lost:
        r4.f11565s = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0052, code lost:
        if (r4.f11566t == 3) goto L_0x0057;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0054, code lost:
        r4.f11566t = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0056, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean hasNext() {
        /*
            r4 = this;
            int r0 = r4.f11566t
            r1 = 4
            if (r0 == r1) goto L_0x005b
            int r2 = r0 + -1
            if (r0 == 0) goto L_0x0059
            r0 = 1
            if (r2 == 0) goto L_0x0058
            r3 = 2
            if (r2 == r3) goto L_0x0057
            r4.f11566t = r1
            int r1 = r4.f11567u
            switch(r1) {
                case 0: goto L_0x0032;
                default: goto L_0x0016;
            }
        L_0x0016:
            java.util.Iterator r1 = r4.f11568v
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x002d
            java.lang.Object r1 = r1.next()
            java.lang.Object r2 = r4.f11569w
            com.google.android.gms.internal.ads.Pu r2 = (com.google.android.gms.internal.ads.Pu) r2
            boolean r2 = r2.contains(r1)
            if (r2 == 0) goto L_0x0016
            goto L_0x004d
        L_0x002d:
            r1 = 3
            r4.f11566t = r1
        L_0x0030:
            r1 = 0
            goto L_0x004d
        L_0x0032:
            java.util.Iterator r1 = r4.f11568v
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0049
            java.lang.Object r1 = r1.next()
            java.lang.Object r2 = r4.f11569w
            com.google.android.gms.internal.ads.Tt r2 = (com.google.android.gms.internal.ads.Tt) r2
            boolean r2 = r2.k(r1)
            if (r2 == 0) goto L_0x0032
            goto L_0x004d
        L_0x0049:
            r1 = 3
            r4.f11566t = r1
            goto L_0x0030
        L_0x004d:
            r4.f11565s = r1
            int r1 = r4.f11566t
            r2 = 3
            if (r1 == r2) goto L_0x0057
            r4.f11566t = r0
            return r0
        L_0x0057:
            r0 = 0
        L_0x0058:
            return r0
        L_0x0059:
            r0 = 0
            throw r0
        L_0x005b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Qu.hasNext():boolean");
    }

    public final Object next() {
        if (hasNext()) {
            this.f11566t = 2;
            Object obj = this.f11565s;
            this.f11565s = null;
            return obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Qu(Pu pu, Pu pu2) {
        this();
        this.f11567u = 1;
        this.f11569w = pu2;
        this.f11568v = pu.iterator();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Qu(Iterator it, Tt tt) {
        this();
        this.f11567u = 0;
        this.f11568v = it;
        this.f11569w = tt;
    }
}
