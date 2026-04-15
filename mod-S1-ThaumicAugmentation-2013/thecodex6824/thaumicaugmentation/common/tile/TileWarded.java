// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.api.ward.tile.CapabilityWardedTile;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import thaumcraft.api.casters.ICaster;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.ward.tile.WardedTile;
import thaumcraft.api.casters.IInteractWithCaster;
import net.minecraft.tileentity.TileEntity;

public abstract class TileWarded extends TileEntity implements IInteractWithCaster
{
    protected WardedTile ward;
    
    public TileWarded() {
        this.ward = new WardedTile(this);
    }
    
    public boolean onCasterRightClick(final World world, final ItemStack stack, final EntityPlayer player, final BlockPos pos, final EnumFacing facing, final EnumHand hand) {
        if (world.field_72995_K) {
            return true;
        }
        if (this.ward.hasPermission((EntityLivingBase)player)) {
            if (stack.func_77973_b() instanceof ICaster && player.func_70093_af()) {
                world.func_175655_b(pos, !player.func_184812_l_());
            }
            return true;
        }
        return false;
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityWardedTile.WARDED_TILE || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityWardedTile.WARDED_TILE) {
            return (T)CapabilityWardedTile.WARDED_TILE.cast((Object)this.ward);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_186854_a("owner", this.ward.getOwner());
        return super.func_189515_b(compound);
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        if (compound.func_150297_b("owner", 8)) {
            this.ward.setOwner(UUID.fromString(compound.func_74779_i("owner")));
        }
        else {
            this.ward.setOwner(compound.func_186857_a("owner"));
        }
        super.func_145839_a(compound);
    }
}
