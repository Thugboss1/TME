// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.tile;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;

public class TileStasisPlate extends TileInventory
{
    private boolean inStasis;
    
    public TileStasisPlate() {
        super(1, "stasisPlate");
        this.inStasis = false;
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        this.inStasis = tag.func_74767_n("inStasis");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        tag.func_74757_a("inStasis", this.inStasis);
        return tag;
    }
    
    @Override
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean getStasis() {
        return this.inStasis;
    }
    
    public void setStasis(final boolean inStasis) {
        this.inStasis = inStasis;
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (this.getStasis()) {
            return null;
        }
        return super.getCapability(capability, facing);
    }
}
