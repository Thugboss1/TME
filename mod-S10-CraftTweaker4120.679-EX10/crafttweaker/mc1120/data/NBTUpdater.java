// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.data;

import java.util.Iterator;
import crafttweaker.api.data.IDataConverter;
import net.minecraft.nbt.NBTBase;
import crafttweaker.api.data.IData;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;

public class NBTUpdater extends NBTConverter
{
    private final NBTTagCompound nbt;
    
    public NBTUpdater(final NBTTagCompound compound) {
        this.nbt = compound;
    }
    
    @Override
    public NBTBase fromMap(final Map<String, IData> map) {
        for (final Map.Entry<String, IData> entry : map.entrySet()) {
            if (this.nbt.func_74764_b((String)entry.getKey())) {
                if (entry.getValue() == null) {
                    this.nbt.func_82580_o((String)entry.getKey());
                }
                else if (this.nbt.func_74781_a((String)entry.getKey()).func_74732_a() == 10) {
                    this.nbt.func_74782_a((String)entry.getKey(), (NBTBase)entry.getValue().convert((IDataConverter<NBTBase>)new NBTUpdater(this.nbt.func_74775_l((String)entry.getKey()))));
                }
                else {
                    this.nbt.func_74782_a((String)entry.getKey(), NBTConverter.from(entry.getValue()));
                }
            }
            else {
                if (entry.getValue() == null) {
                    continue;
                }
                this.nbt.func_74782_a((String)entry.getKey(), NBTConverter.from(entry.getValue()));
            }
        }
        return (NBTBase)this.nbt;
    }
}
