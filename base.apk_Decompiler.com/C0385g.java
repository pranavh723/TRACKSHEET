package S3;

import F3.c;
import T3.g;
import T3.h;
import java.util.HashMap;
import java.util.Map;

/* renamed from: S3.g  reason: case insensitive filesystem */
public final class C0385g {

    /* renamed from: a  reason: collision with root package name */
    public final int f5583a;

    /* renamed from: b  reason: collision with root package name */
    public final c f5584b;

    public C0385g(int i6, c cVar) {
        this.f5583a = i6;
        this.f5584b = cVar;
    }

    public static C0385g a(int i6, HashMap hashMap) {
        c cVar = g.f5902a;
        for (Map.Entry entry : hashMap.entrySet()) {
            cVar = cVar.k((h) entry.getKey(), ((A) entry.getValue()).f5489a);
        }
        return new C0385g(i6, cVar);
    }
}
