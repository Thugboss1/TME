// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks.tiles;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.tileentity.TileEntity;

public class TileNpcEntity extends TileEntity
{
    public Map<String, Object> tempData;
    
    public TileNpcEntity() {
        this.tempData = new HashMap<String, Object>();
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        final NBTTagCompound extraData = compound.func_74775_l("ExtraData");
        if (extraData.func_186856_d() > 0) {
            this.getTileData().func_74782_a("CustomNPCsData", (NBTBase)extraData);
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        return super.func_189515_b(compound);
    }
}
