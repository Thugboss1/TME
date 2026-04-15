// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.tesr;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import appeng.client.render.FacingToRotation;
import net.minecraft.util.EnumFacing;
import appeng.block.storage.BlockSkyChest;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelChest;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.tile.storage.TileSkyChest;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class SkyChestTESR extends TileEntitySpecialRenderer<TileSkyChest>
{
    private static final ResourceLocation TEXTURE_STONE;
    private static final ResourceLocation TEXTURE_BLOCK;
    private final ModelChest simpleChest;
    
    public SkyChestTESR() {
        this.simpleChest = new ModelChest();
    }
    
    public void render(final TileSkyChest te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float p_render_10_) {
        GlStateManager.func_179126_j();
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179132_a(true);
        final ModelChest modelchest = this.simpleChest;
        if (destroyStage >= 0) {
            this.func_147499_a(SkyChestTESR.field_178460_a[destroyStage]);
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(4.0f, 4.0f, 1.0f);
            GlStateManager.func_179109_b(0.0625f, 0.0625f, 0.0625f);
            GlStateManager.func_179128_n(5888);
        }
        else {
            final BlockSkyChest.SkyChestType chestType = getChestType(te);
            this.func_147499_a((chestType == BlockSkyChest.SkyChestType.STONE) ? SkyChestTESR.TEXTURE_STONE : SkyChestTESR.TEXTURE_BLOCK);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179109_b((float)x, (float)y + 1.0f, (float)z + 1.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        if (te != null) {
            GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
            EnumFacing forward = te.getForward();
            EnumFacing up = te.getUp();
            if (forward == EnumFacing.SOUTH) {
                forward = EnumFacing.NORTH;
            }
            else if (forward == EnumFacing.NORTH) {
                forward = EnumFacing.SOUTH;
            }
            if (up == EnumFacing.SOUTH) {
                up = EnumFacing.NORTH;
            }
            else if (up == EnumFacing.NORTH) {
                up = EnumFacing.SOUTH;
            }
            FacingToRotation.get(forward, up).glRotateCurrentMat();
            GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        }
        float f = (te != null) ? (te.getPrevLidAngle() + (te.getLidAngle() - te.getPrevLidAngle()) * partialTicks) : 0.0f;
        f = 1.0f - f;
        f = 1.0f - f * f * f;
        modelchest.field_78234_a.field_78795_f = -(f * 1.5707964f);
        modelchest.func_78231_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (destroyStage >= 0) {
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5888);
        }
    }
    
    private static BlockSkyChest.SkyChestType getChestType(final TileSkyChest te) {
        if (te == null) {
            return BlockSkyChest.SkyChestType.BLOCK;
        }
        final Block blockType = te.func_145838_q();
        if (blockType instanceof BlockSkyChest) {
            return ((BlockSkyChest)blockType).type;
        }
        return BlockSkyChest.SkyChestType.BLOCK;
    }
    
    static {
        TEXTURE_STONE = new ResourceLocation("appliedenergistics2", "textures/models/skychest.png");
        TEXTURE_BLOCK = new ResourceLocation("appliedenergistics2", "textures/models/skyblockchest.png");
    }
}
