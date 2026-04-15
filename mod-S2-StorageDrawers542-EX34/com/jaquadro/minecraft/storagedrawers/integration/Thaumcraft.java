// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.integration;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.Vec3i;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.BufferBuilder;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thaumcraft.api.aspects.Aspect;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import com.jaquadro.minecraft.storagedrawers.api.event.DrawerPopulatedEvent;
import com.jaquadro.minecraft.storagedrawers.api.registry.IWailaTooltipHandler;
import com.jaquadro.minecraft.storagedrawers.api.render.IRenderLabel;
import com.jaquadro.minecraft.storagedrawers.api.StorageDrawersApi;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.api.items.ItemsTC;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.Item;
import com.jaquadro.minecraft.chameleon.integration.IntegrationModule;

public class Thaumcraft extends IntegrationModule
{
    private Item[] aspectItems;
    
    public String getModID() {
        return "thaumcraft";
    }
    
    public void init() throws Throwable {
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.aspectItems = new Item[] { ItemsTC.phial, ItemsTC.crystalEssence, ItemsTC.jarBrace, ItemsTC.label, Item.func_150898_a(BlocksTC.jarNormal), Item.func_150898_a(BlocksTC.jarVoid) };
        StorageDrawersApi.instance().renderRegistry().registerPreLabelRenderHandler(new LabelRenderHandler());
        StorageDrawersApi.instance().wailaRegistry().registerTooltipHandler(new WailaTooltipHandler());
    }
    
    public void postInit() {
    }
    
    @SubscribeEvent
    public void onDrawerPopulated(final DrawerPopulatedEvent event) {
        final IDrawer drawer = event.drawer;
        if (drawer.isEmpty()) {
            drawer.setExtendedData("aspect", null);
            return;
        }
        final ItemStack protoStack = drawer.getStoredItemPrototype();
        for (final Item item : this.aspectItems) {
            if (item == protoStack.func_77973_b()) {
                this.setDrawerAspect(drawer, protoStack);
                return;
            }
        }
    }
    
    private void setDrawerAspect(final IDrawer drawer, final ItemStack itemStack) {
        final NBTTagCompound compound = itemStack.func_77978_p();
        if (compound != null && compound.func_74764_b("AspectFilter")) {
            final String aspectFilter = compound.func_74779_i("AspectFilter");
            final Aspect aspect = Aspect.getAspect(aspectFilter);
            if (aspect != null) {
                drawer.setExtendedData("aspect", aspect);
                return;
            }
        }
        if (itemStack.func_77973_b() instanceof IEssentiaContainerItem) {
            final IEssentiaContainerItem container = (IEssentiaContainerItem)itemStack.func_77973_b();
            final AspectList aspects = container.getAspects(itemStack);
            if (aspects != null && aspects.size() != 0) {
                drawer.setExtendedData("aspect", aspects.getAspects()[0]);
            }
        }
    }
    
    private void renderQuad(final BufferBuilder tessellator, final int x, final int y, final int w, final int h, final int r, final int g, final int b, final int a) {
        tessellator.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        tessellator.func_181662_b((double)(x + 0), (double)(y + 0), 0.0).func_187315_a(0.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
        tessellator.func_181662_b((double)(x + 0), (double)(y + h), 0.0).func_187315_a(0.0, 1.0).func_181669_b(r, g, b, a).func_181675_d();
        tessellator.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_187315_a(1.0, 1.0).func_181669_b(r, g, b, a).func_181675_d();
        tessellator.func_181662_b((double)(x + w), (double)(y + 0), 0.0).func_187315_a(1.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }
    
    private class WailaTooltipHandler implements IWailaTooltipHandler
    {
        @Override
        public String transformItemName(final IDrawer drawer, final String defaultName) {
            final Object aspectObj = drawer.getExtendedData("aspect");
            if (!(aspectObj instanceof Aspect)) {
                return defaultName;
            }
            final Aspect aspect = (Aspect)aspectObj;
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            return defaultName + " (" + aspect.getName() + ")";
        }
    }
    
    private class LabelRenderHandler implements IRenderLabel
    {
        @Override
        public void render(final TileEntity tileEntity, final IDrawerGroup drawerGroup, final int slot, final float brightness, final float partialTickTime) {
            final IDrawer drawer = drawerGroup.getDrawer(slot);
            if (drawer == null) {
                return;
            }
            final Object aspectObj = drawer.getExtendedData("aspect");
            if (!(aspectObj instanceof Aspect)) {
                return;
            }
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            final BlockPos blockPos = tileEntity.func_174877_v().func_177963_a(0.5, 0.5, 0.5);
            final double distance = Math.sqrt(blockPos.func_177951_i((Vec3i)player.func_180425_c()));
            if (distance > 10.0) {
                return;
            }
            final Aspect aspect = (Aspect)aspectObj;
            int x = -4;
            int y = -4;
            int w = 8;
            int h = 8;
            if (drawerGroup.getDrawerCount() == 2) {
                x = -16;
                y = 0;
                w = 16;
                h = 16;
            }
            float alpha = 1.0f;
            if (distance > 3.0) {
                alpha = 1.0f - (float)((distance - 3.0) / 7.0);
            }
            final int color = aspect.getColor();
            final float r = (float)(color >> 16 & 0xFF);
            final float g = (float)(color >> 8 & 0xFF);
            final float b = (float)(color & 0xFF);
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179141_d();
            GlStateManager.func_179088_q();
            GlStateManager.func_179136_a(-1.0f, -1.0f);
            final ResourceLocation aspectResource = aspect.getImage();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(aspectResource);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder worldRenderer = tessellator.func_178180_c();
            Thaumcraft.this.renderQuad(worldRenderer, x, y, w, h, (int)r, (int)g, (int)b, (int)(alpha * 255.0f));
            GlStateManager.func_179113_r();
            GlStateManager.func_179118_c();
            GlStateManager.func_179084_k();
            GlStateManager.func_179145_e();
        }
    }
}
