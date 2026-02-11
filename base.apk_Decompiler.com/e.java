package P0;

import androidx.window.extensions.WindowExtensionsProvider;
import n5.q;

public abstract class e {
    static {
        q.a(e.class).c();
    }

    public static int a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return 0;
        }
    }
}
