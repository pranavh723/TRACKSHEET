package io.flutter.plugins.webviewflutter;

/* renamed from: io.flutter.plugins.webviewflutter.a  reason: case insensitive filesystem */
public final /* synthetic */ class C2357a implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ AndroidWebkitLibraryPigeonInstanceManager f20122r;

    public /* synthetic */ C2357a(AndroidWebkitLibraryPigeonInstanceManager androidWebkitLibraryPigeonInstanceManager) {
        this.f20122r = androidWebkitLibraryPigeonInstanceManager;
    }

    public final void run() {
        AndroidWebkitLibraryPigeonInstanceManager.releaseAllFinalizedInstancesRunnable$lambda$0(this.f20122r);
    }
}
