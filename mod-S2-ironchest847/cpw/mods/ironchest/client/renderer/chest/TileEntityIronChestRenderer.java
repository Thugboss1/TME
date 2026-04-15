// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.client.renderer.chest;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import com.google.common.primitives.SignedBytes;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.properties.IProperty;
import cpw.mods.ironchest.common.blocks.chest.BlockIronChest;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import cpw.mods.ironchest.common.core.IronChestBlocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.renderer.entity.RenderEntityItem;
import java.util.Random;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityIronChest;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileEntityIronChestRenderer extends TileEntitySpecialRenderer<TileEntityIronChest>
{
    private Random random;
    private RenderEntityItem itemRenderer;
    private ModelChest model;
    private static float[][] shifts;
    private static EntityItem customItem;
    private static float halfPI;
    
    public TileEntityIronChestRenderer() {
        this.model = new ModelChest();
        this.random = new Random();
    }
    
    public void render(final TileEntityIronChest te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float partial) {
        if (te == null || te.func_145837_r()) {
            return;
        }
        EnumFacing facing = EnumFacing.SOUTH;
        IronChestType type = te.getType();
        if (te.func_145830_o() && te.func_145831_w().func_180495_p(te.func_174877_v()).func_177230_c() == IronChestBlocks.ironChestBlock) {
            facing = te.getFacing();
            final IBlockState state = te.func_145831_w().func_180495_p(te.func_174877_v());
            type = (IronChestType)state.func_177229_b((IProperty)BlockIronChest.VARIANT_PROP);
        }
        if (destroyStage >= 0) {
            this.func_147499_a(TileEntityIronChestRenderer.field_178460_a[destroyStage]);
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(4.0f, 4.0f, 1.0f);
            GlStateManager.func_179109_b(0.0625f, 0.0625f, 0.0625f);
            GlStateManager.func_179128_n(5888);
        }
        else {
            this.func_147499_a(type.modelTexture);
        }
        GlStateManager.func_179094_E();
        if (type == IronChestType.CRYSTAL) {
            GlStateManager.func_179129_p();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179109_b((float)x, (float)y + 1.0f, (float)z + 1.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        switch (facing) {
            case NORTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179114_b(0.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            default: {
                GlStateManager.func_179114_b(0.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
        }
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        float lidangle = te.prevLidAngle + (te.lidAngle - te.prevLidAngle) * partialTicks;
        lidangle = 1.0f - lidangle;
        lidangle = 1.0f - lidangle * lidangle * lidangle;
        if (type.isTransparent()) {
            GlStateManager.func_179152_a(1.0f, 0.99f, 1.0f);
        }
        this.model.field_78234_a.field_78795_f = -lidangle * TileEntityIronChestRenderer.halfPI;
        this.model.func_78231_a();
        if (destroyStage >= 0) {
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5888);
        }
        if (type == IronChestType.CRYSTAL) {
            GlStateManager.func_179089_o();
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (type.isTransparent() && te.func_145835_a(this.field_147501_a.field_147560_j, this.field_147501_a.field_147561_k, this.field_147501_a.field_147558_l) < 128.0) {
            this.random.setSeed(254L);
            int shift = 0;
            float blockScale = 0.7f;
            final float timeD = (float)(360.0 * (System.currentTimeMillis() & 0x3FFFL) / 16383.0) - partialTicks;
            if (((ItemStack)te.getTopItems().get(1)).func_190926_b()) {
                shift = 8;
                blockScale = 0.85f;
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)x, (float)y, (float)z);
            if (TileEntityIronChestRenderer.customItem == null) {
                TileEntityIronChestRenderer.customItem = new EntityItem(this.func_178459_a());
            }
            TileEntityIronChestRenderer.customItem.field_70290_d = 0.0f;
            for (final ItemStack item : te.getTopItems()) {
                if (shift > TileEntityIronChestRenderer.shifts.length) {
                    break;
                }
                if (shift > 8) {
                    break;
                }
                if (item.func_190926_b()) {
                    ++shift;
                }
                else {
                    final float shiftX = TileEntityIronChestRenderer.shifts[shift][0];
                    final float shiftY = TileEntityIronChestRenderer.shifts[shift][1];
                    final float shiftZ = TileEntityIronChestRenderer.shifts[shift][2];
                    ++shift;
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(shiftX, shiftY, shiftZ);
                    GlStateManager.func_179114_b(timeD, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179152_a(blockScale, blockScale, blockScale);
                    TileEntityIronChestRenderer.customItem.func_92058_a(item);
                    if (this.itemRenderer == null) {
                        this.itemRenderer = new RenderEntityItem(Minecraft.func_71410_x().func_175598_ae(), Minecraft.func_71410_x().func_175599_af()) {
                            public int func_177078_a(final ItemStack stack) {
                                return SignedBytes.saturatedCast((long)(Math.min(stack.func_190916_E() / 32, 15) + 1));
                            }
                            
                            public boolean shouldBob() {
                                return false;
                            }
                            
                            public boolean shouldSpreadItems() {
                                return true;
                            }
                        };
                    }
                    this.itemRenderer.func_76986_a(TileEntityIronChestRenderer.customItem, 0.0, 0.0, 0.0, 0.0f, partialTicks);
                    GlStateManager.func_179121_F();
                }
            }
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        TileEntityIronChestRenderer.shifts = new float[][] { { 0.3f, 0.45f, 0.3f }, { 0.7f, 0.45f, 0.3f }, { 0.3f, 0.45f, 0.7f }, { 0.7f, 0.45f, 0.7f }, { 0.3f, 0.1f, 0.3f }, { 0.7f, 0.1f, 0.3f }, { 0.3f, 0.1f, 0.7f }, { 0.7f, 0.1f, 0.7f }, { 0.5f, 0.32f, 0.5f } };
        TileEntityIronChestRenderer.halfPI = 1.5707964f;
    }
}
