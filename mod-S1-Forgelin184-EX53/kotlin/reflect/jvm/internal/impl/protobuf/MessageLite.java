// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

public interface MessageLite extends MessageLiteOrBuilder
{
    void writeTo(final CodedOutputStream p0) throws IOException;
    
    int getSerializedSize();
    
    Parser<? extends MessageLite> getParserForType();
    
    Builder newBuilderForType();
    
    Builder toBuilder();
    
    public interface Builder extends Cloneable, MessageLiteOrBuilder
    {
        MessageLite build();
        
        Builder mergeFrom(final CodedInputStream p0, final ExtensionRegistryLite p1) throws IOException;
    }
}
