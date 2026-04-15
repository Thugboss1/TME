// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import java.util.Iterator;
import noppes.npcs.util.NBTJsonUtil;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTBase;
import noppes.npcs.api.CustomNPCsException;
import net.minecraft.nbt.NBTTagList;
import noppes.npcs.api.NpcAPI;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.INbt;

public class NBTWrapper implements INbt
{
    private NBTTagCompound compound;
    
    public NBTWrapper(final NBTTagCompound compound) {
        this.compound = compound;
    }
    
    @Override
    public void remove(final String key) {
        this.compound.func_82580_o(key);
    }
    
    @Override
    public boolean has(final String key) {
        return this.compound.func_74764_b(key);
    }
    
    @Override
    public boolean getBoolean(final String key) {
        return this.compound.func_74767_n(key);
    }
    
    @Override
    public void setBoolean(final String key, final boolean value) {
        this.compound.func_74757_a(key, value);
    }
    
    @Override
    public short getShort(final String key) {
        return this.compound.func_74765_d(key);
    }
    
    @Override
    public void setShort(final String key, final short value) {
        this.compound.func_74777_a(key, value);
    }
    
    @Override
    public int getInteger(final String key) {
        return this.compound.func_74762_e(key);
    }
    
    @Override
    public void setInteger(final String key, final int value) {
        this.compound.func_74768_a(key, value);
    }
    
    @Override
    public byte getByte(final String key) {
        return this.compound.func_74771_c(key);
    }
    
    @Override
    public void setByte(final String key, final byte value) {
        this.compound.func_74774_a(key, value);
    }
    
    @Override
    public long getLong(final String key) {
        return this.compound.func_74763_f(key);
    }
    
    @Override
    public void setLong(final String key, final long value) {
        this.compound.func_74772_a(key, value);
    }
    
    @Override
    public double getDouble(final String key) {
        return this.compound.func_74769_h(key);
    }
    
    @Override
    public void setDouble(final String key, final double value) {
        this.compound.func_74780_a(key, value);
    }
    
    @Override
    public float getFloat(final String key) {
        return this.compound.func_74760_g(key);
    }
    
    @Override
    public void setFloat(final String key, final float value) {
        this.compound.func_74776_a(key, value);
    }
    
    @Override
    public String getString(final String key) {
        return this.compound.func_74779_i(key);
    }
    
    @Override
    public void setString(final String key, final String value) {
        this.compound.func_74778_a(key, value);
    }
    
    @Override
    public byte[] getByteArray(final String key) {
        return this.compound.func_74770_j(key);
    }
    
    @Override
    public void setByteArray(final String key, final byte[] value) {
        this.compound.func_74773_a(key, value);
    }
    
    @Override
    public int[] getIntegerArray(final String key) {
        return this.compound.func_74759_k(key);
    }
    
    @Override
    public void setIntegerArray(final String key, final int[] value) {
        this.compound.func_74783_a(key, value);
    }
    
    @Override
    public Object[] getList(final String key, final int type) {
        final NBTTagList list = this.compound.func_150295_c(key, type);
        final Object[] nbts = new Object[list.func_74745_c()];
        for (int i = 0; i < list.func_74745_c(); ++i) {
            if (list.func_150303_d() == 10) {
                nbts[i] = NpcAPI.Instance().getINbt(list.func_150305_b(i));
            }
            else if (list.func_150303_d() == 8) {
                nbts[i] = list.func_150307_f(i);
            }
            else if (list.func_150303_d() == 6) {
                nbts[i] = list.func_150309_d(i);
            }
            else if (list.func_150303_d() == 5) {
                nbts[i] = list.func_150308_e(i);
            }
            else if (list.func_150303_d() == 3) {
                nbts[i] = list.func_186858_c(i);
            }
            else if (list.func_150303_d() == 11) {
                nbts[i] = list.func_150306_c(i);
            }
        }
        return nbts;
    }
    
    @Override
    public int getListType(final String key) {
        final NBTBase b = this.compound.func_74781_a(key);
        if (b == null) {
            return 0;
        }
        if (b.func_74732_a() != 9) {
            throw new CustomNPCsException("NBT tag " + key + " isn't a list", new Object[0]);
        }
        return ((NBTTagList)b).func_150303_d();
    }
    
    @Override
    public void setList(final String key, final Object[] value) {
        final NBTTagList list = new NBTTagList();
        for (final Object nbt : value) {
            if (nbt instanceof INbt) {
                list.func_74742_a((NBTBase)((INbt)nbt).getMCNBT());
            }
            else if (nbt instanceof String) {
                list.func_74742_a((NBTBase)new NBTTagString((String)nbt));
            }
            else if (nbt instanceof Double) {
                list.func_74742_a((NBTBase)new NBTTagDouble((double)nbt));
            }
            else if (nbt instanceof Float) {
                list.func_74742_a((NBTBase)new NBTTagFloat((float)nbt));
            }
            else if (nbt instanceof Integer) {
                list.func_74742_a((NBTBase)new NBTTagInt((int)nbt));
            }
            else if (nbt instanceof int[]) {
                list.func_74742_a((NBTBase)new NBTTagIntArray((int[])nbt));
            }
        }
        this.compound.func_74782_a(key, (NBTBase)list);
    }
    
    @Override
    public INbt getCompound(final String key) {
        return NpcAPI.Instance().getINbt(this.compound.func_74775_l(key));
    }
    
    @Override
    public void setCompound(final String key, final INbt value) {
        if (value == null) {
            throw new CustomNPCsException("Value cant be null", new Object[0]);
        }
        this.compound.func_74782_a(key, (NBTBase)value.getMCNBT());
    }
    
    @Override
    public String[] getKeys() {
        return this.compound.func_150296_c().toArray(new String[this.compound.func_150296_c().size()]);
    }
    
    @Override
    public int getType(final String key) {
        return this.compound.func_150299_b(key);
    }
    
    @Override
    public NBTTagCompound getMCNBT() {
        return this.compound;
    }
    
    @Override
    public String toJsonString() {
        return NBTJsonUtil.Convert(this.compound);
    }
    
    @Override
    public boolean isEqual(final INbt nbt) {
        return nbt != null && this.compound.equals((Object)nbt.getMCNBT());
    }
    
    @Override
    public void clear() {
        for (final String name : this.compound.func_150296_c()) {
            this.compound.func_82580_o(name);
        }
    }
    
    @Override
    public void merge(final INbt nbt) {
        this.compound.func_179237_a(nbt.getMCNBT());
    }
}
