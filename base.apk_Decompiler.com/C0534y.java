package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: androidx.datastore.preferences.protobuf.y  reason: case insensitive filesystem */
public abstract class C0534y {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f7775a = Charset.forName("UTF-8");

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f7776b;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f7776b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C0518h(bArr, 0, 0, false).h(0);
        } catch (A e4) {
            throw new IllegalArgumentException(e4);
        }
    }

    public static void a(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
