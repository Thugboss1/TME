// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.api.storage;

import thaumicenergistics.api.EssentiaStack;
import thaumcraft.api.aspects.Aspect;
import appeng.api.storage.data.IAEStack;

public interface IAEEssentiaStack extends IAEStack<IAEEssentiaStack>
{
    Aspect getAspect();
    
    EssentiaStack getStack();
}
