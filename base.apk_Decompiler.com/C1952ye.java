package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.ye  reason: case insensitive filesystem */
public final class C1952ye {

    /* renamed from: a  reason: collision with root package name */
    public final C0960bv f17771a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f17772b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public ByteBuffer[] f17773c = new ByteBuffer[0];

    /* renamed from: d  reason: collision with root package name */
    public boolean f17774d;

    public C1952ye(C0960bv bvVar) {
        this.f17771a = bvVar;
        C0753Ie ie = C0753Ie.f10282e;
        this.f17774d = false;
    }

    public final C0753Ie a(C0753Ie ie) {
        if (!ie.equals(C0753Ie.f10282e)) {
            int i6 = 0;
            while (true) {
                C0960bv bvVar = this.f17771a;
                if (i6 >= bvVar.f13575u) {
                    return ie;
                }
                C1120ff ffVar = (C1120ff) bvVar.get(i6);
                C0753Ie a6 = ffVar.a(ie);
                if (ffVar.f()) {
                    C7.k0(!a6.equals(C0753Ie.f10282e));
                    ie = a6;
                }
                i6++;
            }
        } else {
            throw new C0830Te(ie);
        }
    }

    public final void b() {
        ArrayList arrayList = this.f17772b;
        arrayList.clear();
        this.f17774d = false;
        int i6 = 0;
        while (true) {
            C0960bv bvVar = this.f17771a;
            if (i6 >= bvVar.f13575u) {
                break;
            }
            C1120ff ffVar = (C1120ff) bvVar.get(i6);
            ffVar.j();
            if (ffVar.f()) {
                arrayList.add(ffVar);
            }
            i6++;
        }
        this.f17773c = new ByteBuffer[arrayList.size()];
        for (int i7 = 0; i7 <= e(); i7++) {
            this.f17773c[i7] = ((C1120ff) arrayList.get(i7)).e();
        }
    }

    public final boolean c() {
        if (!this.f17774d || !((C1120ff) this.f17772b.get(e())).g() || this.f17773c[e()].hasRemaining()) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        if (!this.f17772b.isEmpty()) {
            return true;
        }
        return false;
    }

    public final int e() {
        return this.f17773c.length - 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1952ye) {
            C1952ye yeVar = (C1952ye) obj;
            C0960bv bvVar = this.f17771a;
            if (bvVar.f13575u == yeVar.f17771a.f13575u) {
                int i6 = 0;
                while (i6 < bvVar.f13575u) {
                    if (bvVar.get(i6) == yeVar.f17771a.get(i6)) {
                        i6++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(ByteBuffer byteBuffer) {
        boolean z3;
        ByteBuffer byteBuffer2;
        do {
            z3 = false;
            for (int i6 = 0; i6 <= e(); i6++) {
                if (!this.f17773c[i6].hasRemaining()) {
                    ArrayList arrayList = this.f17772b;
                    C1120ff ffVar = (C1120ff) arrayList.get(i6);
                    if (!ffVar.g()) {
                        if (i6 > 0) {
                            byteBuffer2 = this.f17773c[i6 - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = C1120ff.f14163a;
                        }
                        ffVar.b(byteBuffer2);
                        this.f17773c[i6] = ffVar.e();
                        boolean z6 = true;
                        if (((long) byteBuffer2.remaining()) - ((long) byteBuffer2.remaining()) <= 0 && !this.f17773c[i6].hasRemaining()) {
                            z6 = false;
                        }
                        z3 |= z6;
                    } else if (!this.f17773c[i6].hasRemaining() && i6 < e()) {
                        ((C1120ff) arrayList.get(i6 + 1)).h();
                    }
                }
            }
        } while (z3);
    }

    public final int hashCode() {
        return this.f17771a.hashCode();
    }
}
