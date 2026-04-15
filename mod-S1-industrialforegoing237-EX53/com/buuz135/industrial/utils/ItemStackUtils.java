// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.IFluidTank;
import java.awt.Color;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import java.util.ArrayList;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;

public class ItemStackUtils
{
    @SideOnly(Side.CLIENT)
    public static void renderItemIntoGUI(final ItemStack stack, final int x, final int y, final int gl) {
        GlStateManager.func_179094_E();
        RenderHelper.func_74520_c();
        final RenderItem renderItem = Minecraft.func_71410_x().func_175599_af();
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        Minecraft.func_71410_x().func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
        GlStateManager.func_179091_B();
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        IBakedModel bakedmodel = renderItem.func_184393_a(stack, (World)null, (EntityLivingBase)null);
        GlStateManager.func_179109_b((float)x, (float)y, 100.0f + renderItem.field_77023_b);
        GlStateManager.func_179109_b(8.0f, 8.0f, 0.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
        GlStateManager.func_179152_a(16.0f, 16.0f, 16.0f);
        if (bakedmodel.func_177556_c()) {
            GlStateManager.func_179145_e();
        }
        else {
            GlStateManager.func_179140_f();
        }
        bakedmodel = ForgeHooksClient.handleCameraTransforms(bakedmodel, ItemCameraTransforms.TransformType.GUI, false);
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
            if (bakedmodel.func_188618_c()) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179091_B();
                TileEntityItemStackRenderer.field_147719_a.func_179022_a(stack);
            }
            else {
                final Tessellator tessellator = Tessellator.func_178181_a();
                final BufferBuilder vertexbuffer = tessellator.func_178180_c();
                vertexbuffer.func_181668_a(gl, DefaultVertexFormats.field_176599_b);
                for (final EnumFacing enumfacing : EnumFacing.values()) {
                    renderQuads(vertexbuffer, bakedmodel.func_188616_a((IBlockState)null, enumfacing, 0L), -1, stack);
                }
                renderQuads(vertexbuffer, bakedmodel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L), -1, stack);
                tessellator.func_78381_a();
            }
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179118_c();
        GlStateManager.func_179101_C();
        GlStateManager.func_179140_f();
        GlStateManager.func_179121_F();
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        Minecraft.func_71410_x().func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174935_a();
    }
    
    private static void renderQuads(final BufferBuilder renderer, final List<BakedQuad> quads, final int color, final ItemStack stack) {
        final boolean flag = color == -1 && !stack.func_190926_b();
        for (int i = 0, j = quads.size(); i < j; ++i) {
            final BakedQuad bakedquad = quads.get(i);
            int k = color;
            if (flag && bakedquad.func_178212_b()) {
                k = Minecraft.func_71410_x().getItemColors().func_186728_a(stack, bakedquad.func_178211_c());
                if (EntityRenderer.field_78517_a) {
                    k = TextureUtil.func_177054_c(k);
                }
                k |= 0xFF000000;
            }
            LightUtil.renderQuadColor(renderer, bakedquad, k);
        }
    }
    
    public static void renderEntity(final int posX, final int posY, final int scale, final float mouseX, final float mouseY, final EntityLivingBase ent) {
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)posX, (float)posY, 50.0f);
        GlStateManager.func_179152_a((float)(-scale), (float)scale, (float)scale);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        final float f = ent.field_70761_aq;
        final float f2 = ent.field_70177_z;
        final float f3 = ent.field_70125_A;
        final float f4 = ent.field_70758_at;
        final float f5 = ent.field_70759_as;
        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        RenderHelper.func_74519_b();
        ent.field_70177_z = (float)Math.atan(mouseX / 40.0f) * 40.0f;
        ent.field_70125_A = -(float)Math.atan(mouseY / 40.0f) * 20.0f;
        ent.field_70759_as = ent.field_70177_z;
        ent.field_70758_at = ent.field_70177_z;
        GlStateManager.func_179109_b(0.0f, 0.0f, 0.0f);
        final RenderManager rendermanager = Minecraft.func_71410_x().func_175598_ae();
        rendermanager.func_178631_a(180.0f);
        rendermanager.func_178633_a(false);
        rendermanager.func_188391_a((Entity)ent, 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
        rendermanager.func_178633_a(true);
        ent.field_70761_aq = f;
        ent.field_70177_z = f2;
        ent.field_70125_A = f3;
        ent.field_70758_at = f4;
        ent.field_70759_as = f5;
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
    }
    
    public static boolean isStackOreDict(final ItemStack stack, final String string) {
        if (stack.func_190926_b()) {
            return false;
        }
        final int id = OreDictionary.getOreID(string);
        for (final int i : OreDictionary.getOreIDs(stack)) {
            if (i == id) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isOre(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        for (final int i : OreDictionary.getOreIDs(stack)) {
            if (OreDictionary.getOreName(i).startsWith("ore")) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isInventoryFull(final ItemStackHandler handler) {
        for (int i = 0; i < handler.getSlots(); ++i) {
            if (handler.getStackInSlot(i).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public static List<String> getOreDictionaryEntries(final ItemStack stack) {
        final List<String> dict = new ArrayList<String>();
        for (final int i : OreDictionary.getOreIDs(stack)) {
            dict.add(OreDictionary.getOreName(i));
        }
        return dict;
    }
    
    public static List<ItemStack> getOreItems(final String ore) {
        return (List<ItemStack>)OreDictionary.getOres(ore);
    }
    
    public static boolean isChorusFlower(final ItemStack stack) {
        return !Block.func_149634_a(stack.func_77973_b()).equals(Blocks.field_150350_a) && Block.func_149634_a(stack.func_77973_b()).equals(Blocks.field_185766_cS);
    }
    
    public static boolean acceptsFluidItem(final ItemStack stack) {
        return stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null) && !stack.func_77973_b().equals(ForgeModContainer.getInstance().universalBucket);
    }
    
    @SideOnly(Side.CLIENT)
    public static int getColor(final ItemStack stack) {
        return ColorUtils.getColorFrom(Minecraft.func_71410_x().func_175599_af().func_184393_a(stack, (World)Minecraft.func_71410_x().field_71441_e, (EntityLivingBase)Minecraft.func_71410_x().field_71439_g).func_177554_e(), Color.GRAY);
    }
    
    public static void fillItemFromTank(final ItemStackHandler fluidItems, final IFluidTank tank) {
        if (tank.getFluid() == null) {
            return;
        }
        final ItemStack stack = fluidItems.getStackInSlot(0).func_77946_l();
        if (!stack.func_190926_b() && stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            FluidActionResult result = FluidUtil.tryFillContainer(stack, (IFluidHandler)tank, tank.getCapacity(), (EntityPlayer)null, false);
            if (result.isSuccess() && (fluidItems.getStackInSlot(1).func_190926_b() || (ItemHandlerHelper.canItemStacksStack(result.getResult(), fluidItems.getStackInSlot(1)) && result.getResult().func_190916_E() + fluidItems.getStackInSlot(1).func_190916_E() <= result.getResult().func_77976_d()))) {
                result = FluidUtil.tryFillContainer(stack, (IFluidHandler)tank, tank.getCapacity(), (EntityPlayer)null, true);
                if (fluidItems.getStackInSlot(1).func_190926_b()) {
                    fluidItems.setStackInSlot(1, result.getResult());
                }
                else {
                    fluidItems.getStackInSlot(1).func_190917_f(1);
                }
                fluidItems.getStackInSlot(0).func_190918_g(1);
            }
        }
    }
    
    public static void fillTankFromItem(final ItemStackHandler fluidItems, final IFluidTank tank) {
        final ItemStack stack = fluidItems.getStackInSlot(0).func_77946_l();
        if (!stack.func_190926_b() && stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final IFluidHandlerItem cap = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            final FluidStack fluidStack = cap.drain(1000, false);
            if (fluidStack != null && tank.fill(fluidStack, false) == 0) {
                return;
            }
            FluidActionResult result = FluidUtil.tryEmptyContainer(stack, (IFluidHandler)tank, 1000, (EntityPlayer)null, false);
            if (result.isSuccess() && (fluidItems.getStackInSlot(1).func_190926_b() || (ItemHandlerHelper.canItemStacksStack(result.getResult(), fluidItems.getStackInSlot(1)) && result.getResult().func_190916_E() + fluidItems.getStackInSlot(1).func_190916_E() <= result.getResult().func_77976_d()))) {
                result = FluidUtil.tryEmptyContainer(stack, (IFluidHandler)tank, tank.getCapacity(), (EntityPlayer)null, true);
                if (fluidItems.getStackInSlot(1).func_190926_b()) {
                    fluidItems.setStackInSlot(1, result.getResult());
                }
                else {
                    fluidItems.getStackInSlot(1).func_190917_f(1);
                }
                fluidItems.getStackInSlot(0).func_190918_g(1);
            }
        }
    }
}
