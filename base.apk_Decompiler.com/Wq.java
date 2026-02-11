package com.google.android.gms.internal.ads;

import M1.b1;
import M1.h1;
import android.location.Location;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public final class Wq implements Vq {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f12651a;

    public Wq(b1 b1Var, String str, int i6, String str2, h1 h1Var) {
        HashSet hashSet = new HashSet(Arrays.asList(str2.split(",")));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        arrayList.add(str);
        if (hashSet.contains("networkType")) {
            arrayList.add(Integer.valueOf(i6));
        }
        if (hashSet.contains("birthday")) {
            arrayList.add(Long.valueOf(b1Var.f2947s));
        }
        if (hashSet.contains("extras")) {
            arrayList.add(a(b1Var.f2948t));
        } else if (hashSet.contains("npa")) {
            arrayList.add(b1Var.f2948t.getString("npa"));
        }
        if (hashSet.contains("gender")) {
            arrayList.add(Integer.valueOf(b1Var.f2949u));
        }
        if (hashSet.contains("keywords")) {
            List list = b1Var.f2950v;
            if (list != null) {
                arrayList.add(list.toString());
            } else {
                arrayList.add((Object) null);
            }
        }
        if (hashSet.contains("isTestDevice")) {
            arrayList.add(Boolean.valueOf(b1Var.f2951w));
        }
        if (hashSet.contains("tagForChildDirectedTreatment")) {
            arrayList.add(Integer.valueOf(b1Var.f2952x));
        }
        if (hashSet.contains("manualImpressionsEnabled")) {
            arrayList.add(Boolean.valueOf(b1Var.f2953y));
        }
        if (hashSet.contains("publisherProvidedId")) {
            arrayList.add(b1Var.f2954z);
        }
        if (hashSet.contains("location")) {
            Location location = b1Var.f2932B;
            if (location != null) {
                arrayList.add(location.toString());
            } else {
                arrayList.add((Object) null);
            }
        }
        if (hashSet.contains("contentUrl")) {
            arrayList.add(b1Var.f2933C);
        }
        if (hashSet.contains("networkExtras")) {
            arrayList.add(a(b1Var.f2934D));
        }
        if (hashSet.contains("customTargeting")) {
            arrayList.add(a(b1Var.E));
        }
        if (hashSet.contains("categoryExclusions")) {
            List list2 = b1Var.f2935F;
            if (list2 != null) {
                arrayList.add(list2.toString());
            } else {
                arrayList.add((Object) null);
            }
        }
        if (hashSet.contains("requestAgent")) {
            arrayList.add(b1Var.f2936G);
        }
        if (hashSet.contains("requestPackage")) {
            arrayList.add(b1Var.f2937H);
        }
        if (hashSet.contains("isDesignedForFamilies")) {
            arrayList.add(Boolean.valueOf(b1Var.I));
        }
        if (hashSet.contains("tagForUnderAgeOfConsent")) {
            arrayList.add(Integer.valueOf(b1Var.f2939K));
        }
        if (hashSet.contains("maxAdContentRating")) {
            arrayList.add(b1Var.f2940L);
        }
        if (hashSet.contains("orientation")) {
            if (h1Var != null) {
                arrayList.add(Integer.valueOf(h1Var.f3001r));
            } else {
                arrayList.add((Object) null);
            }
        }
        this.f12651a = arrayList.toArray();
    }

    public static String a(Bundle bundle) {
        String str;
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = bundle.get((String) it.next());
            if (obj == null) {
                str = "null";
            } else if (obj instanceof Bundle) {
                str = a((Bundle) obj);
            } else {
                str = obj.toString();
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Wq)) {
            return false;
        }
        return Arrays.equals(this.f12651a, ((Wq) obj).f12651a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12651a);
    }

    public final String toString() {
        Object[] objArr = this.f12651a;
        int hashCode = Arrays.hashCode(objArr);
        String arrays = Arrays.toString(objArr);
        return "[PoolKey#" + hashCode + " " + arrays + "]";
    }
}
