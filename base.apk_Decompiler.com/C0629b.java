package b4;

import A.d;
import a4.C0501b;
import android.util.Log;
import c4.b;
import com.google.firebase.components.ComponentRegistrar;
import f3.C2274g;
import java.lang.reflect.InvocationTargetException;

/* renamed from: b4.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0629b implements C0501b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8443a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f8444b;

    public /* synthetic */ C0629b(int i6, Object obj) {
        this.f8443a = i6;
        this.f8444b = obj;
    }

    public final Object get() {
        switch (this.f8443a) {
            case 0:
                return new b((C2274g) this.f8444b);
            case 1:
                String str = (String) this.f8444b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    }
                    throw new RuntimeException("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e4) {
                    throw new RuntimeException(d.k("Could not instantiate ", str, "."), e4);
                } catch (InstantiationException e6) {
                    throw new RuntimeException(d.k("Could not instantiate ", str, "."), e6);
                } catch (NoSuchMethodException e7) {
                    throw new RuntimeException(d.j("Could not instantiate ", str), e7);
                } catch (InvocationTargetException e8) {
                    throw new RuntimeException(d.j("Could not instantiate ", str), e8);
                }
            default:
                return (ComponentRegistrar) this.f8444b;
        }
    }
}
