// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedTile;
import net.minecraft.util.math.BlockPos;
import java.util.UUID;

public class WardAuthenticatorThaumiumKey extends WardAuthenticatorKey
{
    protected UUID owner;
    protected String type;
    protected String typeName;
    protected BlockPos loc;
    
    public WardAuthenticatorThaumiumKey() {
        this.type = "";
        this.typeName = "";
        this.loc = new BlockPos(0, 0, 0);
    }
    
    public String getBoundType() {
        return this.type;
    }
    
    public void setBoundType(final String newType) {
        this.type = newType;
    }
    
    public String getBoundTypeName() {
        return this.typeName;
    }
    
    public void setBoundTypeName(final String newName) {
        this.typeName = newName;
    }
    
    public BlockPos getBoundPosition() {
        return this.loc;
    }
    
    public void setBoundPosition(final BlockPos position) {
        this.loc = position.func_185334_h();
    }
    
    @Override
    public boolean permitsUsage(final IWardedTile tile, final ItemStack stack, final EntityLivingBase user) {
        return super.permitsUsage(tile, stack, user) && tile.getUniqueTypeID().equals(this.type) && tile.getPosition().equals((Object)this.loc);
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
        super.deserializeNBT(nbt);
        this.type = nbt.func_74779_i("type");
        this.typeName = nbt.func_74779_i("typeName");
        final int[] coords = nbt.func_74759_k("pos");
        if (coords.length == 3) {
            this.loc = new BlockPos(coords[0], coords[1], coords[2]);
        }
    }
    
    @Override
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = super.serializeNBT();
        tag.func_74778_a("type", this.type);
        tag.func_74778_a("typeName", this.typeName);
        tag.func_74783_a("pos", new int[] { this.loc.func_177958_n(), this.loc.func_177956_o(), this.loc.func_177952_p() });
        return tag;
    }
}
