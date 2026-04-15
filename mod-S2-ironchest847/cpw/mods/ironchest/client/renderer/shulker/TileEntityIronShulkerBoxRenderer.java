// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.client.renderer.shulker;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import com.google.common.primitives.SignedBytes;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.properties.IProperty;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;
import cpw.mods.ironchest.common.blocks.shulker.BlockIronShulkerBox;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.client.model.ModelShulker;
import net.minecraft.client.renderer.entity.RenderEntityItem;
import java.util.Random;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileEntityIronShulkerBoxRenderer extends TileEntitySpecialRenderer<TileEntityIronShulkerBox>
{
    private Random random;
    private RenderEntityItem itemRenderer;
    private final ModelShulker model;
    private static float[][] shifts;
    private static EntityItem customItem;
    
    public TileEntityIronShulkerBoxRenderer() {
        this.model = new ModelShulker();
        this.random = new Random();
    }
    
    public void render(final TileEntityIronShulkerBox te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (te == null || te.func_145837_r()) {
            return;
        }
        EnumFacing enumfacing = EnumFacing.UP;
        IronShulkerBoxType type = te.getType();
        if (te.func_145830_o()) {
            final IBlockState iblockstate = this.func_178459_a().func_180495_p(te.func_174877_v());
            if (iblockstate.func_177230_c() instanceof BlockIronShulkerBox) {
                enumfacing = te.getFacing();
                type = (IronShulkerBoxType)iblockstate.func_177229_b((IProperty)BlockIronShulkerBox.VARIANT_PROP);
            }
        }
        GlStateManager.func_179126_j();
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179129_p();
        if (destroyStage >= 0) {
            this.func_147499_a(TileEntityIronShulkerBoxRenderer.field_178460_a[destroyStage]);
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(4.0f, 4.0f, 1.0f);
            GlStateManager.func_179109_b(0.0625f, 0.0625f, 0.0625f);
            GlStateManager.func_179128_n(5888);
        }
        else {
            final ResourceLocation rs = new ResourceLocation("ironchest", "textures/model/shulker/" + te.getColor().func_176610_l() + "/shulker_" + te.getColor().func_176610_l() + type.modelTexture);
            this.func_147499_a(rs);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        if (destroyStage < 0) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        }
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
        GlStateManager.func_179152_a(0.9995f, 0.9995f, 0.9995f);
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        switch (enumfacing) {
            case DOWN: {
                GlStateManager.func_179109_b(0.0f, 2.0f, 0.0f);
                GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case NORTH: {
                GlStateManager.func_179109_b(0.0f, 1.0f, 1.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179109_b(0.0f, 1.0f, -1.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179109_b(-1.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179109_b(1.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
        }
        this.model.field_187067_b.func_78785_a(0.0625f);
        GlStateManager.func_179109_b(0.0f, -te.getProgress(partialTicks) * 0.5f, 0.0f);
        GlStateManager.func_179114_b(270.0f * te.getProgress(partialTicks), 0.0f, 1.0f, 0.0f);
        this.model.field_187068_c.func_78785_a(0.0625f);
        GlStateManager.func_179089_o();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (destroyStage >= 0) {
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5888);
        }
        if (type == IronShulkerBoxType.CRYSTAL) {
            GlStateManager.func_179089_o();
        }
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
            if (TileEntityIronShulkerBoxRenderer.customItem == null) {
                TileEntityIronShulkerBoxRenderer.customItem = new EntityItem(this.func_178459_a());
            }
            TileEntityIronShulkerBoxRenderer.customItem.field_70290_d = 0.0f;
            for (final ItemStack item : te.getTopItems()) {
                if (shift > TileEntityIronShulkerBoxRenderer.shifts.length) {
                    break;
                }
                if (shift > 8) {
                    break;
                }
                if (item.func_190926_b()) {
                    ++shift;
                }
                else {
                    final float shiftX = TileEntityIronShulkerBoxRenderer.shifts[shift][0];
                    final float shiftY = TileEntityIronShulkerBoxRenderer.shifts[shift][1];
                    final float shiftZ = TileEntityIronShulkerBoxRenderer.shifts[shift][2];
                    ++shift;
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(shiftX, shiftY, shiftZ);
                    GlStateManager.func_179114_b(timeD, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179152_a(blockScale, blockScale, blockScale);
                    TileEntityIronShulkerBoxRenderer.customItem.func_92058_a(item);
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
                    this.itemRenderer.func_76986_a(TileEntityIronShulkerBoxRenderer.customItem, 0.0, 0.0, 0.0, 0.0f, partialTicks);
                    GlStateManager.func_179121_F();
                }
            }
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        TileEntityIronShulkerBoxRenderer.shifts = new float[][] { { 0.3f, 0.45f, 0.3f }, { 0.7f, 0.45f, 0.3f }, { 0.3f, 0.45f, 0.7f }, { 0.7f, 0.45f, 0.7f }, { 0.3f, 0.1f, 0.3f }, { 0.7f, 0.1f, 0.3f }, { 0.3f, 0.1f, 0.7f }, { 0.7f, 0.1f, 0.7f }, { 0.5f, 0.32f, 0.5f } };
    }
}
