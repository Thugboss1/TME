// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.client;

import net.minecraft.tileentity.TileEntity;
import com.feed_the_beast.ftbquests.tile.TileRewardCollector;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderRewardCollector extends TileEntitySpecialRenderer<TileRewardCollector>
{
    public void render(final TileRewardCollector screen, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!ClientQuestFile.exists()) {
            return;
        }
    }
}
