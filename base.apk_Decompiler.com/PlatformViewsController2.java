package io.flutter.plugin.platform;

import android.content.Context;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import io.flutter.Log;
import io.flutter.embedding.android.AndroidTouchProcessor;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.android.MotionEventTracker;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.FlutterOverlaySurface;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorView;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.systemchannels.PlatformViewCreationRequest;
import io.flutter.embedding.engine.systemchannels.PlatformViewTouch;
import io.flutter.embedding.engine.systemchannels.PlatformViewsChannel2;
import io.flutter.plugin.editing.TextInputPlugin;
import io.flutter.plugin.editing.a;
import io.flutter.view.AccessibilityBridge;
import java.util.ArrayList;
import java.util.List;

public class PlatformViewsController2 implements PlatformViewsAccessibilityDelegate {
    private static final String TAG = "PlatformViewsController2";
    private final AccessibilityEventsDelegate accessibilityEventsDelegate = new AccessibilityEventsDelegate();
    private final ArrayList<SurfaceControl.Transaction> activeTransactions = new ArrayList<>();
    private AndroidTouchProcessor androidTouchProcessor;
    final PlatformViewsChannel2.PlatformViewsHandler channelHandler = new PlatformViewsChannel2.PlatformViewsHandler() {
        public void clearFocus(int i6) {
            PlatformView platformView = (PlatformView) PlatformViewsController2.this.platformViews.get(i6);
            if (platformView == null) {
                Log.e(PlatformViewsController2.TAG, "Clearing focus on an unknown view with id: " + i6);
                return;
            }
            View view = platformView.getView();
            if (view == null) {
                Log.e(PlatformViewsController2.TAG, "Clearing focus on a null view with id: " + i6);
                return;
            }
            view.clearFocus();
        }

        public void createPlatformView(PlatformViewCreationRequest platformViewCreationRequest) {
            PlatformViewsController2.this.createFlutterPlatformView(platformViewCreationRequest);
        }

        public void dispose(int i6) {
            PlatformView platformView = (PlatformView) PlatformViewsController2.this.platformViews.get(i6);
            if (platformView == null) {
                Log.e(PlatformViewsController2.TAG, "Disposing unknown platform view with id: " + i6);
                return;
            }
            if (platformView.getView() != null) {
                View view = platformView.getView();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            }
            PlatformViewsController2.this.platformViews.remove(i6);
            try {
                platformView.dispose();
            } catch (RuntimeException e4) {
                Log.e(PlatformViewsController2.TAG, "Disposing platform view threw an exception", e4);
            }
            FlutterMutatorView flutterMutatorView = (FlutterMutatorView) PlatformViewsController2.this.platformViewParent.get(i6);
            if (flutterMutatorView != null) {
                flutterMutatorView.removeAllViews();
                flutterMutatorView.unsetOnDescendantFocusChangeListener();
                ViewGroup viewGroup2 = (ViewGroup) flutterMutatorView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(flutterMutatorView);
                }
                PlatformViewsController2.this.platformViewParent.remove(i6);
            }
        }

        public boolean isSurfaceControlEnabled() {
            return PlatformViewsController2.this.isHcppEnabled();
        }

        public void onTouch(PlatformViewTouch platformViewTouch) {
            int i6 = platformViewTouch.viewId;
            float f6 = PlatformViewsController2.this.context.getResources().getDisplayMetrics().density;
            PlatformView platformView = (PlatformView) PlatformViewsController2.this.platformViews.get(i6);
            if (platformView == null) {
                Log.e(PlatformViewsController2.TAG, "Sending touch to an unknown view with id: " + i6);
                return;
            }
            View view = platformView.getView();
            if (view == null) {
                Log.e(PlatformViewsController2.TAG, "Sending touch to a null view with id: " + i6);
                return;
            }
            view.dispatchTouchEvent(PlatformViewsController2.this.toMotionEvent(f6, platformViewTouch));
        }

