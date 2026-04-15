// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability;

import net.minecraft.nbt.NBTBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedTile;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import thecodex6824.thaumicaugmentation.api.item.IWardAuthenticator;

public class WardAuthenticatorKey implements IWardAuthenticator, INBTSerializable<NBTTagCompound>
{
    protected static final UUID DEFAULT_UUID;
    protected UUID owner;
    protected String name;
    
    public WardAuthenticatorKey() {
        this.owner = WardAuthenticatorKey.DEFAULT_UUID;
        this.name = "";
    }
    
    public void setOwner(final UUID newOwner) {
        this.owner = newOwner;
    }
    
    public UUID getOwner() {
        return this.owner;
    }
    
    public boolean hasOwner() {
        return !this.owner.equals(WardAuthenticatorKey.DEFAULT_UUID);
    }
    
    public void setOwnerName(final String newName) {
        this.name = newName;
    }
    
    public String getOwnerName() {
        return this.name;
    }
    
    public void reset() {
        this.owner = WardAuthenticatorKey.DEFAULT_UUID;
        this.name = "";
    }
    
    @Override
    public boolean permitsUsage(final IWardedTile tile, final ItemStack stack, final EntityLivingBase user) {
        return tile.getOwner().equals(this.owner);
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.owner = nbt.func_186857_a("owner");
        this.name = nbt.func_74779_i("name");
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_186854_a("owner", this.owner);
        tag.func_74778_a("name", this.name);
        return tag;
    }
    
    static {
        DEFAULT_UUID = new UUID(0L, 0L);
    }
}
