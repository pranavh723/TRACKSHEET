package com.google.protobuf;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.a  reason: case insensitive filesystem */
public abstract class C2179a {
    protected int memoizedHashCode;

    public static void b(List list, List list2) {
        Charset charset = L.f18976a;
        list.getClass();
        if (list instanceof Q) {
            List o6 = ((Q) list).o();
            Q q6 = (Q) list2;
            int size = list2.size();
            for (Object next : o6) {
                if (next == null) {
                    String str = "Element at index " + (q6.size() - size) + " is null.";
                    for (int size2 = q6.size() - 1; size2 >= size; size2--) {
                        q6.remove(size2);
                    }
                    throw new NullPointerException(str);
                } else if (next instanceof C2201l) {
                    q6.d((C2201l) next);
                } else {
                    q6.add((String) next);
                }
            }
        } else if (list instanceof C2202l0) {
            list2.addAll(list);
        } else {
            if (list2 instanceof ArrayList) {
                ((ArrayList) list2).ensureCapacity(list.size() + list2.size());
            }
            int size3 = list2.size();
            for (Object next2 : list) {
                if (next2 == null) {
                    String str2 = "Element at index " + (list2.size() - size3) + " is null.";
                    for (int size4 = list2.size() - 1; size4 >= size3; size4--) {
                        list2.remove(size4);
                    }
                    throw new NullPointerException(str2);
                }
                list2.add(next2);
            }
        }
    }

    public abstract int c(C2213r0 r0Var);

    public final byte[] d() {
        try {
            int c2 = ((D) this).c((C2213r0) null);
            byte[] bArr = new byte[c2];
            Logger logger = r.f19112d;
            C2209p pVar = new C2209p(bArr, 0, c2);
            e(pVar);
            if (pVar.a0() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e4) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e4);
        }
    }

    public abstract void e(r rVar);
}
