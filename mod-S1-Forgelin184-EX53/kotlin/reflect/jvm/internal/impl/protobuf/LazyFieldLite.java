// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

public class LazyFieldLite
{
    private ByteString bytes;
    private ExtensionRegistryLite extensionRegistry;
    private volatile boolean isDirty;
    protected volatile MessageLite value;
    
    public MessageLite getValue(final MessageLite defaultInstance) {
        this.ensureInitialized(defaultInstance);
        return this.value;
    }
    
    public MessageLite setValue(final MessageLite value) {
        final MessageLite originalValue = this.value;
        this.value = value;
        this.bytes = null;
        this.isDirty = true;
        return originalValue;
    }
    
    public int getSerializedSize() {
        if (this.isDirty) {
            return this.value.getSerializedSize();
        }
        return this.bytes.size();
    }
    
    protected void ensureInitialized(final MessageLite defaultInstance) {
        if (this.value != null) {
            return;
        }
        synchronized (this) {
            if (this.value != null) {
                return;
            }
            try {
                if (this.bytes != null) {
                    this.value = (MessageLite)defaultInstance.getParserForType().parseFrom(this.bytes, this.extensionRegistry);
                }
                else {
                    this.value = defaultInstance;
                }
            }
            catch (final IOException ex) {}
        }
    }
}
