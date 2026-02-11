package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.systemchannels.PlatformViewCreationRequest;
import io.flutter.embedding.engine.systemchannels.PlatformViewTouch;
import io.flutter.embedding.engine.systemchannels.PlatformViewsChannel;
import io.flutter.view.AccessibilityBridge;
import io.flutter.view.TextureRegistry;

public class PlatformViewsControllerDelegator implements PlatformViewsAccessibilityDelegate, PlatformViewsChannel.PlatformViewsHandler {
    PlatformViewsController platformViewsController;
    PlatformViewsController2 platformViewsController2;

    public PlatformViewsControllerDelegator(PlatformViewsController platformViewsController3, PlatformViewsController2 platformViewsController22) {
        this.platformViewsController = platformViewsController3;
        this.platformViewsController2 = platformViewsController22;
    }

    public void attach(Context context, TextureRegistry textureRegistry, DartExecutor dartExecutor) {
        this.platformViewsController.attach(context, textureRegistry, dartExecutor);
        this.platformViewsController2.attach(context, dartExecutor);
        this.platformViewsController.getPlatformViewsChannel().setPlatformViewsHandler(this);
    }

    public void attachAccessibilityBridge(AccessibilityBridge accessibilityBridge) {
        this.platformViewsController.attachAccessibilityBridge(accessibilityBridge);
        this.platformViewsController2.attachAccessibilityBridge(accessibilityBridge);
    }

    public void clearFocus(int i6) {
        if (this.platformViewsController2.getPlatformViewById(i6) != null) {
            this.platformViewsController2.channelHandler.clearFocus(i6);
        } else {
            this.platformViewsController.channelHandler.clearFocus(i6);
        }
    }

    public void createForPlatformViewLayer(PlatformViewCreationRequest platformViewCreationRequest) {
        this.platformViewsController.channelHandler.createForPlatformViewLayer(platformViewCreationRequest);
    }

    public long createForTextureLayer(PlatformViewCreationRequest platformViewCreationRequest) {
        return this.platformViewsController.channelHandler.createForTextureLayer(platformViewCreationRequest);
    }

    public void createPlatformViewHcpp(PlatformViewCreationRequest platformViewCreationRequest) {
        this.platformViewsController2.channelHandler.createPlatformView(platformViewCreationRequest);
    }

    public void detachAccessibilityBridge() {
        this.platformViewsController.detachAccessibilityBridge();
        this.platformViewsController2.detachAccessibilityBridge();
    }

    public void dispose(int i6) {
        if (this.platformViewsController2.getPlatformViewById(i6) != null) {
            this.platformViewsController2.channelHandler.dispose(i6);
        } else {
            this.platformViewsController.channelHandler.dispose(i6);
        }
    }

    public View getPlatformViewById(int i6) {
        if (this.platformViewsController2.getPlatformViewById(i6) != null) {
            return this.platformViewsController2.getPlatformViewById(i6);
        }
        return this.platformViewsController.getPlatformViewById(i6);
    }

    public boolean isHcppEnabled() {
        return this.platformViewsController2.isHcppEnabled();
    }

    public void offset(int i6, double d6, double d7) {
        if (this.platformViewsController2.getPlatformViewById(i6) == null) {
            this.platformViewsController.channelHandler.offset(i6, d6, d7);
        }
    }

    public void onTouch(PlatformViewTouch platformViewTouch) {
        if (this.platformViewsController2.getPlatformViewById(platformViewTouch.viewId) != null) {
            this.platformViewsController2.channelHandler.onTouch(platformViewTouch);
        } else {
            this.platformViewsController.channelHandler.onTouch(platformViewTouch);
        }
    }

    public void resize(PlatformViewsChannel.PlatformViewResizeRequest platformViewResizeRequest, PlatformViewsChannel.PlatformViewBufferResized platformViewBufferResized) {
        if (this.platformViewsController2.getPlatformViewById(platformViewResizeRequest.viewId) == null) {
            this.platformViewsController.channelHandler.resize(platformViewResizeRequest, platformViewBufferResized);
        }
    }

    public void setDirection(int i6, int i7) {
        if (this.platformViewsController2.getPlatformViewById(i6) != null) {
            this.platformViewsController2.channelHandler.setDirection(i6, i7);
        } else {
            this.platformViewsController.channelHandler.setDirection(i6, i7);
        }
    }

    public void synchronizeToNativeViewHierarchy(boolean z3) {
        this.platformViewsController.channelHandler.synchronizeToNativeViewHierarchy(z3);
    }

    public boolean usesVirtualDisplay(int i6) {
        if (this.platformViewsController2.getPlatformViewById(i6) != null) {
            return this.platformViewsController2.usesVirtualDisplay(i6);
        }
        return this.platformViewsController.usesVirtualDisplay(i6);
    }
}
