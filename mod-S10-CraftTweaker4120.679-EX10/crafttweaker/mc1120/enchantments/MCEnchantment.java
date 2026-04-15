// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.enchantments;

import java.util.Objects;
import crafttweaker.mc1120.item.MCItemStack;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import crafttweaker.api.data.DataList;
import java.util.Collections;
import crafttweaker.api.data.DataMap;
import crafttweaker.api.data.DataShort;
import java.util.HashMap;
import crafttweaker.api.data.IData;
import java.util.Map;
import crafttweaker.api.enchantments.IEnchantmentDefinition;
import net.minecraft.enchantment.Enchantment;
import crafttweaker.api.enchantments.IEnchantment;

public class MCEnchantment implements IEnchantment
{
    private final Enchantment definition;
    private int level;
    
    public MCEnchantment(final int id, final int lvl) {
        this(Enchantment.func_185262_c(id), lvl);
    }
    
    public MCEnchantment(final Enchantment enchantment, final int level) {
        this.definition = enchantment;
        this.level = level;
    }
    
    @Override
    public IEnchantmentDefinition getDefinition() {
        return new MCEnchantmentDefinition(this.definition);
    }
    
    @Override
    public Map<String, IData> makeTagInternal() {
        final Map<String, IData> map = new HashMap<String, IData>();
        map.put("id", new DataShort((short)this.getDefinition().getID()));
        map.put("lvl", new DataShort((short)this.level));
        return map;
    }
    
    @Override
    public IData makeTag() {
        return new DataMap((Map<String, IData>)Collections.singletonMap("ench", new DataList((List<IData>)Collections.singletonList(new DataMap(this.makeTagInternal(), false)), false)), false);
    }
    
    @Override
    public IData makeBookTag() {
        return new DataMap((Map<String, IData>)Collections.singletonMap("StoredEnchantments", new DataList((List<IData>)Collections.singletonList(new DataMap(this.makeTagInternal(), false)), false)), false);
    }
    
    @Override
    public IItemStack makeBook() {
        final NBTTagCompound result = new NBTTagCompound();
        result.func_74782_a("StoredEnchantments", (NBTBase)new NBTTagList());
        result.func_150295_c("StoredEnchantments", 10).func_74742_a((NBTBase)this.makeNBTInternal());
        final ItemStack book = new ItemStack(Items.field_151134_bR);
        book.func_77982_d(result);
        return new MCItemStack(book);
    }
    
    @Override
    public NBTTagCompound makeNBTInternal() {
        final NBTTagCompound enchant = new NBTTagCompound();
        enchant.func_74777_a("id", (short)this.getDefinition().getID());
        enchant.func_74777_a("lvl", (short)this.level);
        return enchant;
    }
    
    @Override
    public int getLevel() {
        return this.level;
    }
    
    @Override
    public void setLevel(final int level) {
        this.level = level;
    }
    
    @Override
    public String displayName() {
        return this.definition.func_77316_c(this.level);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCEnchantment that = (MCEnchantment)o;
        return this.level == that.level && Objects.equals(this.definition, that.definition);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.definition, this.level);
    }
}
