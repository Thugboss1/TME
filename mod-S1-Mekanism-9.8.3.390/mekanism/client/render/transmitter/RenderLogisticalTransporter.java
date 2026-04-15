// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.transmitter;

import mekanism.common.content.transporter.HashedItem;
import javax.annotation.Nullable;
import mekanism.api.EnumColor;
import mekanism.common.util.MekanismUtils;
import java.util.EnumMap;
import net.minecraft.tileentity.TileEntity;
import java.util.HashMap;
import net.minecraft.init.Blocks;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.Collection;
import mekanism.common.item.ItemConfigurator;
import mekanism.common.tile.transmitter.TileEntityDiversionTransporter;
import net.minecraft.entity.Entity;
import mekanism.common.base.ILogisticalTransporter;
import mekanism.common.util.TransporterUtils;
import mekanism.common.content.transporter.TransporterStack;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.common.config.MekanismConfig;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.item.EntityItem;
import mekanism.client.model.ModelTransporterBox;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import mekanism.common.tile.transmitter.TileEntityLogisticalTransporter;

public class RenderLogisticalTransporter extends RenderTransmitterBase<TileEntityLogisticalTransporter>
{
    private static Map<EnumFacing, Map<Integer, MekanismRenderer.DisplayInteger>> cachedOverlays;
    private static final ResourceLocation transporterBox;
    private static TextureAtlasSprite gunpowderIcon;
    private static TextureAtlasSprite torchOffIcon;
    private static TextureAtlasSprite torchOnIcon;
    private ModelTransporterBox modelBox;
    private EntityItem entityItem;
    private Render<EntityItem> renderer;
    
    public RenderLogisticalTransporter() {
        this.modelBox = new ModelTransporterBox();
        this.entityItem = new EntityItem((World)null);
        this.renderer = (Render<EntityItem>)Minecraft.func_71410_x().func_175598_ae().func_78715_a((Class)EntityItem.class);
    }
    
    public static void onStitch(final TextureMap map) {
        RenderLogisticalTransporter.cachedOverlays.clear();
        RenderLogisticalTransporter.gunpowderIcon = map.getTextureExtry("minecraft:items/gunpowder");
        RenderLogisticalTransporter.torchOffIcon = map.getTextureExtry("minecraft:blocks/redstone_torch_off");
        RenderLogisticalTransporter.torchOnIcon = map.getTextureExtry("minecraft:blocks/redstone_torch_on");
    }
    
