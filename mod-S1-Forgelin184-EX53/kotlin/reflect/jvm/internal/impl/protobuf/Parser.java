// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.InputStream;

public interface Parser<MessageType>
{
    MessageType parsePartialFrom(final CodedInputStream p0, final ExtensionRegistryLite p1) throws InvalidProtocolBufferException;
    
    MessageType parseFrom(final ByteString p0, final ExtensionRegistryLite p1) throws InvalidProtocolBufferException;
    
    MessageType parseFrom(final InputStream p0, final ExtensionRegistryLite p1) throws InvalidProtocolBufferException;
    
    MessageType parseDelimitedFrom(final InputStream p0, final ExtensionRegistryLite p1) throws InvalidProtocolBufferException;
}
