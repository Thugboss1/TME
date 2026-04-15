// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import net.minecraft.nbt.NBTBase;
import noppes.npcs.NBTTags;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import net.minecraft.util.WeightedRandom;

public class SpawnData extends WeightedRandom.Item
{
    public List<String> biomes;
    public int id;
    public String name;
    public NBTTagCompound compound1;
    public boolean liquid;
    public int type;
    
    public SpawnData() {
        super(10);
        this.biomes = new ArrayList<String>();
        this.id = -1;
        this.name = "";
        this.compound1 = new NBTTagCompound();
        this.liquid = false;
        this.type = 0;
    }
    
    public void readNBT(final NBTTagCompound compound) {
        this.id = compound.func_74762_e("SpawnId");
        this.name = compound.func_74779_i("SpawnName");
        this.field_76292_a = compound.func_74762_e("SpawnWeight");
        if (this.field_76292_a == 0) {
            this.field_76292_a = 1;
        }
        this.biomes = NBTTags.getStringList(compound.func_150295_c("SpawnBiomes", 10));
        this.compound1 = compound.func_74775_l("SpawnCompound1");
        this.type = compound.func_74762_e("SpawnType");
    }
    
    public NBTTagCompound writeNBT(final NBTTagCompound compound) {
        compound.func_74768_a("SpawnId", this.id);
        compound.func_74778_a("SpawnName", this.name);
        compound.func_74768_a("SpawnWeight", this.field_76292_a);
        compound.func_74782_a("SpawnBiomes", (NBTBase)NBTTags.nbtStringList(this.biomes));
        compound.func_74782_a("SpawnCompound1", (NBTBase)this.compound1);
        compound.func_74768_a("SpawnType", this.type);
        return compound;
    }
}
