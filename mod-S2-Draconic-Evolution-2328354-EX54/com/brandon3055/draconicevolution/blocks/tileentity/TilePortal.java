// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.brandonscore.utils.FacingUtils;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.Portal;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.Vec3I;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TilePortal extends TileBCBase
{
    private final ManagedVec3I masterPos;
    public boolean frameMoving;
    public boolean disabled;
    public long updateTime;
    
    public TilePortal() {
        this.masterPos = (ManagedVec3I)this.register("masterPos", (IManagedData)new ManagedVec3I(new Vec3I(0, -9999, 0))).saveToTile().syncViaTile().finish();
        this.frameMoving = false;
        this.disabled = false;
        this.updateTime = 0L;
    }
    
    public void propRenderUpdate(final long triggerTime, final boolean reignite) {
    }
    
    public void validatePortal() {
        if (this.masterPos.vec.y == -9999 || this.frameMoving) {
            return;
        }
        final TileEntity tile = this.field_145850_b.func_175625_s(this.getMasterPos());
        if (tile instanceof TileDislocatorReceptacle) {
            if (((TileDislocatorReceptacle)tile).igniting) {
                return;
            }
            if (!((TileDislocatorReceptacle)tile).ACTIVE.value) {
                this.field_145850_b.func_175698_g(this.field_174879_c);
                return;
            }
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            for (final EnumFacing facing : FacingUtils.getFacingsAroundAxis((EnumFacing.Axis)state.func_177229_b((IProperty)Portal.AXIS))) {
                final IBlockState checkPos = this.field_145850_b.func_180495_p(this.field_174879_c.func_177972_a(facing));
                if (checkPos.func_177230_c() != DEFeatures.portal && checkPos.func_177230_c() != DEFeatures.infusedObsidian && checkPos.func_177230_c() != DEFeatures.dislocatorReceptacle) {
                    ((TileDislocatorReceptacle)tile).deactivate();
                    this.field_145850_b.func_175698_g(this.field_174879_c);
                }
            }
            this.dataManager.detectAndSendChanges();
        }
        else {
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
    }
    
    public void setMasterPos(final BlockPos masterPos) {
        this.masterPos.vec.set(this.field_174879_c.func_177973_b((Vec3i)masterPos));
    }
    
    protected BlockPos getMasterPos() {
        return this.field_174879_c.func_177973_b((Vec3i)this.masterPos.vec.getPos());
    }
    
    public TileDislocatorReceptacle getMaster() {
        final TileEntity tile = this.field_145850_b.func_175625_s(this.getMasterPos());
        return (tile instanceof TileDislocatorReceptacle) ? tile : null;
    }
}
