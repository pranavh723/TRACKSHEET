package io.flutter.plugins.firebase.core;

import G2.i;
import f3.C2274g;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public interface FlutterFirebasePlugin {
    public static final ExecutorService cachedThreadPool = Executors.newCachedThreadPool();

    i didReinitializeFirebaseCore();

    i getPluginConstantsForFirebaseApp(C2274g gVar);
}
