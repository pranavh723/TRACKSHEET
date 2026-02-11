package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* renamed from: androidx.datastore.preferences.protobuf.l  reason: case insensitive filesystem */
public final class C0522l extends IOException {
    public /* synthetic */ C0522l(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0522l(long r2, long r4, int r6, java.lang.IndexOutOfBoundsException r7, int r8) {
        /*
            r1 = this;
            switch(r8) {
                case 4: goto L_0x0026;
                default: goto L_0x0003;
            }
        L_0x0003:
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r8 = "Pos: "
            java.lang.String r0 = ", limit: "
            java.lang.StringBuilder r2 = n.C2477s.j(r2, r8, r0)
            r2.append(r4)
            java.lang.String r3 = ", len: "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
            java.lang.String r2 = r3.concat(r2)
            r1.<init>(r2, r7)
            return
        L_0x0026:
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r8 = "Pos: "
            java.lang.String r0 = ", limit: "
            java.lang.StringBuilder r2 = n.C2477s.j(r2, r8, r0)
            r2.append(r4)
            java.lang.String r3 = ", len: "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
            java.lang.String r2 = r3.concat(r2)
            r1.<init>(r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0522l.<init>(long, long, int, java.lang.IndexOutOfBoundsException, int):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0522l(int r5, int r6, int r7, java.lang.IndexOutOfBoundsException r8) {
        /*
            r4 = this;
            long r0 = (long) r5
            long r5 = (long) r6
            java.util.Locale r2 = java.util.Locale.US
            java.lang.String r2 = "Pos: "
            java.lang.String r3 = ", limit: "
            java.lang.StringBuilder r0 = n.C2477s.j(r0, r2, r3)
            r0.append(r5)
            java.lang.String r5 = ", len: "
            r0.append(r5)
            r0.append(r7)
            java.lang.String r5 = r0.toString()
            java.lang.String r6 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
            java.lang.String r5 = r6.concat(r5)
            r4.<init>(r5, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0522l.<init>(int, int, int, java.lang.IndexOutOfBoundsException):void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0522l(String str, IndexOutOfBoundsException indexOutOfBoundsException, int i6) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
        switch (i6) {
            case 6:
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
                return;
            default:
                return;
        }
    }
}
