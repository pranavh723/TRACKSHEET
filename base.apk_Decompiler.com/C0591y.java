package androidx.glance.appwidget.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: androidx.glance.appwidget.protobuf.y  reason: case insensitive filesystem */
public abstract class C0591y {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f8181a = Charset.forName("UTF-8");

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f8182b;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f8182b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        if (length >= 0) {
            int i6 = (0 - 0) + length;
            if (i6 < 0) {
                throw A.c();
            } else if (i6 > Integer.MAX_VALUE) {
                try {
                    throw A.d();
                } catch (A e4) {
                    throw new IllegalArgumentException(e4);
                }
            }
        } else {
            throw A.b();
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
