package io.flutter.embedding.engine.plugins.contentprovider;

import android.content.ContentProvider;
import androidx.lifecycle.C0608p;

public interface ContentProviderControlSurface {
    void attachToContentProvider(ContentProvider contentProvider, C0608p pVar);

    void detachFromContentProvider();
}
