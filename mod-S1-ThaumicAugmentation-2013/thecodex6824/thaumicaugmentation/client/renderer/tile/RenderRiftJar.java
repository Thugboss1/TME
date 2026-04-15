// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.api.util.FluxRiftReconstructor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IHorizontallyDirectionalBlock;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import thecodex6824.thaumicaugmentation.api.tile.CapabilityRiftJar;
import thecodex6824.thaumicaugmentation.api.tile.IRiftJar;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftJar;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderRiftJar extends TileEntitySpecialRenderer<TileRiftJar>
{
    public void render(final TileRiftJar te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        final IRiftJar jar = te.getCapability(CapabilityRiftJar.RIFT_JAR, null);
        if (jar != null) {
            int tess = 6;
            final Entity rv = (Entity)((Minecraft.func_71410_x().func_175606_aa() != null) ? Minecraft.func_71410_x().func_175606_aa() : Minecraft.func_71410_x().field_71439_g);
            final double dist = rv.func_174824_e(partialTicks).func_186679_c(te.func_174877_v().func_177958_n() + 0.5, te.func_174877_v().func_177956_o() + 0.25, te.func_174877_v().func_177952_p() + 0.5);
            if (dist <= 4096.0) {
                if (dist > 256.0) {
                    tess = 2;
                }
                else if (dist > 64.0) {
                    tess = 3;
                }
                final IBlockState state = te.func_145831_w().func_180495_p(te.func_174877_v());
                final FluxRiftReconstructor rift = jar.getRift();
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(x + 0.5, y + 0.375, z + 0.5);
                final EnumFacing dir = (EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION);
                if (dir != null) {
                    GlStateManager.func_179114_b(dir.func_185119_l(), 0.0f, 1.0f, 0.0f);
                }
                final AxisAlignedBB box = rift.getBoundingBox();
                GlStateManager.func_179139_a(0.3125 / (Math.max(Math.abs(box.field_72340_a), Math.abs(box.field_72336_d)) + 0.075), 0.375 / (Math.max(Math.abs(box.field_72338_b), Math.abs(box.field_72337_e)) + 0.075), 0.3125 / (Math.max(Math.abs(box.field_72339_c), Math.abs(box.field_72334_f)) + 0.075));
                ThaumicAugmentation.proxy.getRenderHelper().renderFluxRift(rift, 0, partialTicks, tess, true);
                GlStateManager.func_179121_F();
            }
        }
    }
}