        public void setDirection(int i6, int i7) {
            PlatformView platformView = (PlatformView) PlatformViewsController2.this.platformViews.get(i6);
            if (platformView == null) {
                Log.e(PlatformViewsController2.TAG, "Setting direction to an unknown view with id: " + i6);
                return;
            }
            View view = platformView.getView();
            if (view == null) {
                Log.e(PlatformViewsController2.TAG, "Setting direction to a null view with id: " + i6);
                return;
            }
            view.setLayoutDirection(i7);
        }
    };
    /* access modifiers changed from: private */
    public Context context;
    private FlutterJNI flutterJNI = null;
    private FlutterView flutterView;
    private final MotionEventTracker motionEventTracker = MotionEventTracker.getInstance();
    private SurfaceControl overlaySurfaceControl = null;
    private Surface overlayerSurface = null;
    private final ArrayList<SurfaceControl.Transaction> pendingTransactions = new ArrayList<>();
    /* access modifiers changed from: private */
    public final SparseArray<FlutterMutatorView> platformViewParent = new SparseArray<>();
    /* access modifiers changed from: private */
    public final SparseArray<PlatformView> platformViews = new SparseArray<>();
    private PlatformViewsChannel2 platformViewsChannel;
    private PlatformViewRegistryImpl registry;
    private TextInputPlugin textInputPlugin;

    private void diposeAllViews() {
        while (this.platformViews.size() > 0) {
            this.channelHandler.dispose(this.platformViews.keyAt(0));
        }
    }

    private float getDisplayDensity() {
        return this.context.getResources().getDisplayMetrics().density;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initializePlatformViewIfNeeded$0(int i6, View view, boolean z3) {
        if (z3) {
            this.platformViewsChannel.invokeViewFocused(i6);
            return;
        }
        TextInputPlugin textInputPlugin2 = this.textInputPlugin;
        if (textInputPlugin2 != null) {
            textInputPlugin2.clearPlatformViewClient(i6);
        }
    }

    private void lockInputConnection(VirtualDisplayController virtualDisplayController) {
        TextInputPlugin textInputPlugin2 = this.textInputPlugin;
        if (textInputPlugin2 != null) {
            textInputPlugin2.lockPlatformViewInputConnection();
            virtualDisplayController.onInputConnectionLocked();
        }
    }

    private void maybeInvokeOnFlutterViewAttached(PlatformView platformView) {
        FlutterView flutterView2 = this.flutterView;
        if (flutterView2 == null) {
            Log.i(TAG, "null flutterView");
        } else {
            platformView.onFlutterViewAttached(flutterView2);
        }
    }

    private static MotionEvent.PointerCoords parsePointerCoords(Object obj, float f6) {
        List list = (List) obj;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.orientation = (float) ((Double) list.get(0)).doubleValue();
        pointerCoords.pressure = (float) ((Double) list.get(1)).doubleValue();
        pointerCoords.size = (float) ((Double) list.get(2)).doubleValue();
        double d6 = (double) f6;
        pointerCoords.toolMajor = (float) (((Double) list.get(3)).doubleValue() * d6);
        pointerCoords.toolMinor = (float) (((Double) list.get(4)).doubleValue() * d6);
        pointerCoords.touchMajor = (float) (((Double) list.get(5)).doubleValue() * d6);
        pointerCoords.touchMinor = (float) (((Double) list.get(6)).doubleValue() * d6);
        pointerCoords.x = (float) (((Double) list.get(7)).doubleValue() * d6);
        pointerCoords.y = (float) (((Double) list.get(8)).doubleValue() * d6);
        return pointerCoords;
    }

    private static List<MotionEvent.PointerCoords> parsePointerCoordsList(Object obj, float f6) {
        ArrayList arrayList = new ArrayList();
        for (Object parsePointerCoords : (List) obj) {
            arrayList.add(parsePointerCoords(parsePointerCoords, f6));
        }
        return arrayList;
    }

    private static MotionEvent.PointerProperties parsePointerProperties(Object obj) {
        List list = (List) obj;
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = ((Integer) list.get(0)).intValue();
        pointerProperties.toolType = ((Integer) list.get(1)).intValue();
        return pointerProperties;
    }

    private static List<MotionEvent.PointerProperties> parsePointerPropertiesList(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object parsePointerProperties : (List) obj) {
            arrayList.add(parsePointerProperties(parsePointerProperties));
        }
        return arrayList;
    }

    private int toLogicalPixels(double d6, float f6) {
        return (int) Math.round(d6 / ((double) f6));
    }

    private int toPhysicalPixels(double d6) {
        return (int) Math.round(d6 * ((double) getDisplayDensity()));
    }

    private static void translateMotionEvent(MotionEvent motionEvent, MotionEvent.PointerCoords[] pointerCoordsArr) {
        if (pointerCoordsArr.length >= 1) {
            motionEvent.offsetLocation(pointerCoordsArr[0].x - motionEvent.getX(), pointerCoordsArr[0].y - motionEvent.getY());
        }
    }

    private void unlockInputConnection(VirtualDisplayController virtualDisplayController) {
        TextInputPlugin textInputPlugin2 = this.textInputPlugin;
        if (textInputPlugin2 != null) {
            textInputPlugin2.unlockPlatformViewInputConnection();
            virtualDisplayController.onInputConnectionUnlocked();
        }
    }

    private static boolean validateDirection(int i6) {
        return i6 == 0 || i6 == 1;
    }

    public void applyTransactions() {
        SurfaceControl.Transaction g6 = a.g();
        for (int i6 = 0; i6 < this.pendingTransactions.size(); i6++) {
            g6 = g6.merge(a.i(this.pendingTransactions.get(i6)));
        }
        g6.apply();
        this.pendingTransactions.clear();
    }

    public void attach(Context context2, DartExecutor dartExecutor) {
        if (this.context == null) {
            this.context = context2;
            PlatformViewsChannel2 platformViewsChannel2 = new PlatformViewsChannel2(dartExecutor);
            this.platformViewsChannel = platformViewsChannel2;
            platformViewsChannel2.setPlatformViewsHandler(this.channelHandler);
            return;
        }
        throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
    }

    public void attachAccessibilityBridge(AccessibilityBridge accessibilityBridge) {
        this.accessibilityEventsDelegate.setAccessibilityBridge(accessibilityBridge);
    }

    public void attachTextInputPlugin(TextInputPlugin textInputPlugin2) {
        this.textInputPlugin = textInputPlugin2;
    }

    public void attachToFlutterRenderer(FlutterRenderer flutterRenderer) {
        this.androidTouchProcessor = new AndroidTouchProcessor(flutterRenderer, true);
    }

    public void attachToView(FlutterView flutterView2) {
        this.flutterView = flutterView2;
        for (int i6 = 0; i6 < this.platformViewParent.size(); i6++) {
            this.flutterView.addView(this.platformViewParent.valueAt(i6));
        }
        for (int i7 = 0; i7 < this.platformViews.size(); i7++) {
            this.platformViews.valueAt(i7).onFlutterViewAttached(this.flutterView);
        }
    }

    public PlatformView createFlutterPlatformView(PlatformViewCreationRequest platformViewCreationRequest) {
        Object obj;
        PlatformViewFactory factory = this.registry.getFactory(platformViewCreationRequest.viewType);
        if (factory != null) {
            if (platformViewCreationRequest.params != null) {
                obj = factory.getCreateArgsCodec().decodeMessage(platformViewCreationRequest.params);
            } else {
                obj = null;
            }
            PlatformView create = factory.create(this.context, platformViewCreationRequest.viewId, obj);
            View view = create.getView();
            if (view != null) {
                view.setLayoutDirection(platformViewCreationRequest.direction);
                this.platformViews.put(platformViewCreationRequest.viewId, create);
                maybeInvokeOnFlutterViewAttached(create);
                return create;
            }
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        throw new IllegalStateException("Trying to create a platform view of unregistered type: " + platformViewCreationRequest.viewType);
    }

    public FlutterOverlaySurface createOverlaySurface() {
        if (this.overlayerSurface == null) {
            SurfaceControl.Builder f6 = a.f();
            f6.setBufferSize(this.flutterView.getWidth(), this.flutterView.getHeight());
            f6.setFormat(1);
            f6.setName("Flutter Overlay Surface");
            f6.setOpaque(false);
            f6.setHidden(false);
            SurfaceControl j = f6.build();
            SurfaceControl.Transaction n6 = this.flutterView.getRootSurfaceControl().buildReparentTransaction(j);
            n6.setLayer(j, 1000);
            n6.apply();
            this.overlayerSurface = a.e(j);
            this.overlaySurfaceControl = j;
        }
        return new FlutterOverlaySurface(0, this.overlayerSurface);
    }

    public SurfaceControl.Transaction createTransaction() {
        SurfaceControl.Transaction g6 = a.g();
        this.pendingTransactions.add(g6);
        return g6;
    }

    public void destroyOverlaySurface() {
        Surface surface = this.overlayerSurface;
        if (surface != null) {
            surface.release();
            this.overlayerSurface = null;
            this.overlaySurfaceControl = null;
        }
    }

    public void detach() {
        PlatformViewsChannel2 platformViewsChannel2 = this.platformViewsChannel;
        if (platformViewsChannel2 != null) {
            platformViewsChannel2.setPlatformViewsHandler((PlatformViewsChannel2.PlatformViewsHandler) null);
        }
        destroyOverlaySurface();
        this.platformViewsChannel = null;
        this.context = null;
    }

    public void detachAccessibilityBridge() {
        this.accessibilityEventsDelegate.setAccessibilityBridge((AccessibilityBridge) null);
    }

    public void detachFromView() {
        for (int i6 = 0; i6 < this.platformViewParent.size(); i6++) {
            this.flutterView.removeView(this.platformViewParent.valueAt(i6));
        }
        destroyOverlaySurface();
        this.flutterView = null;
        for (int i7 = 0; i7 < this.platformViews.size(); i7++) {
            this.platformViews.valueAt(i7).onFlutterViewDetached();
        }
    }

    public void detachTextInputPlugin() {
        this.textInputPlugin = null;
    }

    public void disposePlatformView(int i6) {
        this.channelHandler.dispose(i6);
    }

    public View getPlatformViewById(int i6) {
        PlatformView platformView = this.platformViews.get(i6);
        if (platformView == null) {
            return null;
        }
        return platformView.getView();
    }

    public PlatformViewRegistry getRegistry() {
        return this.registry;
    }

    public void hideOverlaySurface() {
        if (this.overlaySurfaceControl != null) {
            SurfaceControl.Transaction g6 = a.g();
            g6.setVisibility(this.overlaySurfaceControl, false);
            g6.apply();
        }
    }

    public boolean initializePlatformViewIfNeeded(int i6) {
        PlatformView platformView = this.platformViews.get(i6);
        if (platformView == null) {
            return false;
        }
        if (this.platformViewParent.get(i6) != null) {
            return true;
        }
        View view = platformView.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        } else if (view.getParent() == null) {
            Context context2 = this.context;
            FlutterMutatorView flutterMutatorView = new FlutterMutatorView(context2, context2.getResources().getDisplayMetrics().density, this.androidTouchProcessor);
            flutterMutatorView.setOnDescendantFocusChangeListener(new b(this, i6, 1));
            this.platformViewParent.put(i6, flutterMutatorView);
            view.setImportantForAccessibility(4);
            flutterMutatorView.addView(view);
            this.flutterView.addView(flutterMutatorView);
            return true;
        } else {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
    }

    public boolean isHcppEnabled() {
        FlutterJNI flutterJNI2 = this.flutterJNI;
        if (flutterJNI2 == null) {
            return false;
        }
        return flutterJNI2.IsSurfaceControlEnabled();
    }

    public void onDetachedFromJNI() {
        diposeAllViews();
    }

    public void onDisplayPlatformView(int i6, int i7, int i8, int i9, int i10, int i11, int i12, FlutterMutatorsStack flutterMutatorsStack) {
        if (initializePlatformViewIfNeeded(i6)) {
            FlutterMutatorView flutterMutatorView = this.platformViewParent.get(i6);
            flutterMutatorView.readyToDisplay(flutterMutatorsStack, i7, i8, i9, i10);
            flutterMutatorView.setVisibility(0);
            flutterMutatorView.bringToFront();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, i12);
            View view = this.platformViews.get(i6).getView();
            if (view != null) {
                view.setLayoutParams(layoutParams);
                view.bringToFront();
            }
        }
    }

    public void onEndFrame() {
        SurfaceControl.Transaction g6 = a.g();
        for (int i6 = 0; i6 < this.activeTransactions.size(); i6++) {
            g6 = g6.merge(a.i(this.activeTransactions.get(i6)));
        }
        this.activeTransactions.clear();
        this.flutterView.invalidate();
        this.flutterView.getRootSurfaceControl().applyTransactionOnDraw(g6);
    }

    public void onPreEngineRestart() {
        diposeAllViews();
    }

    public void setFlutterJNI(FlutterJNI flutterJNI2) {
        this.flutterJNI = flutterJNI2;
    }

    public void setRegistry(PlatformViewRegistry platformViewRegistry) {
        this.registry = (PlatformViewRegistryImpl) platformViewRegistry;
    }

    public void showOverlaySurface() {
        if (this.overlaySurfaceControl != null) {
            SurfaceControl.Transaction g6 = a.g();
            g6.setVisibility(this.overlaySurfaceControl, true);
            g6.apply();
        }
    }

    public synchronized void swapTransactions() {
        try {
            this.activeTransactions.clear();
            for (int i6 = 0; i6 < this.pendingTransactions.size(); i6++) {
                this.activeTransactions.add(a.i(this.pendingTransactions.get(i6)));
            }
            this.pendingTransactions.clear();
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public MotionEvent toMotionEvent(float f6, PlatformViewTouch platformViewTouch) {
        PlatformViewTouch platformViewTouch2 = platformViewTouch;
        MotionEvent pop = this.motionEventTracker.pop(MotionEventTracker.MotionEventId.from(platformViewTouch2.motionEventId));
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) parsePointerCoordsList(platformViewTouch2.rawPointerCoords, f6).toArray(new MotionEvent.PointerCoords[platformViewTouch2.pointerCount]);
        if (pop != null) {
            translateMotionEvent(pop, pointerCoordsArr);
            return pop;
        }
        long longValue = platformViewTouch2.downTime.longValue();
        long longValue2 = platformViewTouch2.eventTime.longValue();
        int i6 = platformViewTouch2.action;
        int i7 = platformViewTouch2.pointerCount;
        int i8 = platformViewTouch2.metaState;
        int i9 = platformViewTouch2.buttonState;
        float f7 = platformViewTouch2.xPrecision;
        float f8 = platformViewTouch2.yPrecision;
        int i10 = platformViewTouch2.deviceId;
        int i11 = platformViewTouch2.edgeFlags;
        return MotionEvent.obtain(longValue, longValue2, i6, i7, (MotionEvent.PointerProperties[]) parsePointerPropertiesList(platformViewTouch2.rawPointerPropertiesList).toArray(new MotionEvent.PointerProperties[platformViewTouch2.pointerCount]), pointerCoordsArr, i8, i9, f7, f8, i10, i11, platformViewTouch2.source, platformViewTouch2.flags);
    }

    public boolean usesVirtualDisplay(int i6) {
        return false;
    }

    private int toLogicalPixels(double d6) {
        return toLogicalPixels(d6, getDisplayDensity());
    }
}
