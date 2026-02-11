package com.google.protobuf;

import java.util.Iterator;

/* renamed from: com.google.protobuf.h  reason: case insensitive filesystem */
public abstract class C2193h implements Iterator {
    public abstract byte a();

    public final Object next() {
        return Byte.valueOf(a());
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
