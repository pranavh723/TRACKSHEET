package w0;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p1.C2572c;
import u3.C2694i;

/* renamed from: w0.a  reason: case insensitive filesystem */
public final class C2763a {

    /* renamed from: c  reason: collision with root package name */
    public static final C2572c f22137c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final LinkedHashMap f22138d = new LinkedHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f22139a;

    /* renamed from: b  reason: collision with root package name */
    public final C2694i f22140b;

    public C2763a(String str, boolean z3) {
        ReentrantLock reentrantLock;
        C2694i iVar;
        synchronized (f22137c) {
            try {
                LinkedHashMap linkedHashMap = f22138d;
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = new ReentrantLock();
                    linkedHashMap.put(str, obj);
                }
                reentrantLock = (ReentrantLock) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f22139a = reentrantLock;
        if (z3) {
            iVar = new C2694i(str);
        } else {
            iVar = null;
        }
        this.f22140b = iVar;
    }
}
