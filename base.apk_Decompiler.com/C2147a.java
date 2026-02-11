package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* renamed from: com.google.crypto.tink.shaded.protobuf.a  reason: case insensitive filesystem */
public abstract class C2147a implements M {
    protected int memoizedHashCode;

    public abstract int b(X x6);

    public final String c(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract C2165t d();

    public final byte[] e() {
        try {
            int b6 = ((C2167v) this).b((X) null);
            byte[] bArr = new byte[b6];
            C2157k kVar = new C2157k(b6, bArr);
            g(kVar);
            if (b6 - kVar.f18751g == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e4) {
            throw new RuntimeException(c("byte array"), e4);
        }
    }

    public final C2153g f() {
        try {
            int b6 = ((C2167v) this).b((X) null);
            C2153g gVar = C2154h.f18727s;
            byte[] bArr = new byte[b6];
            C2157k kVar = new C2157k(b6, bArr);
            g(kVar);
            if (kVar.f18750f - kVar.f18751g == 0) {
                return new C2153g(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e4) {
            throw new RuntimeException(c("ByteString"), e4);
        }
    }

    public abstract void g(C2157k kVar);
}
