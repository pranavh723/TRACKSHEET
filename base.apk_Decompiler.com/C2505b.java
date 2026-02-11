package o3;

import P5.m;
import com.google.android.gms.internal.ads.Im;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: o3.b  reason: case insensitive filesystem */
public final class C2505b {

    /* renamed from: a  reason: collision with root package name */
    public final String f20867a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f20868b;

    /* renamed from: c  reason: collision with root package name */
    public final Set f20869c;

    /* renamed from: d  reason: collision with root package name */
    public final int f20870d;

    /* renamed from: e  reason: collision with root package name */
    public final int f20871e;

    /* renamed from: f  reason: collision with root package name */
    public final d f20872f;

    /* renamed from: g  reason: collision with root package name */
    public final Set f20873g;

    public C2505b(String str, Set set, Set set2, int i6, int i7, d dVar, Set set3) {
        this.f20867a = str;
        this.f20868b = Collections.unmodifiableSet(set);
        this.f20869c = Collections.unmodifiableSet(set2);
        this.f20870d = i6;
        this.f20871e = i7;
        this.f20872f = dVar;
        this.f20873g = Collections.unmodifiableSet(set3);
    }

    public static Im a(Class cls) {
        return new Im(cls, new Class[0]);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Im, java.lang.Object] */
    public static Im b(p pVar) {
        p[] pVarArr = new p[0];
        ? obj = new Object();
        obj.f10349a = null;
        HashSet hashSet = new HashSet();
        obj.f10352d = hashSet;
        obj.f10353e = new HashSet();
        obj.f10350b = 0;
        obj.f10351c = 0;
        obj.f10355g = new HashSet();
        hashSet.add(pVar);
        for (p d6 : pVarArr) {
            m.d("Null interface", d6);
        }
        Collections.addAll((HashSet) obj.f10352d, pVarArr);
        return obj;
    }

    public static C2505b c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(p.a(cls));
        for (Class cls2 : clsArr) {
            m.d("Null interface", cls2);
            hashSet.add(p.a(cls2));
        }
        return new C2505b((String) null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C2504a(0, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f20868b.toArray()) + ">{" + this.f20870d + ", type=" + this.f20871e + ", deps=" + Arrays.toString(this.f20869c.toArray()) + "}";
    }
}
