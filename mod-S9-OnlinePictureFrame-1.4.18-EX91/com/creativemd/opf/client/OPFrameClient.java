// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf.client;

import com.creativemd.creativecore.client.rendering.model.CreativeBlockRenderHelper;
import com.creativemd.opf.OPFrame;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.creativemd.opf.block.TileEntityPicFrame;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class OPFrameClient
{
    public static void initClient() {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityPicFrame.class, (TileEntitySpecialRenderer)new PicTileRenderer());
        CreativeBlockRenderHelper.registerCreativeRenderedBlock(OPFrame.frame);
    }
}
