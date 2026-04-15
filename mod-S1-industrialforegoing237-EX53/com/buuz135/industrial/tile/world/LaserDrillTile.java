// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.world;

import com.buuz135.industrial.proxy.client.render.LaserDrillSpecialRender;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import com.buuz135.industrial.utils.WorkUtils;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class LaserDrillTile extends CustomElectricMachine
{
    public LaserDrillTile() {
        super(LaserDrillTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
    }
    
    protected float performWork() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final BlockPos pos = this.getLaserBasePos();
        if (pos != null) {
            final LaserBaseTile tile = (LaserBaseTile)this.field_145850_b.func_175625_s(pos);
            tile.increaseWork();
            return 1.0f;
        }
        return 0.0f;
    }
    
    public BlockPos getLaserBasePos() {
        final BlockPos pos = this.field_174879_c.func_177967_a(this.getFacing().func_176734_d(), 2);
        if (this.field_145850_b.func_175625_s(pos) != null && this.field_145850_b.func_175625_s(pos) instanceof LaserBaseTile) {
            return pos;
        }
        return null;
    }
    
    public List<TileEntitySpecialRenderer<TileEntity>> getRenderers() {
        final List<TileEntitySpecialRenderer<TileEntity>> render = super.getRenderers();
        render.add((TileEntitySpecialRenderer<TileEntity>)new LaserDrillSpecialRender());
        return render;
    }
}
