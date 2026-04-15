// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.blockaccess;

import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;

public class BlockAccessEmptyGlowing extends BlockAccessEmpty
{
    public static final BlockAccessEmptyGlowing INSTANCE;
    
    @Override
    public int func_175626_b(@Nonnull final BlockPos pos, final int lightValue) {
        return 15728880;
    }
    
    static {
        INSTANCE = new BlockAccessEmptyGlowing();
    }
}
