package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b  reason: case insensitive filesystem */
public final class C0594b {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f8234a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f8235b;

    public C0594b(HashMap hashMap) {
        this.f8235b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            C0606n nVar = (C0606n) entry.getValue();
            List list = (List) this.f8234a.get(nVar);
            if (list == null) {
                list = new ArrayList();
                this.f8234a.put(nVar, list);
            }
            list.add((C0595c) entry.getKey());
        }
    }

    public static void a(List list, C0612u uVar, C0606n nVar, C0611t tVar) {
        if (list != null) {
            int size = list.size() - 1;
            while (size >= 0) {
                C0595c cVar = (C0595c) list.get(size);
                cVar.getClass();
                try {
                    int i6 = cVar.f8236a;
                    Method method = cVar.f8237b;
                    if (i6 == 0) {
                        method.invoke(tVar, new Object[0]);
                    } else if (i6 == 1) {
                        method.invoke(tVar, new Object[]{uVar});
                    } else if (i6 == 2) {
                        method.invoke(tVar, new Object[]{uVar, nVar});
                    }
                    size--;
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Failed to call observer method", e4.getCause());
                } catch (IllegalAccessException e6) {
                    throw new RuntimeException(e6);
                }
            }
        }
    }
}
