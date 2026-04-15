// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import flaxbeard.immersivepetroleum.client.model.ModelPumpjack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityPumpjack;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class MultiblockPumpjackRenderer extends TileEntitySpecialRenderer<TileEntityPumpjack.TileEntityPumpjackParent>
{
    private static ModelPumpjack model;
    private static ModelPumpjack modelM;
    private static String texture;
    
    public void render(final TileEntityPumpjack.TileEntityPumpjackParent te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (te != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y - 1.0, z);
            final EnumFacing rotation = te.facing;
            if (rotation == EnumFacing.NORTH) {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(-1.0f, 0.0f, 0.0f);
            }
            else if (rotation == EnumFacing.WEST) {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
            }
            else if (rotation == EnumFacing.SOUTH) {
                GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
            }
            GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
            if (te.mirrored) {}
            ClientUtils.bindTexture(MultiblockPumpjackRenderer.texture);
            final float ticks = te.activeTicks + (te.wasActive ? partialTicks : 0.0f);
            final ModelPumpjack model = MultiblockPumpjackRenderer.model;
            final ModelPumpjack modelM = MultiblockPumpjackRenderer.modelM;
            final float n = 1.5f * ticks;
            modelM.ticks = n;
            model.ticks = n;
            if (te.mirrored) {
                MultiblockPumpjackRenderer.modelM.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            }
            else {
                MultiblockPumpjackRenderer.model.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            }
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        MultiblockPumpjackRenderer.model = new ModelPumpjack(false);
        MultiblockPumpjackRenderer.modelM = new ModelPumpjack(true);
        MultiblockPumpjackRenderer.texture = "immersivepetroleum:textures/models/pumpjack.png";
    }
}
