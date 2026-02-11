package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.sD  reason: case insensitive filesystem */
public final class C1680sD implements C1461nD {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f16435c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final List f16436a;

    /* renamed from: b  reason: collision with root package name */
    public final List f16437b;

    static {
        C1505oD.a(Collections.EMPTY_SET);
    }

    public /* synthetic */ C1680sD(List list, List list2) {
        this.f16436a = list;
        this.f16437b = list2;
    }

    public static C0956br a(int i6, int i7) {
        return new C0956br(i6, i7);
    }

    /* renamed from: b */
    public final Set e() {
        int i6;
        List list = this.f16436a;
        int size = list.size();
        List list2 = this.f16437b;
        ArrayList arrayList = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            Collection collection = (Collection) ((C1636rD) list2.get(i7)).e();
            size += collection.size();
            arrayList.add(collection);
        }
        if (size < 3) {
            i6 = size + 1;
        } else if (size < 1073741824) {
            i6 = (int) ((((float) size) / 0.75f) + 1.0f);
        } else {
            i6 = Integer.MAX_VALUE;
        }
        HashSet hashSet = new HashSet(i6);
        int size3 = list.size();
        for (int i8 = 0; i8 < size3; i8++) {
            Object e4 = ((C1636rD) list.get(i8)).e();
            e4.getClass();
            hashSet.add(e4);
        }
        int size4 = arrayList.size();
        for (int i9 = 0; i9 < size4; i9++) {
            for (Object next : (Collection) arrayList.get(i9)) {
                next.getClass();
                hashSet.add(next);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
