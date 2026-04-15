// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.multiblockstate;

import net.minecraft.block.properties.IProperty;
import com.google.common.collect.ImmutableMap;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.model.XUBlockState;

public class XUBlockStateMulti extends XUBlockState
{
    public final XUBlock mainBlock;
    
    public XUBlockStateMulti(final Block blockIn, final ImmutableMap<IProperty<?>, Comparable<?>> propertiesIn, final XUBlock mainBlock) {
        super(blockIn, propertiesIn);
        this.mainBlock = mainBlock;
    }
}
