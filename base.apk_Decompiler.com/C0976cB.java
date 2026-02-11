package com.google.android.gms.internal.ads;

import A.d;
import androidx.fragment.app.C0564w;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.cB  reason: case insensitive filesystem */
public abstract class C0976cB {
    protected int zzq;

    public static void c(AbstractCollection abstractCollection, List list) {
        Charset charset = GB.f9722a;
        abstractCollection.getClass();
        if (abstractCollection instanceof XB) {
            list.addAll(abstractCollection);
            return;
        }
        int size = abstractCollection.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof ZB) {
            ZB zb = (ZB) list;
            int i6 = ((ZB) list).f13052t + size;
            int length = zb.f13051s.length;
            if (i6 > length) {
                if (length != 0) {
                    while (length < i6) {
                        length = C0564w.j(length, 3, 2, 1, 10);
                    }
                    zb.f13051s = Arrays.copyOf(zb.f13051s, length);
                } else {
                    zb.f13051s = new Object[Math.max(i6, 10)];
                }
            }
        }
        int size2 = list.size();
        if (!(abstractCollection instanceof List) || !(abstractCollection instanceof RandomAccess)) {
            for (Object next : abstractCollection) {
                if (next != null) {
                    list.add(next);
                } else {
                    C1854wB.e(size2, list);
                    throw null;
                }
            }
            return;
        }
        List list2 = (List) abstractCollection;
        int size3 = list2.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj = list2.get(i7);
            if (obj != null) {
                list.add(obj);
                i7++;
            } else {
                C1854wB.e(size2, list);
                throw null;
            }
        }
    }

    public abstract int a(C1066eC eCVar);

    public final C1197hB b() {
        try {
            int a6 = ((C1942yB) this).a((C1066eC) null);
            C1197hB hBVar = C1283jB.f14671s;
            byte[] bArr = new byte[a6];
            Logger logger = C1591qB.f16053d;
            C1503oB oBVar = new C1503oB(a6, bArr);
            ((C1942yB) this).q(oBVar);
            if (a6 - oBVar.f15521h == 0) {
                return new C1197hB(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e4) {
            throw new RuntimeException(e("ByteString"), e4);
        }
    }

    public final byte[] d() {
        try {
            int a6 = ((C1942yB) this).a((C1066eC) null);
            byte[] bArr = new byte[a6];
            Logger logger = C1591qB.f16053d;
            C1503oB oBVar = new C1503oB(a6, bArr);
            ((C1942yB) this).q(oBVar);
            if (a6 - oBVar.f15521h == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e4) {
            throw new RuntimeException(e("byte array"), e4);
        }
    }

    public final String e(String str) {
        return d.l("Serializing ", getClass().getName(), " to a ", str, " threw an IOException (should never happen).");
    }
}
