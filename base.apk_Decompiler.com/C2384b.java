package l;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* renamed from: l.b  reason: case insensitive filesystem */
public final class C2384b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: c  reason: collision with root package name */
    public static final Class[] f20344c = {MenuItem.class};

    /* renamed from: a  reason: collision with root package name */
    public Object f20345a;

    /* renamed from: b  reason: collision with root package name */
    public Method f20346b;

    public final boolean onMenuItemClick(MenuItem menuItem) {
        Method method = this.f20346b;
        try {
            Class<?> returnType = method.getReturnType();
            Class<?> cls = Boolean.TYPE;
            Object obj = this.f20345a;
            if (returnType == cls) {
                return ((Boolean) method.invoke(obj, new Object[]{menuItem})).booleanValue();
            }
            method.invoke(obj, new Object[]{menuItem});
            return true;
        } catch (Exception e4) {
            throw new RuntimeException(e4);
        }
    }
}
