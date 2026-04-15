// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client;

import net.ndrei.teslacorelib.blocks.OrientedBlock;
import com.buuz135.industrial.tile.block.CustomOrientedBlock;

public class BlockRenderRegistry
{
    public static void registerRender() {
        CustomOrientedBlock.blockList.stream().filter(CustomOrientedBlock::isEnabled).forEach(OrientedBlock::registerRenderer);
    }
}
