// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import flaxbeard.immersivepetroleum.client.model.ModelDistillationTower;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityDistillationTower;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class MultiblockDistillationTowerRenderer extends TileEntitySpecialRenderer<TileEntityDistillationTower.TileEntityDistillationTowerParent>
{
    private static ModelDistillationTower model;
    private static ModelDistillationTower modelM;
    private static String texture;
    private static String textureOn;
    private static String textureM;
    private static String textureOnM;
    
    public boolean isGlobalRenderer(final TileEntityDistillationTower.TileEntityDistillationTowerParent te) {
        return true;
    }
    
    public void render(final TileEntityDistillationTower.TileEntityDistillationTowerParent te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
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
            GlStateManager.func_179109_b(-3.0f, 0.0f, 0.0f);
            if (te.mirrored) {
                GlStateManager.func_179109_b(0.0f, 0.0f, -3.0f);
            }
            final float ticks = Minecraft.func_71410_x().field_71439_g.field_70173_aa + partialTicks;
            if (te.mirrored) {
                ClientUtils.bindTexture(MultiblockDistillationTowerRenderer.textureM);
                MultiblockDistillationTowerRenderer.modelM.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                ClientUtils.bindTexture(te.shouldRenderAsActive() ? MultiblockDistillationTowerRenderer.textureOnM : MultiblockDistillationTowerRenderer.textureM);
                MultiblockDistillationTowerRenderer.modelM.renderFurnace(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            }
            else {
                ClientUtils.bindTexture(MultiblockDistillationTowerRenderer.texture);
                MultiblockDistillationTowerRenderer.model.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                ClientUtils.bindTexture(te.shouldRenderAsActive() ? MultiblockDistillationTowerRenderer.textureOn : MultiblockDistillationTowerRenderer.texture);
                MultiblockDistillationTowerRenderer.model.renderFurnace(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            }
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        MultiblockDistillationTowerRenderer.model = new ModelDistillationTower(false);
        MultiblockDistillationTowerRenderer.modelM = new ModelDistillationTower(true);
        MultiblockDistillationTowerRenderer.texture = "immersivepetroleum:textures/models/distillation_tower.png";
        MultiblockDistillationTowerRenderer.textureOn = "immersivepetroleum:textures/models/furnace_hot.png";
        MultiblockDistillationTowerRenderer.textureM = "immersivepetroleum:textures/models/distillation_tower_m.png";
        MultiblockDistillationTowerRenderer.textureOnM = "immersivepetroleum:textures/models/furnace_hot_m.png";
    }
}
