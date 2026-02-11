package x3;

import android.os.Build;
import n.C2477s;

/* renamed from: x3.n0  reason: case insensitive filesystem */
public final class C2897n0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f22914a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22915b;

    /* renamed from: c  reason: collision with root package name */
    public final long f22916c;

    /* renamed from: d  reason: collision with root package name */
    public final long f22917d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f22918e;

    /* renamed from: f  reason: collision with root package name */
    public final int f22919f;

    public C2897n0(int i6, int i7, long j, long j5, boolean z3, int i8) {
        String str = Build.MODEL;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.PRODUCT;
        this.f22914a = i6;
        if (str != null) {
            this.f22915b = i7;
            this.f22916c = j;
            this.f22917d = j5;
            this.f22918e = z3;
            this.f22919f = i8;
            if (str2 == null) {
                throw new NullPointerException("Null manufacturer");
            } else if (str3 == null) {
                throw new NullPointerException("Null modelClass");
            }
        } else {
            throw new NullPointerException("Null model");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0007, code lost:
        r5 = (x3.C2897n0) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            if (r5 != r4) goto L_0x0003
            goto L_0x0049
        L_0x0003:
            boolean r0 = r5 instanceof x3.C2897n0
            if (r0 == 0) goto L_0x004b
            x3.n0 r5 = (x3.C2897n0) r5
            int r0 = r5.f22914a
            int r1 = r4.f22914a
            if (r1 != r0) goto L_0x004b
            java.lang.String r0 = android.os.Build.MODEL
            boolean r0 = r0.equals(r0)
            if (r0 == 0) goto L_0x004b
            int r0 = r4.f22915b
            int r1 = r5.f22915b
            if (r0 != r1) goto L_0x004b
            long r0 = r4.f22916c
            long r2 = r5.f22916c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x004b
            long r0 = r4.f22917d
            long r2 = r5.f22917d
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x004b
            boolean r0 = r4.f22918e
            boolean r1 = r5.f22918e
            if (r0 != r1) goto L_0x004b
            int r0 = r4.f22919f
            int r5 = r5.f22919f
            if (r0 != r5) goto L_0x004b
            java.lang.String r5 = android.os.Build.MANUFACTURER
            boolean r5 = r5.equals(r5)
            if (r5 == 0) goto L_0x004b
            java.lang.String r5 = android.os.Build.PRODUCT
            boolean r5 = r5.equals(r5)
            if (r5 == 0) goto L_0x004b
        L_0x0049:
            r5 = 1
            return r5
        L_0x004b:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.C2897n0.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        long j = this.f22916c;
        long j5 = this.f22917d;
        int hashCode = (((((((((this.f22914a ^ 1000003) * 1000003) ^ Build.MODEL.hashCode()) * 1000003) ^ this.f22915b) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        if (this.f22918e) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return Build.PRODUCT.hashCode() ^ ((((((hashCode ^ i6) * 1000003) ^ this.f22919f) * 1000003) ^ Build.MANUFACTURER.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceData{arch=");
        sb.append(this.f22914a);
        sb.append(", model=");
        sb.append(Build.MODEL);
        sb.append(", availableProcessors=");
        sb.append(this.f22915b);
        sb.append(", totalRam=");
        sb.append(this.f22916c);
        sb.append(", diskSpace=");
        sb.append(this.f22917d);
        sb.append(", isEmulator=");
        sb.append(this.f22918e);
        sb.append(", state=");
        sb.append(this.f22919f);
        sb.append(", manufacturer=");
        sb.append(Build.MANUFACTURER);
        sb.append(", modelClass=");
        return C2477s.h(sb, Build.PRODUCT, "}");
    }
}
