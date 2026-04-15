// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.render;

import com.buuz135.industrial.tile.world.LaserBaseTile;
import javax.vecmath.Vector3d;
import net.minecraft.client.renderer.BufferBuilder;
import com.buuz135.industrial.utils.BlockUtils;
import com.buuz135.industrial.proxy.client.ClientProxy;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.text.TextComponentTranslation;
import com.buuz135.industrial.tile.world.LaserDrillTile;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class LaserDrillSpecialRender<L extends CustomElectricMachine> extends TileEntitySpecialRenderer<LaserDrillTile>
{
    public void render(final LaserDrillTile tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (tile.getLaserBasePos() == null) {
            this.func_190052_a((TileEntity)tile, new TextComponentTranslation("text.industrialforegoing.display.no_laser_base", new Object[0]).func_150261_e(), x, y, z, 16);
            return;
        }
        this.func_147499_a(ClientProxy.beacon);
        BlockUtils.renderLaserBeam((TileEntity)tile, x, y, z, tile.getFacing().func_176734_d(), partialTicks, 1);
    }
    
    private void drawLine(final BufferBuilder tess, final Vector3d v1, final Vector3d v2, final LaserBaseTile tile) {
        tess.func_181662_b(v1.getX(), v1.getY(), v1.getZ()).func_181675_d();
        double x = ((int)v1.getX() == -1) ? 0.0 : (((int)v1.getX() == 2) ? 1.0 : v2.x);
        double z = ((int)v1.getZ() == -1) ? 0.0 : (((int)v1.getZ() == 2) ? 1.0 : v2.z);
        final double time = (double)(tile.func_145831_w().func_72820_D() % 80L);
        if (x == 0.0) {
            z = ((time < 40.0) ? (time / 40.0) : (2.0 - time / 40.0));
        }
        else if (x == -1.0) {
            x = ((time > 40.0) ? (-2.0 + time / 40.0) : (-time / 40.0));
        }
        else if (z == 0.0) {
            x = ((time > 40.0) ? (-1.0 + time / 40.0) : (1.0 - time / 40.0));
        }
        else if (z == 1.0) {
            x = ((time < 40.0) ? (time / 40.0) : (2.0 - time / 40.0));
        }
        tess.func_181662_b(x, -1.0 + tile.getCurrentWork() / (double)tile.getMaxWork(), z).func_181675_d();
    }
}
