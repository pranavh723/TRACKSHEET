package io.flutter.plugins.webviewflutter;

import A.d;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.flutter.plugins.webviewflutter.WebViewProxyApi;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import n5.e;
import n5.h;
import n5.s;

public final class AndroidWebkitLibraryPigeonInstanceManager {
    public static final Companion Companion = new Companion((e) null);
    private static final long minHostCreatedIdentifier = 65536;
    private static final String tag = "PigeonInstanceManager";
    private long clearFinalizedWeakReferencesInterval;
    private final PigeonFinalizationListener finalizationListener;
    private final Handler handler;
    private boolean hasFinalizationListenerStopped;
    private final WeakHashMap<IdentityWeakReference<Object>, Long> identifiers = new WeakHashMap<>();
    private long nextIdentifier;
    private final ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
    private final Runnable releaseAllFinalizedInstancesRunnable;
    private final HashMap<Long, Object> strongInstances = new HashMap<>();
    private final HashMap<Long, IdentityWeakReference<Object>> weakInstances = new HashMap<>();
    private final HashMap<IdentityWeakReference<Object>, Long> weakReferencesToIdentifiers = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final AndroidWebkitLibraryPigeonInstanceManager create(PigeonFinalizationListener pigeonFinalizationListener) {
            h.e("finalizationListener", pigeonFinalizationListener);
            return new AndroidWebkitLibraryPigeonInstanceManager(pigeonFinalizationListener);
        }

        private Companion() {
        }
    }

    public static final class IdentityWeakReference<T> extends WeakReference<T> {
        private final int savedHashCode;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public IdentityWeakReference(T t4) {
            this(t4, (ReferenceQueue) null);
            h.e("instance", t4);
        }

        public boolean equals(Object obj) {
            Object obj2 = get();
            if (obj2 != null) {
                if (!(obj instanceof IdentityWeakReference) || ((IdentityWeakReference) obj).get() != obj2) {
                    return false;
                }
                return true;
            } else if (obj == this) {
                return true;
            } else {
                return false;
            }
        }

        public int hashCode() {
            return this.savedHashCode;
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public IdentityWeakReference(T t4, ReferenceQueue<T> referenceQueue) {
            super(t4, referenceQueue);
            h.e("instance", t4);
            this.savedHashCode = System.identityHashCode(t4);
        }
    }

    public interface PigeonFinalizationListener {
        void onFinalize(long j);
    }

    public AndroidWebkitLibraryPigeonInstanceManager(PigeonFinalizationListener pigeonFinalizationListener) {
        h.e("finalizationListener", pigeonFinalizationListener);
        this.finalizationListener = pigeonFinalizationListener;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.handler = handler2;
        C2357a aVar = new C2357a(this);
        this.releaseAllFinalizedInstancesRunnable = aVar;
        this.nextIdentifier = minHostCreatedIdentifier;
        this.clearFinalizedWeakReferencesInterval = 3000;
        handler2.postDelayed(aVar, 3000);
    }

    private final void addInstance(Object obj, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(d.i("Identifier must be >= 0: ", j).toString());
        } else if (!this.weakInstances.containsKey(Long.valueOf(j))) {
            IdentityWeakReference identityWeakReference = new IdentityWeakReference(obj, this.referenceQueue);
            this.identifiers.put(identityWeakReference, Long.valueOf(j));
            this.weakInstances.put(Long.valueOf(j), identityWeakReference);
            this.weakReferencesToIdentifiers.put(identityWeakReference, Long.valueOf(j));
            this.strongInstances.put(Long.valueOf(j), obj);
        } else {
            throw new IllegalArgumentException(d.i("Identifier has already been added: ", j).toString());
        }
    }

    private final void logWarningIfFinalizationListenerHasStopped() {
        if (hasFinalizationListenerStopped()) {
            Log.w(tag, "The manager was used after calls to the PigeonFinalizationListener has been stopped.");
        }
    }

    private final void releaseAllFinalizedInstances() {
        if (!hasFinalizationListenerStopped()) {
            while (true) {
                IdentityWeakReference identityWeakReference = (IdentityWeakReference) this.referenceQueue.poll();
                if (identityWeakReference != null) {
                    Long l5 = (Long) s.a(this.weakReferencesToIdentifiers).remove(identityWeakReference);
                    if (l5 != null) {
                        this.weakInstances.remove(l5);
                        this.strongInstances.remove(l5);
                        this.finalizationListener.onFinalize(l5.longValue());
                    }
                } else {
                    this.handler.postDelayed(this.releaseAllFinalizedInstancesRunnable, this.clearFinalizedWeakReferencesInterval);
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void releaseAllFinalizedInstancesRunnable$lambda$0(AndroidWebkitLibraryPigeonInstanceManager androidWebkitLibraryPigeonInstanceManager) {
        androidWebkitLibraryPigeonInstanceManager.releaseAllFinalizedInstances();
    }

    public final void addDartCreatedInstance(Object obj, long j) {
        h.e("instance", obj);
        logWarningIfFinalizationListenerHasStopped();
        addInstance(obj, j);
    }

    public final long addHostCreatedInstance(Object obj) {
        h.e("instance", obj);
        logWarningIfFinalizationListenerHasStopped();
        if (!containsInstance(obj)) {
            long j = this.nextIdentifier;
            this.nextIdentifier = 1 + j;
            addInstance(obj, j);
            return j;
        }
        Class<?> cls = obj.getClass();
        throw new IllegalArgumentException(("Instance of " + cls + " has already been added.").toString());
    }

    public final void clear() {
        this.identifiers.clear();
        this.weakInstances.clear();
        this.strongInstances.clear();
        this.weakReferencesToIdentifiers.clear();
    }

    public final boolean containsInstance(Object obj) {
        logWarningIfFinalizationListenerHasStopped();
        if (obj == null || !this.identifiers.containsKey(new IdentityWeakReference(obj))) {
            return false;
        }
        return true;
    }

    public final long getClearFinalizedWeakReferencesInterval() {
        return this.clearFinalizedWeakReferencesInterval;
    }

    public final Long getIdentifierForStrongReference(Object obj) {
        logWarningIfFinalizationListenerHasStopped();
        if (obj == null) {
            return null;
        }
        Long l5 = this.identifiers.get(new IdentityWeakReference(obj));
        if (l5 != null) {
            this.strongInstances.put(l5, obj);
        }
        return l5;
    }

    public final <T> T getInstance(long j) {
        logWarningIfFinalizationListenerHasStopped();
        IdentityWeakReference identityWeakReference = this.weakInstances.get(Long.valueOf(j));
        if (identityWeakReference != null) {
            return identityWeakReference.get();
        }
        return null;
    }

    public final boolean hasFinalizationListenerStopped() {
        return this.hasFinalizationListenerStopped;
    }

    public final <T> T remove(long j) {
        logWarningIfFinalizationListenerHasStopped();
        Object instance = getInstance(j);
        if (instance instanceof WebViewProxyApi.WebViewPlatformView) {
            ((WebViewProxyApi.WebViewPlatformView) instance).destroy();
        }
        return this.strongInstances.remove(Long.valueOf(j));
    }

    public final void setClearFinalizedWeakReferencesInterval(long j) {
        this.handler.removeCallbacks(this.releaseAllFinalizedInstancesRunnable);
        this.clearFinalizedWeakReferencesInterval = j;
        releaseAllFinalizedInstances();
    }

    public final void stopFinalizationListener() {
        this.handler.removeCallbacks(this.releaseAllFinalizedInstancesRunnable);
        this.hasFinalizationListenerStopped = true;
    }
}
