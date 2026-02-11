package io.flutter.plugin.platform;

import A.d;
import A1.o;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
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
import io.flutter.embedding.engine.systemchannels.PlatformViewsChannel;
import io.flutter.plugin.editing.TextInputPlugin;
import io.flutter.util.ViewUtils;
import io.flutter.view.AccessibilityBridge;
import io.flutter.view.TextureRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import n.C2477s;

public class PlatformViewsController implements PlatformViewsAccessibilityDelegate {
    private static final String TAG = "PlatformViewsController";
    /* access modifiers changed from: private */
    public static Class[] VIEW_TYPES_REQUIRE_NON_TLHC = {SurfaceView.class};
    private static boolean enableImageRenderTarget = true;
    private static boolean enableSurfaceProducerRenderTarget = true;
    private final AccessibilityEventsDelegate accessibilityEventsDelegate = new AccessibilityEventsDelegate();
    private AndroidTouchProcessor androidTouchProcessor;
    final PlatformViewsChannel.PlatformViewsHandler channelHandler = new PlatformViewsChannel.PlatformViewsHandler() {
        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$resize$0(VirtualDisplayController virtualDisplayController, float f6, PlatformViewsChannel.PlatformViewBufferResized platformViewBufferResized) {
            PlatformViewsController.this.unlockInputConnection(virtualDisplayController);
            if (PlatformViewsController.this.context != null) {
                f6 = PlatformViewsController.this.getDisplayDensity();
            }
            platformViewBufferResized.run(new PlatformViewsChannel.PlatformViewBufferSize(PlatformViewsController.this.toLogicalPixels((double) virtualDisplayController.getRenderTargetWidth(), f6), PlatformViewsController.this.toLogicalPixels((double) virtualDisplayController.getRenderTargetHeight(), f6)));
        }

        public void clearFocus(int i6) {
            View view;
            if (PlatformViewsController.this.usesVirtualDisplay(i6)) {
                view = PlatformViewsController.this.vdControllers.get(Integer.valueOf(i6)).getView();
            } else {
                PlatformView platformView = (PlatformView) PlatformViewsController.this.platformViews.get(i6);
                if (platformView == null) {
                    Log.e(PlatformViewsController.TAG, "Clearing focus on an unknown view with id: " + i6);
                    return;
                }
                view = platformView.getView();
            }
            if (view == null) {
                Log.e(PlatformViewsController.TAG, "Clearing focus on a null view with id: " + i6);
                return;
            }
            view.clearFocus();
        }

        public void createForPlatformViewLayer(PlatformViewCreationRequest platformViewCreationRequest) {
            PlatformViewsController.this.enforceMinimumAndroidApiVersion(19);
            PlatformViewsController.this.ensureValidRequest(platformViewCreationRequest);
            PlatformViewsController.this.throwIfHCPPEnabled();
            PlatformViewsController.this.configureForHybridComposition(PlatformViewsController.this.createPlatformView(platformViewCreationRequest, false), platformViewCreationRequest);
        }

        public long createForTextureLayer(PlatformViewCreationRequest platformViewCreationRequest) {
            PlatformViewsController.this.ensureValidRequest(platformViewCreationRequest);
            int i6 = platformViewCreationRequest.viewId;
            if (PlatformViewsController.this.viewWrappers.get(i6) == null) {
                PlatformViewsController platformViewsController = PlatformViewsController.this;
                if (platformViewsController.textureRegistry == null) {
                    throw new IllegalStateException(C2477s.c(i6, "Texture registry is null. This means that platform views controller was detached, view id: "));
                } else if (platformViewsController.flutterView != null) {
                    PlatformView createPlatformView = PlatformViewsController.this.createPlatformView(platformViewCreationRequest, true);
                    View view = createPlatformView.getView();
                    if (view.getParent() == null) {
                        if (ViewUtils.hasChildViewOfType(view, PlatformViewsController.VIEW_TYPES_REQUIRE_NON_TLHC)) {
                            if (platformViewCreationRequest.displayMode == PlatformViewCreationRequest.RequestedDisplayMode.TEXTURE_WITH_HYBRID_FALLBACK) {
                                PlatformViewsController.this.configureForHybridComposition(createPlatformView, platformViewCreationRequest);
                                return -2;
                            } else if (!PlatformViewsController.this.usesSoftwareRendering) {
                                return PlatformViewsController.this.configureForVirtualDisplay(createPlatformView, platformViewCreationRequest);
                            }
                        }
                        return PlatformViewsController.this.configureForTextureLayerComposition(createPlatformView, platformViewCreationRequest);
                    }
                    throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
                } else {
                    throw new IllegalStateException(C2477s.c(i6, "Flutter view is null. This means the platform views controller doesn't have an attached view, view id: "));
                }
            } else {
                throw new IllegalStateException(C2477s.c(i6, "Trying to create an already created platform view, view id: "));
            }
        }

        public void createPlatformViewHcpp(PlatformViewCreationRequest platformViewCreationRequest) {
            throw new IllegalStateException("Trying to create an HC++ platform view from within PlatformViewsController1. Request: " + platformViewCreationRequest);
        }

        public void dispose(int i6) {
            PlatformView platformView = (PlatformView) PlatformViewsController.this.platformViews.get(i6);
            if (platformView == null) {
                Log.e(PlatformViewsController.TAG, "Disposing unknown platform view with id: " + i6);
                return;
            }
            if (platformView.getView() != null) {
                View view = platformView.getView();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            }
            PlatformViewsController.this.platformViews.remove(i6);
            try {
                platformView.dispose();
            } catch (RuntimeException e4) {
                Log.e(PlatformViewsController.TAG, "Disposing platform view threw an exception", e4);
            }
            if (PlatformViewsController.this.usesVirtualDisplay(i6)) {
                VirtualDisplayController virtualDisplayController = PlatformViewsController.this.vdControllers.get(Integer.valueOf(i6));
                View view2 = virtualDisplayController.getView();
                if (view2 != null) {
                    PlatformViewsController.this.contextToEmbeddedView.remove(view2.getContext());
                }
                virtualDisplayController.dispose();
                PlatformViewsController.this.vdControllers.remove(Integer.valueOf(i6));
                return;
            }
            PlatformViewWrapper platformViewWrapper = (PlatformViewWrapper) PlatformViewsController.this.viewWrappers.get(i6);
            if (platformViewWrapper != null) {
                platformViewWrapper.removeAllViews();
                platformViewWrapper.release();
                platformViewWrapper.unsetOnDescendantFocusChangeListener();
                ViewGroup viewGroup2 = (ViewGroup) platformViewWrapper.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(platformViewWrapper);
                }
                PlatformViewsController.this.viewWrappers.remove(i6);
                return;
            }
            FlutterMutatorView flutterMutatorView = (FlutterMutatorView) PlatformViewsController.this.platformViewParent.get(i6);
            if (flutterMutatorView != null) {
                flutterMutatorView.removeAllViews();
                flutterMutatorView.unsetOnDescendantFocusChangeListener();
                ViewGroup viewGroup3 = (ViewGroup) flutterMutatorView.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(flutterMutatorView);
                }
                PlatformViewsController.this.platformViewParent.remove(i6);
            }
        }

        public boolean isHcppEnabled() {
            return false;
        }

        public void offset(int i6, double d6, double d7) {
            if (!PlatformViewsController.this.usesVirtualDisplay(i6)) {
                PlatformViewWrapper platformViewWrapper = (PlatformViewWrapper) PlatformViewsController.this.viewWrappers.get(i6);
                if (platformViewWrapper == null) {
                    Log.e(PlatformViewsController.TAG, "Setting offset for unknown platform view with id: " + i6);
                    return;
                }
                int access$1100 = PlatformViewsController.this.toPhysicalPixels(d6);
                int access$11002 = PlatformViewsController.this.toPhysicalPixels(d7);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) platformViewWrapper.getLayoutParams();
                layoutParams.topMargin = access$1100;
                layoutParams.leftMargin = access$11002;
                platformViewWrapper.setLayoutParams(layoutParams);
            }
        }

        public void onTouch(PlatformViewTouch platformViewTouch) {
            int i6 = platformViewTouch.viewId;
            float f6 = PlatformViewsController.this.context.getResources().getDisplayMetrics().density;
            if (PlatformViewsController.this.usesVirtualDisplay(i6)) {
                PlatformViewsController.this.vdControllers.get(Integer.valueOf(i6)).dispatchTouchEvent(PlatformViewsController.this.toMotionEvent(f6, platformViewTouch, true));
                return;
            }
            PlatformView platformView = (PlatformView) PlatformViewsController.this.platformViews.get(i6);
            if (platformView == null) {
                Log.e(PlatformViewsController.TAG, "Sending touch to an unknown view with id: " + i6);
                return;
            }
            View view = platformView.getView();
            if (view == null) {
                Log.e(PlatformViewsController.TAG, "Sending touch to a null view with id: " + i6);
                return;
            }
            view.dispatchTouchEvent(PlatformViewsController.this.toMotionEvent(f6, platformViewTouch, false));
        }

        public void resize(PlatformViewsChannel.PlatformViewResizeRequest platformViewResizeRequest, PlatformViewsChannel.PlatformViewBufferResized platformViewBufferResized) {
            int access$1100 = PlatformViewsController.this.toPhysicalPixels(platformViewResizeRequest.newLogicalWidth);
            int access$11002 = PlatformViewsController.this.toPhysicalPixels(platformViewResizeRequest.newLogicalHeight);
            int i6 = platformViewResizeRequest.viewId;
            if (PlatformViewsController.this.usesVirtualDisplay(i6)) {
                float access$1200 = PlatformViewsController.this.getDisplayDensity();
                VirtualDisplayController virtualDisplayController = PlatformViewsController.this.vdControllers.get(Integer.valueOf(i6));
                PlatformViewsController.this.lockInputConnection(virtualDisplayController);
                virtualDisplayController.resize(access$1100, access$11002, new d(this, virtualDisplayController, access$1200, platformViewBufferResized));
                return;
            }
            PlatformView platformView = (PlatformView) PlatformViewsController.this.platformViews.get(i6);
            PlatformViewWrapper platformViewWrapper = (PlatformViewWrapper) PlatformViewsController.this.viewWrappers.get(i6);
            if (platformView == null || platformViewWrapper == null) {
                Log.e(PlatformViewsController.TAG, "Resizing unknown platform view with id: " + i6);
                return;
            }
            if (access$1100 > platformViewWrapper.getRenderTargetWidth() || access$11002 > platformViewWrapper.getRenderTargetHeight()) {
                platformViewWrapper.resizeRenderTarget(access$1100, access$11002);
            }
            ViewGroup.LayoutParams layoutParams = platformViewWrapper.getLayoutParams();
            layoutParams.width = access$1100;
            layoutParams.height = access$11002;
            platformViewWrapper.setLayoutParams(layoutParams);
            View view = platformView.getView();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = access$1100;
                layoutParams2.height = access$11002;
                view.setLayoutParams(layoutParams2);
            }
            platformViewBufferResized.run(new PlatformViewsChannel.PlatformViewBufferSize(PlatformViewsController.this.toLogicalPixels((double) platformViewWrapper.getRenderTargetWidth()), PlatformViewsController.this.toLogicalPixels((double) platformViewWrapper.getRenderTargetHeight())));
        }

        public void setDirection(int i6, int i7) {
            View view;
            if (PlatformViewsController.validateDirection(i7)) {
                if (PlatformViewsController.this.usesVirtualDisplay(i6)) {
                    view = PlatformViewsController.this.vdControllers.get(Integer.valueOf(i6)).getView();
                } else {
                    PlatformView platformView = (PlatformView) PlatformViewsController.this.platformViews.get(i6);
                    if (platformView == null) {
                        Log.e(PlatformViewsController.TAG, "Setting direction to an unknown view with id: " + i6);
                        return;
                    }
                    view = platformView.getView();
                }
                if (view == null) {
                    Log.e(PlatformViewsController.TAG, "Setting direction to a null view with id: " + i6);
                    return;
                }
                view.setLayoutDirection(i7);
                return;
            }
            throw new IllegalStateException("Trying to set unknown direction value: " + i7 + "(view id: " + i6 + ")");
        }

        public void synchronizeToNativeViewHierarchy(boolean z3) {
            boolean unused = PlatformViewsController.this.synchronizeToNativeViewHierarchy = z3;
        }
    };
    /* access modifiers changed from: private */
    public Context context;
    final HashMap<Context, View> contextToEmbeddedView = new HashMap<>();
    private final HashSet<Integer> currentFrameUsedOverlayLayerIds = new HashSet<>();
    private final HashSet<Integer> currentFrameUsedPlatformViewIds = new HashSet<>();
    private FlutterJNI flutterJNI = null;
    /* access modifiers changed from: private */
    public FlutterView flutterView;
    private boolean flutterViewConvertedToImageView = false;
    private final MotionEventTracker motionEventTracker = MotionEventTracker.getInstance();
    private int nextOverlayLayerId = 0;
    private final SparseArray<PlatformOverlayView> overlayLayerViews = new SparseArray<>();
    /* access modifiers changed from: private */
    public final SparseArray<FlutterMutatorView> platformViewParent = new SparseArray<>();
    /* access modifiers changed from: private */
    public final SparseArray<PlatformView> platformViews = new SparseArray<>();
    private PlatformViewsChannel platformViewsChannel;
    private final PlatformViewRegistryImpl registry = new PlatformViewRegistryImpl();
    /* access modifiers changed from: private */
    public boolean synchronizeToNativeViewHierarchy = true;
    private TextInputPlugin textInputPlugin;
    TextureRegistry textureRegistry;
    /* access modifiers changed from: private */
    public boolean usesSoftwareRendering = false;
    final HashMap<Integer, VirtualDisplayController> vdControllers = new HashMap<>();
    /* access modifiers changed from: private */
    public final SparseArray<PlatformViewWrapper> viewWrappers = new SparseArray<>();

    /* access modifiers changed from: private */
    public void configureForHybridComposition(PlatformView platformView, PlatformViewCreationRequest platformViewCreationRequest) {
        enforceMinimumAndroidApiVersion(19);
        Log.i(TAG, "Using hybrid composition for platform view: " + platformViewCreationRequest.viewId);
        throwIfHCPPEnabled();
    }

    /* access modifiers changed from: private */
    public long configureForVirtualDisplay(PlatformView platformView, PlatformViewCreationRequest platformViewCreationRequest) {
        enforceMinimumAndroidApiVersion(20);
        Log.i(TAG, "Hosting view in a virtual display for platform view: " + platformViewCreationRequest.viewId);
        PlatformViewRenderTarget makePlatformViewRenderTarget = makePlatformViewRenderTarget(this.textureRegistry);
        PlatformView platformView2 = platformView;
        VirtualDisplayController create = VirtualDisplayController.create(this.context, this.accessibilityEventsDelegate, platformView2, makePlatformViewRenderTarget, toPhysicalPixels(platformViewCreationRequest.logicalWidth), toPhysicalPixels(platformViewCreationRequest.logicalHeight), platformViewCreationRequest.viewId, (Object) null, new c(this, platformViewCreationRequest, 1));
        if (create != null) {
            this.vdControllers.put(Integer.valueOf(platformViewCreationRequest.viewId), create);
            View view = platformView2.getView();
            this.contextToEmbeddedView.put(view.getContext(), view);
            return makePlatformViewRenderTarget.getId();
        }
        throw new IllegalStateException("Failed creating virtual display for a " + platformViewCreationRequest.viewType + " with id: " + platformViewCreationRequest.viewId);
    }

    private void diposeAllViews() {
        while (this.platformViews.size() > 0) {
            this.channelHandler.dispose(this.platformViews.keyAt(0));
        }
    }

    /* access modifiers changed from: private */
    public void enforceMinimumAndroidApiVersion(int i6) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < i6) {
            throw new IllegalStateException(d.g(i7, i6, "Trying to use platform views with API ", ", required API level is: "));
        }
    }

    /* access modifiers changed from: private */
    public void ensureValidRequest(PlatformViewCreationRequest platformViewCreationRequest) {
        if (!validateDirection(platformViewCreationRequest.direction)) {
            StringBuilder sb = new StringBuilder("Trying to create a view with unknown direction value: ");
            sb.append(platformViewCreationRequest.direction);
            sb.append("(view id: ");
            throw new IllegalStateException(C2477s.g(sb, platformViewCreationRequest.viewId, ")"));
        }
    }

    private void finishFrame(boolean z3) {
        for (int i6 = 0; i6 < this.overlayLayerViews.size(); i6++) {
            int keyAt = this.overlayLayerViews.keyAt(i6);
            PlatformOverlayView valueAt = this.overlayLayerViews.valueAt(i6);
            if (this.currentFrameUsedOverlayLayerIds.contains(Integer.valueOf(keyAt))) {
                this.flutterView.attachOverlaySurfaceToRender(valueAt);
                z3 &= valueAt.acquireLatestImage();
            } else {
                if (!this.flutterViewConvertedToImageView) {
                    valueAt.detachFromRenderer();
                }
                valueAt.setVisibility(8);
                this.flutterView.removeView(valueAt);
            }
        }
        for (int i7 = 0; i7 < this.platformViewParent.size(); i7++) {
            int keyAt2 = this.platformViewParent.keyAt(i7);
            View view = this.platformViewParent.get(keyAt2);
            if (!this.currentFrameUsedPlatformViewIds.contains(Integer.valueOf(keyAt2)) || (!z3 && this.synchronizeToNativeViewHierarchy)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    /* access modifiers changed from: private */
    public float getDisplayDensity() {
        return this.context.getResources().getDisplayMetrics().density;
    }

    private void initializeRootImageViewIfNeeded() {
        if (this.synchronizeToNativeViewHierarchy && !this.flutterViewConvertedToImageView) {
            this.flutterView.convertToImageView();
            this.flutterViewConvertedToImageView = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$configureForTextureLayerComposition$1(PlatformViewCreationRequest platformViewCreationRequest, View view, boolean z3) {
        if (z3) {
            this.platformViewsChannel.invokeViewFocused(platformViewCreationRequest.viewId);
            return;
        }
        TextInputPlugin textInputPlugin2 = this.textInputPlugin;
        if (textInputPlugin2 != null) {
            textInputPlugin2.clearPlatformViewClient(platformViewCreationRequest.viewId);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$configureForVirtualDisplay$0(PlatformViewCreationRequest platformViewCreationRequest, View view, boolean z3) {
        if (z3) {
            this.platformViewsChannel.invokeViewFocused(platformViewCreationRequest.viewId);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initializePlatformViewIfNeeded$2(int i6, View view, boolean z3) {
        if (z3) {
            this.platformViewsChannel.invokeViewFocused(i6);
            return;
        }
        TextInputPlugin textInputPlugin2 = this.textInputPlugin;
        if (textInputPlugin2 != null) {
            textInputPlugin2.clearPlatformViewClient(i6);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onEndFrame$3() {
        finishFrame(false);
    }

    /* access modifiers changed from: private */
    public void lockInputConnection(VirtualDisplayController virtualDisplayController) {
        TextInputPlugin textInputPlugin2 = this.textInputPlugin;
        if (textInputPlugin2 != null) {
            textInputPlugin2.lockPlatformViewInputConnection();
            virtualDisplayController.onInputConnectionLocked();
        }
    }

    private static PlatformViewRenderTarget makePlatformViewRenderTarget(TextureRegistry textureRegistry2) {
        int i6;
        TextureRegistry.SurfaceLifecycle surfaceLifecycle;
        if (enableSurfaceProducerRenderTarget && (i6 = Build.VERSION.SDK_INT) >= 29) {
            if (i6 <= 34) {
                surfaceLifecycle = TextureRegistry.SurfaceLifecycle.resetInBackground;
            } else {
                surfaceLifecycle = TextureRegistry.SurfaceLifecycle.manual;
            }
            TextureRegistry.SurfaceProducer createSurfaceProducer = textureRegistry2.createSurfaceProducer(surfaceLifecycle);
            Log.i(TAG, "PlatformView is using SurfaceProducer backend");
            return new SurfaceProducerPlatformViewRenderTarget(createSurfaceProducer);
        } else if (!enableImageRenderTarget || Build.VERSION.SDK_INT < 29) {
            TextureRegistry.SurfaceTextureEntry createSurfaceTexture = textureRegistry2.createSurfaceTexture();
            Log.i(TAG, "PlatformView is using SurfaceTexture backend");
            return new SurfaceTexturePlatformViewRenderTarget(createSurfaceTexture);
        } else {
            TextureRegistry.ImageTextureEntry createImageTexture = textureRegistry2.createImageTexture();
            Log.i(TAG, "PlatformView is using ImageReader backend");
            return new ImageReaderPlatformViewRenderTarget(createImageTexture);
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

    private void removeOverlaySurfaces() {
        if (this.flutterView == null) {
            Log.e(TAG, "removeOverlaySurfaces called while flutter view is null");
            return;
        }
        for (int i6 = 0; i6 < this.overlayLayerViews.size(); i6++) {
            this.flutterView.removeView(this.overlayLayerViews.valueAt(i6));
        }
        this.overlayLayerViews.clear();
    }

    /* access modifiers changed from: private */
    public void throwIfHCPPEnabled() {
        if (this.flutterJNI.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
    }

    /* access modifiers changed from: private */
    public int toLogicalPixels(double d6, float f6) {
        return (int) Math.round(d6 / ((double) f6));
    }

    /* access modifiers changed from: private */
    public int toPhysicalPixels(double d6) {
        return (int) Math.round(d6 * ((double) getDisplayDensity()));
    }

    private static void translateMotionEvent(MotionEvent motionEvent, MotionEvent.PointerCoords[] pointerCoordsArr) {
        if (pointerCoordsArr.length >= 1) {
            motionEvent.offsetLocation(pointerCoordsArr[0].x - motionEvent.getX(), pointerCoordsArr[0].y - motionEvent.getY());
        }
    }

    /* access modifiers changed from: private */
    public void unlockInputConnection(VirtualDisplayController virtualDisplayController) {
        TextInputPlugin textInputPlugin2 = this.textInputPlugin;
        if (textInputPlugin2 != null) {
            textInputPlugin2.unlockPlatformViewInputConnection();
            virtualDisplayController.onInputConnectionUnlocked();
        }
    }

    /* access modifiers changed from: private */
    public static boolean validateDirection(int i6) {
        return i6 == 0 || i6 == 1;
    }

    public void attach(Context context2, TextureRegistry textureRegistry2, DartExecutor dartExecutor) {
        if (this.context == null) {
            this.context = context2;
            this.textureRegistry = textureRegistry2;
            this.platformViewsChannel = new PlatformViewsChannel(dartExecutor);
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
        for (int i6 = 0; i6 < this.viewWrappers.size(); i6++) {
            this.flutterView.addView(this.viewWrappers.valueAt(i6));
        }
        for (int i7 = 0; i7 < this.platformViewParent.size(); i7++) {
            this.flutterView.addView(this.platformViewParent.valueAt(i7));
        }
        for (int i8 = 0; i8 < this.platformViews.size(); i8++) {
            this.platformViews.valueAt(i8).onFlutterViewAttached(this.flutterView);
        }
    }

    public boolean checkInputConnectionProxy(View view) {
        if (view == null || !this.contextToEmbeddedView.containsKey(view.getContext())) {
            return false;
        }
        View view2 = this.contextToEmbeddedView.get(view.getContext());
        if (view2 == view) {
            return true;
        }
        return view2.checkInputConnectionProxy(view);
    }

    public long configureForTextureLayerComposition(PlatformView platformView, PlatformViewCreationRequest platformViewCreationRequest) {
        long j;
        PlatformViewWrapper platformViewWrapper;
        enforceMinimumAndroidApiVersion(23);
        Log.i(TAG, "Hosting view in view hierarchy for platform view: " + platformViewCreationRequest.viewId);
        int physicalPixels = toPhysicalPixels(platformViewCreationRequest.logicalWidth);
        int physicalPixels2 = toPhysicalPixels(platformViewCreationRequest.logicalHeight);
        if (this.usesSoftwareRendering) {
            platformViewWrapper = new PlatformViewWrapper(this.context);
            j = -1;
        } else {
            PlatformViewRenderTarget makePlatformViewRenderTarget = makePlatformViewRenderTarget(this.textureRegistry);
            PlatformViewWrapper platformViewWrapper2 = new PlatformViewWrapper(this.context, makePlatformViewRenderTarget);
            long id = makePlatformViewRenderTarget.getId();
            platformViewWrapper = platformViewWrapper2;
            j = id;
        }
        platformViewWrapper.setTouchProcessor(this.androidTouchProcessor);
        platformViewWrapper.resizeRenderTarget(physicalPixels, physicalPixels2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(physicalPixels, physicalPixels2);
        int physicalPixels3 = toPhysicalPixels(platformViewCreationRequest.logicalTop);
        int physicalPixels4 = toPhysicalPixels(platformViewCreationRequest.logicalLeft);
        layoutParams.topMargin = physicalPixels3;
        layoutParams.leftMargin = physicalPixels4;
        platformViewWrapper.setLayoutParams(layoutParams);
        View view = platformView.getView();
        view.setLayoutParams(new FrameLayout.LayoutParams(physicalPixels, physicalPixels2));
        view.setImportantForAccessibility(4);
        platformViewWrapper.addView(view);
        platformViewWrapper.setOnDescendantFocusChangeListener(new c(this, platformViewCreationRequest, 0));
        this.flutterView.addView(platformViewWrapper);
        this.viewWrappers.append(platformViewCreationRequest.viewId, platformViewWrapper);
        maybeInvokeOnFlutterViewAttached(platformView);
        return j;
    }

    public FlutterOverlaySurface createOverlaySurface(PlatformOverlayView platformOverlayView) {
        int i6 = this.nextOverlayLayerId;
        this.nextOverlayLayerId = i6 + 1;
        this.overlayLayerViews.put(i6, platformOverlayView);
        return new FlutterOverlaySurface(i6, platformOverlayView.getSurface());
    }

    public PlatformView createPlatformView(PlatformViewCreationRequest platformViewCreationRequest, boolean z3) {
        Object obj;
        Context context2;
        PlatformViewFactory factory = this.registry.getFactory(platformViewCreationRequest.viewType);
        if (factory != null) {
            if (platformViewCreationRequest.params != null) {
                obj = factory.getCreateArgsCodec().decodeMessage(platformViewCreationRequest.params);
            } else {
                obj = null;
            }
            if (z3) {
                context2 = new MutableContextWrapper(this.context);
            } else {
                context2 = this.context;
            }
            PlatformView create = factory.create(context2, platformViewCreationRequest.viewId, obj);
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

    public void destroyOverlaySurfaces() {
        for (int i6 = 0; i6 < this.overlayLayerViews.size(); i6++) {
            PlatformOverlayView valueAt = this.overlayLayerViews.valueAt(i6);
            valueAt.detachFromRenderer();
            valueAt.closeImageReader();
        }
    }

    public void detach() {
        PlatformViewsChannel platformViewsChannel2 = this.platformViewsChannel;
        if (platformViewsChannel2 != null) {
            platformViewsChannel2.setPlatformViewsHandler((PlatformViewsChannel.PlatformViewsHandler) null);
        }
        destroyOverlaySurfaces();
        this.platformViewsChannel = null;
        this.context = null;
        this.textureRegistry = null;
    }

    public void detachAccessibilityBridge() {
        this.accessibilityEventsDelegate.setAccessibilityBridge((AccessibilityBridge) null);
    }

    public void detachFromView() {
        for (int i6 = 0; i6 < this.viewWrappers.size(); i6++) {
            this.flutterView.removeView(this.viewWrappers.valueAt(i6));
        }
        for (int i7 = 0; i7 < this.platformViewParent.size(); i7++) {
            this.flutterView.removeView(this.platformViewParent.valueAt(i7));
        }
        destroyOverlaySurfaces();
        removeOverlaySurfaces();
        this.flutterView = null;
        this.flutterViewConvertedToImageView = false;
        for (int i8 = 0; i8 < this.platformViews.size(); i8++) {
            this.platformViews.valueAt(i8).onFlutterViewDetached();
        }
    }

    public void detachTextInputPlugin() {
        this.textInputPlugin = null;
    }

    public void disposePlatformView(int i6) {
        this.channelHandler.dispose(i6);
    }

    public SparseArray<PlatformOverlayView> getOverlayLayerViews() {
        return this.overlayLayerViews;
    }

    public View getPlatformViewById(int i6) {
        if (usesVirtualDisplay(i6)) {
            return this.vdControllers.get(Integer.valueOf(i6)).getView();
        }
        PlatformView platformView = this.platformViews.get(i6);
        if (platformView == null) {
            return null;
        }
        return platformView.getView();
    }

    public PlatformViewsChannel getPlatformViewsChannel() {
        return this.platformViewsChannel;
    }

    public PlatformViewRegistry getRegistry() {
        return this.registry;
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
            flutterMutatorView.setOnDescendantFocusChangeListener(new b(this, i6, 0));
            this.platformViewParent.put(i6, flutterMutatorView);
            view.setImportantForAccessibility(4);
            flutterMutatorView.addView(view);
            this.flutterView.addView(flutterMutatorView);
            return true;
        } else {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
    }

    public void onBeginFrame() {
        this.currentFrameUsedOverlayLayerIds.clear();
        this.currentFrameUsedPlatformViewIds.clear();
    }

    public void onDetachedFromJNI() {
        diposeAllViews();
    }

    public void onDisplayOverlaySurface(int i6, int i7, int i8, int i9, int i10) {
        if (this.overlayLayerViews.get(i6) != null) {
            initializeRootImageViewIfNeeded();
            PlatformOverlayView platformOverlayView = this.overlayLayerViews.get(i6);
            if (platformOverlayView.getParent() == null) {
                this.flutterView.addView(platformOverlayView);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i9, i10);
            layoutParams.leftMargin = i7;
            layoutParams.topMargin = i8;
            platformOverlayView.setLayoutParams(layoutParams);
            platformOverlayView.setVisibility(0);
            platformOverlayView.bringToFront();
            this.currentFrameUsedOverlayLayerIds.add(Integer.valueOf(i6));
            return;
        }
        throw new IllegalStateException(d.h(i6, "The overlay surface (id:", ") doesn't exist"));
    }

    public void onDisplayPlatformView(int i6, int i7, int i8, int i9, int i10, int i11, int i12, FlutterMutatorsStack flutterMutatorsStack) {
        initializeRootImageViewIfNeeded();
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
            this.currentFrameUsedPlatformViewIds.add(Integer.valueOf(i6));
        }
    }

    public void onEndFrame() {
        boolean z3 = false;
        if (!this.flutterViewConvertedToImageView || !this.currentFrameUsedPlatformViewIds.isEmpty()) {
            if (this.flutterViewConvertedToImageView && this.flutterView.acquireLatestImageViewFrame()) {
                z3 = true;
            }
            finishFrame(z3);
            return;
        }
        this.flutterViewConvertedToImageView = false;
        this.flutterView.revertImageView(new o(21, this));
    }

    public void onPreEngineRestart() {
        diposeAllViews();
    }

    public void onResume() {
        for (VirtualDisplayController resetSurface : this.vdControllers.values()) {
            resetSurface.resetSurface();
        }
    }

    public void onTrimMemory(int i6) {
        if (i6 >= 40) {
            for (VirtualDisplayController clearSurface : this.vdControllers.values()) {
                clearSurface.clearSurface();
            }
        }
    }

    public void setFlutterJNI(FlutterJNI flutterJNI2) {
        this.flutterJNI = flutterJNI2;
    }

    public void setSoftwareRendering(boolean z3) {
        this.usesSoftwareRendering = z3;
    }

    public MotionEvent toMotionEvent(float f6, PlatformViewTouch platformViewTouch, boolean z3) {
        PlatformViewTouch platformViewTouch2 = platformViewTouch;
        MotionEvent pop = this.motionEventTracker.pop(MotionEventTracker.MotionEventId.from(platformViewTouch2.motionEventId));
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) parsePointerCoordsList(platformViewTouch2.rawPointerCoords, f6).toArray(new MotionEvent.PointerCoords[platformViewTouch2.pointerCount]);
        if (z3 || pop == null) {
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
        translateMotionEvent(pop, pointerCoordsArr);
        return pop;
    }

    public boolean usesVirtualDisplay(int i6) {
        return this.vdControllers.containsKey(Integer.valueOf(i6));
    }

    /* access modifiers changed from: private */
    public int toLogicalPixels(double d6) {
        return toLogicalPixels(d6, getDisplayDensity());
    }

    public FlutterOverlaySurface createOverlaySurface() {
        return createOverlaySurface(new PlatformOverlayView(this.flutterView.getContext(), this.flutterView.getWidth(), this.flutterView.getHeight(), this.accessibilityEventsDelegate));
    }
}
