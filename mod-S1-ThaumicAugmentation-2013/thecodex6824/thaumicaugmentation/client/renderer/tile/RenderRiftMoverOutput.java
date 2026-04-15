// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraft.util.math.Vec3d;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.tile.CapabilityRiftJar;
import thecodex6824.thaumicaugmentation.api.tile.IRiftJar;
import net.minecraft.entity.Entity;
import thaumcraft.common.lib.utils.EntityUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftMoverOutput;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderRiftMoverOutput extends TileEntitySpecialRenderer<TileRiftMoverOutput>
{
    public void render(final TileRiftMoverOutput te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        if (EntityUtils.hasGoggles((Entity)Minecraft.func_71410_x().field_71439_g)) {
            final Vec3d origin = te.findLocalRiftPos();
            if (origin != null) {
                final TileEntity below = te.func_145831_w().func_175625_s(te.func_174877_v().func_177977_b());
                if (below != null) {
                    final IRiftJar jar = (IRiftJar)below.getCapability((Capability)CapabilityRiftJar.RIFT_JAR, (EnumFacing)null);
                    if (jar != null) {
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179137_b(x + origin.field_72450_a, y + origin.field_72448_b, z + origin.field_72449_c);
                        this.func_147499_a(TATextures.GRID);
                        GlStateManager.func_179132_a(false);
                        GlStateManager.func_179147_l();
                        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                        ThaumicAugmentation.proxy.getRenderHelper().renderFluxRiftSolidLayer(jar.getRift(), 0, partialTicks, 6, 0.75f, 0.75f, 0.75f, 1.0f, false, 2);
                        GlStateManager.func_179132_a(true);
                        GlStateManager.func_179121_F();
                    }
                }
            }
        }
    }
}
