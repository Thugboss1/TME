// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public interface JavaEnumValueAnnotationArgument extends JavaAnnotationArgument
{
    @Nullable
    ClassId getEnumClassId();
    
    @Nullable
    Name getEntryName();
}
