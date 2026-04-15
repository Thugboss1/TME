// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.tileentity;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.init.Blocks;
import mekanism.common.SideData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.common.tile.component.TileComponentConfig;
import java.util.Objects;
import mekanism.common.item.ItemConfigurator;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import java.util.EnumMap;
import net.minecraftforge.fml.client.FMLClientHandler;
import mekanism.client.render.MekanismRenderer;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import mekanism.common.base.ISideConfiguration;
import net.minecraft.tileentity.TileEntity;

@SideOnly(Side.CLIENT)
public class RenderConfigurableMachine<S extends TileEntity & ISideConfiguration> extends TileEntitySpecialRenderer<S>
{
    private Minecraft mc;
    private Map<EnumFacing, Map<TransmissionType, MekanismRenderer.DisplayInteger>> cachedOverlays;
    
    public RenderConfigurableMachine() {
        this.mc = FMLClientHandler.instance().getClient();
        this.cachedOverlays = new EnumMap<EnumFacing, Map<TransmissionType, MekanismRenderer.DisplayInteger>>(EnumFacing.class);
        this.field_147501_a = TileEntityRendererDispatcher.field_147556_a;
    }
    
    public void func_192841_a(final S configurable, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        final ItemStack itemStack = this.mc.field_71439_g.field_71071_by.func_70448_g();
        final Item item = itemStack.func_77973_b();
        if (!itemStack.func_190926_b() && item instanceof ItemConfigurator && ((ItemConfigurator)item).getState(itemStack).isConfigurating()) {
            final RayTraceResult pos = this.mc.field_71439_g.func_174822_a(8.0, 1.0f);
            if (pos != null) {
                final BlockPos bp = pos.func_178782_a();
                final TransmissionType type = Objects.requireNonNull(((ItemConfigurator)item).getState(itemStack).getTransmission(), "Configurating state requires transmission type");
                if (configurable.getConfig().supports(type) && bp.equals((Object)configurable.func_174877_v())) {
                    final SideData data = configurable.getConfig().getOutput(type, pos.field_178784_b, configurable.getOrientation());
                    if (data != TileComponentConfig.EMPTY) {
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179089_o();
                        GlStateManager.func_179140_f();
                        final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
                        GlStateManager.func_179103_j(7425);
                        GlStateManager.func_179118_c();
                        GlStateManager.func_179147_l();
                        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                        MekanismRenderer.color(data.color, 0.6f);
                        this.func_147499_a(TextureMap.field_110575_b);
                        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
                        final int display = this.getOverlayDisplay(pos.field_178784_b, type).display;
                        GlStateManager.func_179148_o(display);
                        MekanismRenderer.resetColor();
                        GlStateManager.func_179084_k();
                        GlStateManager.func_179141_d();
                        MekanismRenderer.disableGlow(glowInfo);
                        GlStateManager.func_179145_e();
                        GlStateManager.func_179129_p();
                        GlStateManager.func_179121_F();
                    }
                }
            }
        }
    }
    
    private MekanismRenderer.DisplayInteger getOverlayDisplay(final EnumFacing side, final TransmissionType type) {
        if (this.cachedOverlays.containsKey(side) && this.cachedOverlays.get(side).containsKey(type)) {
            return (MekanismRenderer.DisplayInteger)this.cachedOverlays.get(side).get(type);
        }
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.baseBlock = Blocks.field_150348_b;
        toReturn.setTexture(MekanismRenderer.overlays.get(type));
        final MekanismRenderer.DisplayInteger display = MekanismRenderer.DisplayInteger.createAndStart();
        if (this.cachedOverlays.containsKey(side)) {
            this.cachedOverlays.get(side).put(type, display);
        }
        else {
            final Map<TransmissionType, MekanismRenderer.DisplayInteger> map = new EnumMap<TransmissionType, MekanismRenderer.DisplayInteger>(TransmissionType.class);
            map.put(type, display);
            this.cachedOverlays.put(side, map);
        }
        switch (side) {
            case DOWN: {
                toReturn.minY = -0.01;
                toReturn.maxY = -0.001;
                toReturn.minX = 0.0;
                toReturn.minZ = 0.0;
                toReturn.maxX = 1.0;
                toReturn.maxZ = 1.0;
                break;
            }
            case UP: {
                toReturn.minY = 1.001;
                toReturn.maxY = 1.01;
                toReturn.minX = 0.0;
                toReturn.minZ = 0.0;
                toReturn.maxX = 1.0;
                toReturn.maxZ = 1.0;
                break;
            }
            case NORTH: {
                toReturn.minZ = -0.01;
                toReturn.maxZ = -0.001;
                toReturn.minX = 0.0;
                toReturn.minY = 0.0;
                toReturn.maxX = 1.0;
                toReturn.maxY = 1.0;
                break;
            }
            case SOUTH: {
                toReturn.minZ = 1.001;
                toReturn.maxZ = 1.01;
                toReturn.minX = 0.0;
                toReturn.minY = 0.0;
                toReturn.maxX = 1.0;
                toReturn.maxY = 1.0;
                break;
            }
            case WEST: {
                toReturn.minX = -0.01;
                toReturn.maxX = -0.001;
                toReturn.minY = 0.0;
                toReturn.minZ = 0.0;
                toReturn.maxY = 1.0;
                toReturn.maxZ = 1.0;
                break;
            }
            case EAST: {
                toReturn.minX = 1.001;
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
}
