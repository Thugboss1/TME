// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.render;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemBlock;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import com.buuz135.industrial.proxy.client.infopiece.IHasDisplayStack;
import net.minecraft.block.properties.IProperty;
import com.buuz135.industrial.proxy.block.BlockLabel;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.tileentity.TileEntity;
import com.buuz135.industrial.proxy.block.tile.TileEntityLabel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class LabelTESR extends TileEntitySpecialRenderer<TileEntityLabel>
{
    private static String getFormatedString(final int amount, final TileEntityLabel.FormatType type) {
        return type.getFormat().apply(amount);
    }
    
    public void render(final TileEntityLabel te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        if (!te.func_145831_w().func_180495_p(te.func_174877_v()).func_177230_c().equals(BlockRegistry.blockLabel)) {
            return;
        }
        final TileEntity tileEntity = te.func_145831_w().func_175625_s(te.func_174877_v().func_177972_a((EnumFacing)te.func_145831_w().func_180495_p(te.func_174877_v()).func_177229_b((IProperty)BlockLabel.FACING)));
        if (tileEntity instanceof IHasDisplayStack) {
            final ItemStack stack = ((IHasDisplayStack)tileEntity).getItemStack();
            if (!((IHasDisplayStack)tileEntity).getItemStack().func_190926_b()) {
                GlStateManager.func_179094_E();
                if (Minecraft.func_71379_u()) {
                    GlStateManager.func_179103_j(7425);
                }
                else {
                    GlStateManager.func_179103_j(7424);
                }
                GlStateManager.func_179137_b(x + 0.5, y + 0.45, z);
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179147_l();
                GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                GlStateManager.func_179132_a(true);
                Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
                Minecraft.func_71410_x().func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
                GlStateManager.func_179091_B();
                GlStateManager.func_179141_d();
                GlStateManager.func_179092_a(516, 0.1f);
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                this.rotate((EnumFacing)te.func_145831_w().func_180495_p(te.func_174877_v()).func_177229_b((IProperty)BlockLabel.FACING));
                if (!(stack.func_77973_b() instanceof ItemBlock)) {
                    GlStateManager.func_179137_b(0.0, 0.1, 0.0);
                    GlStateManager.func_179139_a(0.7, 0.7, 0.7);
                }
                IBakedModel bakedModel = Minecraft.func_71410_x().func_175599_af().func_184393_a(stack, (World)null, (EntityLivingBase)Minecraft.func_71410_x().field_71439_g);
                bakedModel = ForgeHooksClient.handleCameraTransforms(bakedModel, ItemCameraTransforms.TransformType.GROUND, false);
                Minecraft.func_71410_x().func_175599_af().func_180454_a(stack, bakedModel);
                GlStateManager.func_179118_c();
                GlStateManager.func_179101_C();
                GlStateManager.func_179140_f();
                Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
                Minecraft.func_71410_x().func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174935_a();
                GlStateManager.func_179084_k();
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179121_F();
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(x + 0.5, y + 0.35, z);
                this.rotate((EnumFacing)te.func_145831_w().func_180495_p(te.func_174877_v()).func_177229_b((IProperty)BlockLabel.FACING));
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                final float size = 0.0045f;
                final float factor = 2.0f;
                GlStateManager.func_179152_a(size * factor, size * factor, size);
                final String string = getFormatedString(((IHasDisplayStack)tileEntity).getDisplayAmount(), stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null) ? TileEntityLabel.FormatType.FLUID : te.getFormatType());
                Minecraft.func_71410_x().field_71466_p.func_78276_b(string, -Minecraft.func_71410_x().field_71466_p.func_78256_a(string) / 2, 0, 16777215);
                GlStateManager.func_179121_F();
            }
        }
    }
    
    private void rotate(final EnumFacing facing) {
        if (facing == EnumFacing.NORTH) {
            GlStateManager.func_179137_b(0.0, 0.0, 0.0635);
        }
        if (facing == EnumFacing.EAST) {
            GlStateManager.func_179137_b(0.436875, 0.0, 0.5);
            GlStateManager.func_179114_b(90.0f, 0.0f, -1.0f, 0.0f);
        }
        if (facing == EnumFacing.SOUTH) {
            GlStateManager.func_179137_b(0.0, 0.0, 0.9375);
            GlStateManager.func_179114_b(180.0f, 0.0f, -1.0f, 0.0f);
        }
        if (facing == EnumFacing.WEST) {
            GlStateManager.func_179137_b(-0.436875, 0.0, 0.5);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        }
    }
}
