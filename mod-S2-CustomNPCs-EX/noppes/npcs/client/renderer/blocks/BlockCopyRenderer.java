// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.renderer.blocks;

import noppes.npcs.CustomItems;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.blocks.tiles.TileCopy;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.schematics.Schematic;
import net.minecraft.item.ItemStack;

public class BlockCopyRenderer extends BlockRendererInterface
{
    private static final ItemStack item;
    public static Schematic schematic;
    public static BlockPos pos;
    
    public void func_192841_a(final TileEntity var1, final double x, final double y, final double z, final float var8, final int blockDamage, final float alpha) {
        final TileCopy tile = (TileCopy)var1;
        GlStateManager.func_179094_E();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179084_k();
        GlStateManager.func_179137_b(x, y, z);
        this.drawSelectionBox(new BlockPos((int)tile.width, (int)tile.height, (int)tile.length));
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        Minecraft.func_71410_x().func_175599_af().func_181564_a(BlockCopyRenderer.item, ItemCameraTransforms.TransformType.NONE);
        GlStateManager.func_179121_F();
    }
    
    public void drawSelectionBox(final BlockPos pos) {
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        GlStateManager.func_179129_p();
        GlStateManager.func_179084_k();
        final AxisAlignedBB bb = new AxisAlignedBB(BlockPos.field_177992_a, pos);
        GlStateManager.func_179109_b(0.001f, 0.001f, 0.001f);
        RenderGlobal.func_189697_a(bb, 1.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179098_w();
        GlStateManager.func_179145_e();
        GlStateManager.func_179089_o();
        GlStateManager.func_179084_k();
    }
    
    static {
        item = new ItemStack(CustomItems.copy);
        BlockCopyRenderer.schematic = null;
        BlockCopyRenderer.pos = null;
    }
}
