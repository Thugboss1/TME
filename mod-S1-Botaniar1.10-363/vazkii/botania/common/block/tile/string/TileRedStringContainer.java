// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.string;

import net.minecraftforge.items.wrapper.EmptyHandler;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.CapabilityItemHandler;
import java.util.Arrays;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;

public class TileRedStringContainer extends TileRedString
{
    @Override
    public boolean acceptBlock(final BlockPos pos) {
        final TileEntity tile = this.field_145850_b.func_175625_s(pos);
        return tile != null && Arrays.stream(EnumFacing.field_82609_l).anyMatch(e -> tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, e));
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> cap, final EnumFacing side) {
        return cap == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)cap, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> cap, final EnumFacing side) {
        if (cap != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)super.getCapability((Capability)cap, side);
        }
        if (this.getTileAtBinding() != null && this.getTileAtBinding().hasCapability((Capability)cap, side)) {
            return (T)this.getTileAtBinding().getCapability((Capability)cap, side);
        }
        return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)EmptyHandler.INSTANCE);
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        final TileEntity tile = this.getTileAtBinding();
        if (tile != null) {
            tile.func_70296_d();
        }
    }
}
