package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

public abstract class Uw {
    static {
        Logger.getLogger(Uw.class.getName());
        new ConcurrentHashMap();
        HashSet hashSet = new HashSet();
        hashSet.add(Iw.class);
        hashSet.add(Jw.class);
        hashSet.add(Vw.class);
        hashSet.add(Lw.class);
        hashSet.add(Kw.class);
        hashSet.add(Qw.class);
        hashSet.add(C1797uz.class);
        hashSet.add(Sw.class);
        hashSet.add(Tw.class);
        Collections.unmodifiableSet(hashSet);
    }

    public static Object a(C1414mA mAVar, Class cls) {
        String A2 = mAVar.A();
        C1283jB z3 = mAVar.z();
        C1577py c2 = C1357ky.f14925d.c(A2);
        boolean equals = c2.f16014b.equals(cls);
        Class cls2 = c2.f16014b;
        if (equals) {
            return ((Qy) Cy.f9244b.f9245a.get()).a(Dy.f9403b.a(Ty.a(c2.f16013a, z3, c2.f16015c, HA.RAW, (Integer) null)), cls2);
        }
        String name = cls.getName();
        String valueOf = String.valueOf(C1577py.class);
        String obj = cls2.toString();
        throw new GeneralSecurityException("Primitive type " + name + " not supported by key manager of type " + valueOf + ", which only supports: " + obj);
    }
}
