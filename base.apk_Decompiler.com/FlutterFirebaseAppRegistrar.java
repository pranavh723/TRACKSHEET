package io.flutter.plugins.firebase.crashlytics;

import Y0.P;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;
import o3.C2505b;

public class FlutterFirebaseAppRegistrar implements ComponentRegistrar {
    public List<C2505b> getComponents() {
        return Collections.singletonList(P.h(BuildConfig.LIBRARY_NAME, BuildConfig.LIBRARY_VERSION));
    }
}
