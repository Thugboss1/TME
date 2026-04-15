// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

@Deprecated
public interface IMultiBlockPart
{
    boolean isStructureValid();
    
    boolean validateStructure();
    
    IMultiBlockPart getController();
}
