package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0520j;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.crypto.tink.shaded.protobuf.z  reason: case insensitive filesystem */
public abstract class C2171z {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f18769a = Charset.forName("UTF-8");

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f18770b;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f18770b = bArr;
        ByteBuffer.wrap(bArr);
        C0520j.f(bArr, 0, 0, false);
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
