package j$.time.chrono;

import j$.time.b;
import j$.time.temporal.a;
import j$.time.temporal.m;
import j$.time.temporal.q;
import j$.time.temporal.s;
import j$.time.temporal.w;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;

/* renamed from: j$.time.chrono.h  reason: case insensitive filesystem */
final class C2974h implements q, Serializable {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f23296e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* renamed from: a  reason: collision with root package name */
    private final l f23297a;

    /* renamed from: b  reason: collision with root package name */
    final int f23298b;

    /* renamed from: c  reason: collision with root package name */
    final int f23299c;

    /* renamed from: d  reason: collision with root package name */
    final int f23300d;

    static {
        b.b(new Object[]{j$.time.temporal.b.YEARS, j$.time.temporal.b.MONTHS, j$.time.temporal.b.DAYS});
    }

    C2974h(l lVar, int i6, int i7, int i8) {
        this.f23297a = lVar;
        this.f23298b = i6;
        this.f23299c = i7;
        this.f23300d = i8;
    }

    public final String toString() {
        l lVar = this.f23297a;
        int i6 = this.f23300d;
        int i7 = this.f23299c;
        int i8 = this.f23298b;
        if (i8 == 0 && i7 == 0 && i6 == 0) {
            String lVar2 = lVar.toString();
            return lVar2 + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lVar.toString());
        sb.append(" P");
        if (i8 != 0) {
            sb.append(i8);
            sb.append('Y');
        }
        if (i7 != 0) {
            sb.append(i7);
            sb.append('M');
        }
        if (i6 != 0) {
            sb.append(i6);
            sb.append('D');
        }
        return sb.toString();
    }

    public final m p(m mVar) {
        l lVar = (l) mVar.a(s.a());
        l lVar2 = this.f23297a;
        if (lVar == null || lVar2.equals(lVar)) {
            int i6 = this.f23298b;
            int i7 = this.f23299c;
            if (i7 != 0) {
                w U = lVar2.U(a.MONTH_OF_YEAR);
                long d6 = (!U.g() || !U.h()) ? -1 : (U.d() - U.e()) + 1;
                if (d6 > 0) {
                    mVar = mVar.d((((long) i6) * d6) + ((long) i7), j$.time.temporal.b.MONTHS);
                } else {
                    if (i6 != 0) {
                        mVar = mVar.d((long) i6, j$.time.temporal.b.YEARS);
                    }
                    mVar = mVar.d((long) i7, j$.time.temporal.b.MONTHS);
                }
            } else if (i6 != 0) {
                mVar = mVar.d((long) i6, j$.time.temporal.b.YEARS);
            }
            int i8 = this.f23300d;
            return i8 != 0 ? mVar.d((long) i8, j$.time.temporal.b.DAYS) : mVar;
        }
        String s6 = lVar2.s();
        String s7 = lVar.s();
        throw new RuntimeException("Chronology mismatch, expected: " + s6 + ", actual: " + s7);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        r5 = (j$.time.chrono.C2974h) r5;
        r1 = r5.f23298b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof j$.time.chrono.C2974h
            r2 = 0
            if (r1 == 0) goto L_0x0028
            j$.time.chrono.h r5 = (j$.time.chrono.C2974h) r5
            int r1 = r5.f23298b
            int r3 = r4.f23298b
            if (r3 != r1) goto L_0x0028
            int r1 = r4.f23299c
            int r3 = r5.f23299c
            if (r1 != r3) goto L_0x0028
            int r1 = r4.f23300d
            int r3 = r5.f23300d
            if (r1 != r3) goto L_0x0028
            j$.time.chrono.l r1 = r4.f23297a
            j$.time.chrono.l r5 = r5.f23297a
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0028
            return r0
        L_0x0028:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.C2974h.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return this.f23297a.hashCode() ^ (Integer.rotateLeft(this.f23300d, 16) + (Integer.rotateLeft(this.f23299c, 8) + this.f23298b));
    }

    /* access modifiers changed from: protected */
    public Object writeReplace() {
        return new E((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeUTF(this.f23297a.s());
        objectOutput.writeInt(this.f23298b);
        objectOutput.writeInt(this.f23299c);
        objectOutput.writeInt(this.f23300d);
    }
}
