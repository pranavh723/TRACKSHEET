package T;

import H5.j;
import java.io.File;
import java.util.LinkedHashSet;
import m5.C2402a;
import n5.h;
import n5.i;

/* renamed from: T.n  reason: case insensitive filesystem */
public final class C0415n extends i implements C2402a {

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f5840s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ P f5841t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0415n(P p6, int i6) {
        super(0);
        this.f5840s = i6;
        this.f5841t = p6;
    }

    public final Object a() {
        switch (this.f5840s) {
            case 0:
                return ((Y) this.f5841t.j.getValue()).f5758b;
            default:
                V v6 = this.f5841t.f5720a;
                File canonicalFile = ((File) v6.f5743b.a()).getCanonicalFile();
                synchronized (V.f5741d) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = V.f5740c;
                    if (!linkedHashSet.contains(absolutePath)) {
                        h.d("path", absolutePath);
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new Y(canonicalFile, (k0) v6.f5742a.d(canonicalFile), new j(3, canonicalFile));
        }
    }
}
