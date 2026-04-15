// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.iface.ISigil;

public class AlchemyArrayEffectSigil extends AlchemyArrayEffect
{
    private final ISigil sigil;
    
    public AlchemyArrayEffectSigil(final String key, final ISigil sigil) {
        super(key);
        this.sigil = sigil;
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        if (this.sigil.hasArrayEffect()) {
            this.sigil.performArrayEffect(tile.func_145831_w(), tile.func_174877_v());
        }
        return false;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectSigil(this.key, this.sigil);
    }
}
