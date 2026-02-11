package w3;

import A3.e;
import p1.C2570a;

/* renamed from: w3.f  reason: case insensitive filesystem */
public final class C2790f implements C2795k {

    /* renamed from: t  reason: collision with root package name */
    public static final C2570a f22278t = new C2570a(11);

    /* renamed from: r  reason: collision with root package name */
    public final Object f22279r;

    /* renamed from: s  reason: collision with root package name */
    public Object f22280s;

    public C2790f(e eVar) {
        this.f22279r = eVar;
        this.f22280s = f22278t;
    }

    public void a(C2794j jVar, int i6) {
        int[] iArr = (int[]) this.f22280s;
        try {
            jVar.read((byte[]) this.f22279r, iArr[0], i6);
            iArr[0] = iArr[0] + i6;
        } finally {
            jVar.close();
        }
    }

    public C2790f(byte[] bArr, int[] iArr) {
        this.f22279r = bArr;
        this.f22280s = iArr;
    }
}
