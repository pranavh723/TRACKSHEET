package androidx.glance.appwidget.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: androidx.glance.appwidget.protobuf.m  reason: case insensitive filesystem */
public final class C0580m {

    /* renamed from: a  reason: collision with root package name */
    public static volatile C0580m f8165a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0580m f8166b;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.glance.appwidget.protobuf.m, java.lang.Object] */
    static {
        ? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        f8166b = obj;
    }

    public static C0580m a() {
        C0580m mVar;
        S s6 = S.f8117c;
        C0580m mVar2 = f8165a;
        if (mVar2 != null) {
            return mVar2;
        }
        synchronized (C0580m.class) {
            try {
                mVar = f8165a;
                if (mVar == null) {
                    Class cls = C0579l.f8164a;
                    C0580m mVar3 = null;
                    if (cls != null) {
                        try {
                            mVar3 = (C0580m) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke((Object) null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    if (mVar3 != null) {
                        mVar = mVar3;
                    } else {
                        mVar = f8166b;
                    }
                    f8165a = mVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }
}
