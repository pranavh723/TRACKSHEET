package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.tz  reason: case insensitive filesystem */
public abstract class C1753tz {

    /* renamed from: a  reason: collision with root package name */
    public static final C0956br f16828a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0956br f16829b;

    /* renamed from: c  reason: collision with root package name */
    public static final Iy f16830c = new Iy(C1402lz.class, new C1578pz(5));

    /* renamed from: d  reason: collision with root package name */
    public static final Fy f16831d;

    /* renamed from: e  reason: collision with root package name */
    public static final C1489ny f16832e = new C1489ny(C1228hz.class, new C1578pz(7));

    /* renamed from: f  reason: collision with root package name */
    public static final C1401ly f16833f;

    static {
        C0932bB b6 = C0963bz.b("type.googleapis.com/google.crypto.tink.HmacKey");
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HA ha = HA.RAW;
        C1358kz kzVar = C1358kz.f14931e;
        hashMap.put(ha, kzVar);
        hashMap2.put(kzVar, ha);
        HA ha2 = HA.TINK;
        C1358kz kzVar2 = C1358kz.f14928b;
        hashMap.put(ha2, kzVar2);
        hashMap2.put(kzVar2, ha2);
        HA ha3 = HA.LEGACY;
        C1358kz kzVar3 = C1358kz.f14930d;
        hashMap.put(ha3, kzVar3);
        hashMap2.put(kzVar3, ha3);
        HA ha4 = HA.CRUNCHY;
        C1358kz kzVar4 = C1358kz.f14929c;
        hashMap.put(ha4, kzVar4);
        hashMap2.put(kzVar4, ha4);
        f16828a = new C0956br(5, Collections.unmodifiableMap(hashMap), Collections.unmodifiableMap(hashMap2));
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        C1020dA dAVar = C1020dA.SHA1;
        C1314jz jzVar = C1314jz.f14758b;
        hashMap3.put(dAVar, jzVar);
        hashMap4.put(jzVar, dAVar);
        C1020dA dAVar2 = C1020dA.SHA224;
        C1314jz jzVar2 = C1314jz.f14759c;
        hashMap3.put(dAVar2, jzVar2);
        hashMap4.put(jzVar2, dAVar2);
        C1020dA dAVar3 = C1020dA.SHA256;
        C1314jz jzVar3 = C1314jz.f14760d;
        hashMap3.put(dAVar3, jzVar3);
        hashMap4.put(jzVar3, dAVar3);
        C1020dA dAVar4 = C1020dA.SHA384;
        C1314jz jzVar4 = C1314jz.f14761e;
        hashMap3.put(dAVar4, jzVar4);
        hashMap4.put(jzVar4, dAVar4);
        C1020dA dAVar5 = C1020dA.SHA512;
        C1314jz jzVar5 = C1314jz.f14762f;
        hashMap3.put(dAVar5, jzVar5);
        hashMap4.put(jzVar5, dAVar5);
        f16829b = new C0956br(5, Collections.unmodifiableMap(hashMap3), Collections.unmodifiableMap(hashMap4));
        f16831d = new Fy(b6, new C1578pz(6));
        f16833f = new C1401ly(b6, new C1578pz(8));
    }
}
