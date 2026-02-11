package io.flutter.embedding.engine.systemchannels;

import java.nio.ByteBuffer;

public class PlatformViewCreationRequest {
    public final int direction;
    public final RequestedDisplayMode displayMode;
    public final double logicalHeight;
    public final double logicalLeft;
    public final double logicalTop;
    public final double logicalWidth;
    public final ByteBuffer params;
    public final int viewId;
    public final String viewType;

    public enum RequestedDisplayMode {
        TEXTURE_WITH_VIRTUAL_FALLBACK,
        TEXTURE_WITH_HYBRID_FALLBACK,
        HYBRID_ONLY
    }

    public PlatformViewCreationRequest(int i6, String str, double d6, double d7, double d8, double d9, int i7, ByteBuffer byteBuffer) {
        this(i6, str, d6, d7, d8, d9, i7, RequestedDisplayMode.TEXTURE_WITH_VIRTUAL_FALLBACK, byteBuffer);
    }

    public static PlatformViewCreationRequest createHCPPRequest(int i6, String str, int i7, ByteBuffer byteBuffer) {
        return new PlatformViewCreationRequest(i6, str, 0.0d, 0.0d, 0.0d, 0.0d, i7, (RequestedDisplayMode) null, byteBuffer);
    }

    public static PlatformViewCreationRequest createHybridCompositionRequest(int i6, String str, int i7, ByteBuffer byteBuffer) {
        return new PlatformViewCreationRequest(i6, str, 0.0d, 0.0d, 0.0d, 0.0d, i7, RequestedDisplayMode.HYBRID_ONLY, byteBuffer);
    }

    public static PlatformViewCreationRequest createTLHCWithFallbackRequest(int i6, String str, double d6, double d7, double d8, double d9, int i7, boolean z3, ByteBuffer byteBuffer) {
        RequestedDisplayMode requestedDisplayMode;
        if (z3) {
            requestedDisplayMode = RequestedDisplayMode.TEXTURE_WITH_HYBRID_FALLBACK;
        } else {
            requestedDisplayMode = RequestedDisplayMode.TEXTURE_WITH_VIRTUAL_FALLBACK;
        }
        return new PlatformViewCreationRequest(i6, str, d6, d7, d8, d9, i7, requestedDisplayMode, byteBuffer);
    }

    public PlatformViewCreationRequest(int i6, String str, double d6, double d7, double d8, double d9, int i7, RequestedDisplayMode requestedDisplayMode, ByteBuffer byteBuffer) {
        this.viewId = i6;
        this.viewType = str;
        this.logicalTop = d6;
        this.logicalLeft = d7;
        this.logicalWidth = d8;
        this.logicalHeight = d9;
        this.direction = i7;
        this.displayMode = requestedDisplayMode;
        this.params = byteBuffer;
    }
}
