package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0520j;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public abstract class GB {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f9722a = Charset.forName("UTF-8");

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f9723b;

    /* renamed from: c  reason: collision with root package name */
    public static final ByteBuffer f9724c;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f9723b = bArr;
        f9724c = ByteBuffer.wrap(bArr);
        C0520j.H(bArr, 0, 0);
    }
}