    public void render(final TileEntityLogisticalTransporter transporter, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (MekanismConfig.current().client.opaqueTransmitters.val()) {
            return;
        }
        boolean pushed = false;
        final Collection<TransporterStack> inTransit = transporter.getTransmitter().getTransit();
        if (!inTransit.isEmpty()) {
            GlStateManager.func_179094_E();
            pushed = true;
            this.entityItem.func_174873_u();
            this.entityItem.field_70290_d = 0.0f;
            this.entityItem.func_70107_b(transporter.func_174877_v().func_177958_n() + 0.5, transporter.func_174877_v().func_177956_o() + 0.5, transporter.func_174877_v().func_177952_p() + 0.5);
            this.entityItem.field_70170_p = transporter.func_145831_w();
            final float partial = partialTick * transporter.tier.getSpeed();
            final Collection<TransporterStack> reducedTransit = this.getReducedTransit(inTransit);
            for (final TransporterStack stack : reducedTransit) {
                this.entityItem.func_92058_a(stack.itemStack);
                final float[] pos = TransporterUtils.getStackPosition(transporter.getTransmitter(), stack, partial);
                final float xShifted = (float)x + pos[0];
                final float yShifted = (float)y + pos[1];
                final float zShifted = (float)z + pos[2];
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(xShifted, yShifted, zShifted);
                GlStateManager.func_179152_a(0.75f, 0.75f, 0.75f);
                this.renderer.func_76986_a((Entity)this.entityItem, 0.0, 0.0, 0.0, 0.0f, 0.0f);
                GlStateManager.func_179121_F();
                if (stack.color != null) {
                    this.func_147499_a(RenderLogisticalTransporter.transporterBox);
                    GlStateManager.func_179094_E();
                    final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
                    GlStateManager.func_179129_p();
                    MekanismRenderer.color(stack.color);
                    GlStateManager.func_179109_b(xShifted, yShifted, zShifted);
                    this.modelBox.render(0.0625f);
                    MekanismRenderer.resetColor();
                    GlStateManager.func_179089_o();
                    MekanismRenderer.disableGlow(glowInfo);
                    GlStateManager.func_179121_F();
                }
            }
        }
        if (transporter instanceof TileEntityDiversionTransporter) {
            if (!pushed) {
                GlStateManager.func_179094_E();
                pushed = true;
            }
            final ItemStack itemStack = this.mc.field_71439_g.field_71071_by.func_70448_g();
            if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemConfigurator) {
                final RayTraceResult pos2 = this.mc.field_71439_g.func_174822_a(8.0, 1.0f);
                if (pos2 != null && pos2.field_178784_b != null && pos2.func_178782_a().equals((Object)transporter.func_174877_v())) {
                    final int mode = ((TileEntityDiversionTransporter)transporter).modes[pos2.field_178784_b.ordinal()];
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179089_o();
                    GlStateManager.func_179140_f();
                    final MekanismRenderer.GlowInfo glowInfo2 = MekanismRenderer.enableGlow();
                    GlStateManager.func_179103_j(7425);
                    GlStateManager.func_179118_c();
                    GlStateManager.func_179147_l();
                    GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.8f);
                    this.func_147499_a(TextureMap.field_110575_b);
                    GlStateManager.func_179109_b((float)x, (float)y, (float)z);
                    GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
                    GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
                    final int display = this.getOverlayDisplay(pos2.field_178784_b, mode).display;
                    GlStateManager.func_179148_o(display);
                    MekanismRenderer.resetColor();
                    GlStateManager.func_179084_k();
                    GlStateManager.func_179141_d();
                    MekanismRenderer.disableGlow(glowInfo2);
                    GlStateManager.func_179145_e();
                    GlStateManager.func_179129_p();
                    GlStateManager.func_179121_F();
                }
            }
        }
        if (pushed) {
            GlStateManager.func_179121_F();
        }
    }
    
    private Collection<TransporterStack> getReducedTransit(final Collection<TransporterStack> inTransit) {
        final Collection<TransporterStack> reducedTransit = new ArrayList<TransporterStack>();
        final Set<TransportInformation> information = new HashSet<TransportInformation>();
        for (final TransporterStack stack : inTransit) {
            if (stack != null && !stack.itemStack.func_190926_b() && information.add(new TransportInformation(stack))) {
                reducedTransit.add(stack);
            }
        }
        return reducedTransit;
    }
    
    private MekanismRenderer.DisplayInteger getOverlayDisplay(final EnumFacing side, final int mode) {
        if (RenderLogisticalTransporter.cachedOverlays.containsKey(side) && RenderLogisticalTransporter.cachedOverlays.get(side).containsKey(mode)) {
            return (MekanismRenderer.DisplayInteger)RenderLogisticalTransporter.cachedOverlays.get(side).get(mode);
        }
        TextureAtlasSprite icon = null;
        switch (mode) {
            case 0: {
                icon = RenderLogisticalTransporter.gunpowderIcon;
                break;
            }
            case 1: {
                icon = RenderLogisticalTransporter.torchOnIcon;
                break;
            }
            case 2: {
                icon = RenderLogisticalTransporter.torchOffIcon;
                break;
            }
        }
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.baseBlock = Blocks.field_150348_b;
        toReturn.setTexture(icon);
        final MekanismRenderer.DisplayInteger display = MekanismRenderer.DisplayInteger.createAndStart();
        if (RenderLogisticalTransporter.cachedOverlays.containsKey(side)) {
            RenderLogisticalTransporter.cachedOverlays.get(side).put(mode, display);
        }
        else {
            final Map<Integer, MekanismRenderer.DisplayInteger> map = new HashMap<Integer, MekanismRenderer.DisplayInteger>();
            map.put(mode, display);
            RenderLogisticalTransporter.cachedOverlays.put(side, map);
        }
        switch (side) {
            case DOWN: {
                toReturn.minY = -0.01;
                toReturn.maxY = 0.0;
                toReturn.minX = 0.0;
                toReturn.minZ = 0.0;
                toReturn.maxX = 1.0;
                toReturn.maxZ = 1.0;
                break;
            }
            case UP: {
                toReturn.minY = 1.0;
                toReturn.maxY = 1.01;
                toReturn.minX = 0.0;
                toReturn.minZ = 0.0;
                toReturn.maxX = 1.0;
                toReturn.maxZ = 1.0;
                break;
            }
            case NORTH: {
                toReturn.minZ = -0.01;
                toReturn.maxZ = 0.0;
                toReturn.minX = 0.0;
                toReturn.minY = 0.0;
                toReturn.maxX = 1.0;
                toReturn.maxY = 1.0;
                break;
            }
            case SOUTH: {
                toReturn.minZ = 1.0;
                toReturn.maxZ = 1.01;
                toReturn.minX = 0.0;
                toReturn.minY = 0.0;
                toReturn.maxX = 1.0;
                toReturn.maxY = 1.0;
                break;
            }
            case WEST: {
                toReturn.minX = -0.01;
                toReturn.maxX = 0.0;
                toReturn.minY = 0.0;
                toReturn.minZ = 0.0;
                toReturn.maxY = 1.0;
                toReturn.maxZ = 1.0;
                break;
            }
            case EAST: {
                toReturn.minX = 1.0;
                toReturn.maxX = 1.01;
                toReturn.minY = 0.0;
                toReturn.minZ = 0.0;
                toReturn.maxY = 1.0;
                toReturn.maxZ = 1.0;
                break;
            }
        }
        MekanismRenderer.renderObject(toReturn);
        MekanismRenderer.DisplayInteger.endList();
        return display;
    }
    
    static {
        RenderLogisticalTransporter.cachedOverlays = new EnumMap<EnumFacing, Map<Integer, MekanismRenderer.DisplayInteger>>(EnumFacing.class);
        transporterBox = MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "TransporterBox.png");
    }
    
    private static class TransportInformation
    {
        @Nullable
        private final EnumColor color;
        private final HashedItem item;
        private final int progress;
        
        private TransportInformation(final TransporterStack transporterStack) {
            this.progress = transporterStack.progress;
            this.color = transporterStack.color;
            this.item = new HashedItem(transporterStack.itemStack);
        }
        
        @Override
        public int hashCode() {
            int code = 1;
            code = 31 * code + this.progress;
            code = 31 * code + this.item.hashCode();
            if (this.color != null) {
                code = 31 * code + this.color.hashCode();
            }
            return code;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof TransportInformation) {
                final TransportInformation other = (TransportInformation)obj;
                return this.progress == other.progress && this.color == other.color && this.item.equals(other.item);
            }
            return false;
        }
    }
}
