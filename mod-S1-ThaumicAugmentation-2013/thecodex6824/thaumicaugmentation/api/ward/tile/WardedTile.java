// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.tile;

import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import thecodex6824.thaumicaugmentation.api.event.WardedTilePermissionEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityWardAuthenticator;
import thecodex6824.thaumicaugmentation.api.item.IWardAuthenticator;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.ward.WardHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import java.lang.ref.WeakReference;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class WardedTile implements IWardedTile, INBTSerializable<NBTTagCompound>
{
    protected static final UUID DEFAULT_UUID;
    protected UUID owner;
    protected WeakReference<TileEntity> tile;
    
    public WardedTile(final TileEntity t) {
        this.owner = WardedTile.DEFAULT_UUID;
        this.tile = new WeakReference<TileEntity>(t);
    }
    
    @Override
    public UUID getOwner() {
        return this.owner;
    }
    
    @Override
    public void setOwner(final UUID uuid) {
        this.owner = uuid;
    }
    
    @Override
    public String getUniqueTypeID() {
        return (this.tile.get() != null) ? TileEntity.func_190559_a((Class)this.tile.get().getClass()).toString() : "";
    }
    
    @Override
    public BlockPos getPosition() {
        return (this.tile.get() != null) ? this.tile.get().func_174877_v() : BlockPos.field_177992_a;
    }
    
    protected boolean checkPermission(final EntityLivingBase entity) {
        if (entity == null) {
            return false;
        }
        if (this.owner.equals(entity.func_110124_au())) {
            return true;
        }
        if (WardHelper.doesEntityHaveSpecialPermission(entity)) {
            return true;
        }
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            ItemStack stack = null;
            for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                stack = player.field_71071_by.func_70301_a(i);
                final IWardAuthenticator auth = (IWardAuthenticator)stack.getCapability((Capability)CapabilityWardAuthenticator.WARD_AUTHENTICATOR, (EnumFacing)null);
                if (auth != null && auth.permitsUsage(this, stack, entity)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean hasPermission(final EntityLivingBase player) {
        if (this.tile.get() != null) {
            final TileEntity t = this.tile.get();
            final WardedTilePermissionEvent event = new WardedTilePermissionEvent(t.func_145831_w(), t.func_174877_v(), t.func_145831_w().func_180495_p(t.func_174877_v()), player, this.checkPermission(player));
            MinecraftForge.EVENT_BUS.post((Event)event);
            if (!event.isCanceled()) {
                switch (event.getResult()) {
                    case ALLOW: {
                        return true;
                    }
                    case DENY: {
                        return false;
                    }
                    default: {
                        return event.isAllowed();
                    }
                }
            }
        }
        return false;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_186854_a("owner", this.owner);
        return tag;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        if (nbt.func_150297_b("owner", 8)) {
            this.owner = UUID.fromString(nbt.func_74779_i("owner"));
        }
        else {
            this.owner = nbt.func_186857_a("owner");
        }
    }
    
    static {
        DEFAULT_UUID = new UUID(0L, 0L);
    }
}
