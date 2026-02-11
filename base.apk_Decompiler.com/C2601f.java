package q2;

import dalvik.system.PathClassLoader;

/* renamed from: q2.f  reason: case insensitive filesystem */
public final class C2601f extends PathClassLoader {
    public final Class loadClass(String str, boolean z3) {
        if (!str.startsWith("java.") && !str.startsWith("android.")) {
            try {
                return findClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.loadClass(str, z3);
    }
}
