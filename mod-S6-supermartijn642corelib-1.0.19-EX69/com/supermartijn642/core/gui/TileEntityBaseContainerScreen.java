// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntityBaseContainerScreen<T extends TileEntity, X extends TileEntityBaseContainer<T>> extends ObjectBaseContainerScreen<T, X>
{
    public TileEntityBaseContainerScreen(final X screenContainer, final ITextComponent title) {
        super(screenContainer, title);
    }
}
