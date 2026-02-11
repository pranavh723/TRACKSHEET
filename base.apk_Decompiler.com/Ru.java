package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

public enum Ru implements Iterator {
    ;

    public final boolean hasNext() {
        return false;
    }

    public final Object next() {
        throw new NoSuchElementException();
    }

    public final void remove() {
        I7.S("no calls to next() since the last call to remove()", false);
    }
}
