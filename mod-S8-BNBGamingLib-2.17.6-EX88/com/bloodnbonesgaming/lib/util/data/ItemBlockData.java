// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.data;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.nbt.NBTException;
import com.bloodnbonesgaming.lib.util.JsonToNBTExtended;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Optional;
import java.util.Iterator;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import com.google.common.collect.Maps;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonElement;
import java.util.Map;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.block.Block;
import java.util.ArrayList;
import net.minecraft.advancements.critereon.NBTPredicate;
import net.minecraft.potion.PotionType;
import net.minecraft.advancements.critereon.EnchantmentPredicate;
import java.util.List;
import net.minecraft.advancements.critereon.MinMaxBounds;

public class ItemBlockData
{
    private String location;
    private String stateJson;
    private MinMaxBounds meta;
    public MinMaxBounds count;
    private MinMaxBounds durability;
    private final List<EnchantmentPredicate> enchantmentData;
    private PotionType potionType;
    private NBTPredicate nbt;
    private String oreDict;
    private NBTPredicate tile;
    
    public ItemBlockData() {
        this.meta = MinMaxBounds.field_192516_a;
        this.count = MinMaxBounds.field_192516_a;
        this.durability = MinMaxBounds.field_192516_a;
        this.enchantmentData = new ArrayList<EnchantmentPredicate>();
        this.nbt = NBTPredicate.field_193479_a;
        this.tile = NBTPredicate.field_193479_a;
    }
    
    public BlockPredicate buildBlockPredicate() throws Exception {
        Block block = null;
        Map<IProperty<?>, Object> map = null;
        if (this.location != null) {
            block = Block.func_149684_b(this.location);
            if (block == null) {
                throw new Exception(this.location + " is not a valid block resource location.");
            }
            if (this.stateJson != null) {
                final JsonParser parser = new JsonParser();
                final JsonObject jsonObj = (JsonObject)parser.parse(this.stateJson);
                final BlockStateContainer blockstatecontainer = block.func_176194_O();
                for (final Map.Entry<String, JsonElement> entry : jsonObj.entrySet()) {
                    final IProperty<?> iproperty = (IProperty<?>)blockstatecontainer.func_185920_a((String)entry.getKey());
                    if (iproperty == null) {
                        throw new Exception("Unknown block state property '" + entry.getKey() + "'");
                    }
                    final String s = JsonUtils.func_151206_a((JsonElement)entry.getValue(), (String)entry.getKey());
                    final Optional<?> optional = (Optional<?>)iproperty.func_185929_b(s);
                    if (!optional.isPresent()) {
                        throw new Exception("Invalid block state value '" + s + "' for property '" + entry.getKey() + "'");
                    }
                    if (map == null) {
                        map = Maps.newHashMap();
                    }
                    map.put(iproperty, optional.get());
                }
            }
        }
        return new BlockPredicate(block, this.meta, map, this.oreDict, this.tile);
    }
    
    public IBlockState buildBlockState() throws Exception {
        Block block = null;
        IBlockState state = null;
        if (this.location != null) {
            block = Block.func_149684_b(this.location);
            if (block == null) {
                throw new Exception(this.location + " is not a valid block resource location.");
            }
            state = ((this.meta.field_192517_b != null) ? block.func_176203_a(this.meta.field_192517_b.intValue()) : block.func_176223_P());
            if (this.stateJson != null) {
                final JsonParser parser = new JsonParser();
                final JsonObject jsonObj = (JsonObject)parser.parse(this.stateJson);
                final BlockStateContainer blockstatecontainer = block.func_176194_O();
                for (final Map.Entry<String, JsonElement> entry : jsonObj.entrySet()) {
                    final IProperty<?> iproperty = (IProperty<?>)blockstatecontainer.func_185920_a((String)entry.getKey());
                    if (iproperty == null) {
                        throw new Exception("Unknown block state property '" + entry.getKey() + "'");
                    }
                    final String s = JsonUtils.func_151206_a((JsonElement)entry.getValue(), (String)entry.getKey());
                    final Optional<?> optional = (Optional<?>)iproperty.func_185929_b(s);
                    if (!optional.isPresent()) {
                        throw new Exception("Invalid block state value '" + s + "' for property '" + entry.getKey() + "'");
                    }
                    state = this.withProperty(state, iproperty, s);
                }
            }
        }
        if (state == null) {
            throw new Exception("State could not be parsed.");
        }
        return state;
    }
    
    private <T extends Comparable<T>> IBlockState withProperty(final IBlockState state, final IProperty<T> property, final String value) {
        return state.func_177226_a((IProperty)property, (Comparable)property.func_185929_b(value).get());
    }
    
    public ItemPredicate buildItemPredicate() throws Exception {
        Item item = null;
        if (this.location != null) {
            item = Item.func_111206_d(this.location);
            if (item == null) {
                throw new Exception(this.location + " is not a valid item resource location.");
            }
        }
        return new ExtendedItemPredicate(item, this.meta, this.count, this.durability, this.enchantmentData.toArray(new EnchantmentPredicate[0]), this.potionType, this.nbt, this.oreDict);
    }
    
    public ItemStack buildItemStack() throws Exception {
        ItemStack itemStack = null;
        Item item = null;
        if (this.location != null) {
            item = Item.func_111206_d(this.location);
            if (item == null) {
                throw new Exception(this.location + " is not a valid item resource location.");
            }
            itemStack = new ItemStack(item, (this.count.field_192517_b != null) ? this.count.field_192517_b.intValue() : 1, (this.meta.field_192517_b != null) ? this.meta.field_192517_b.intValue() : 0);
            if (this.nbt != NBTPredicate.field_193479_a) {
                itemStack.func_77982_d(this.nbt.field_193480_b);
            }
            for (final EnchantmentPredicate pred : this.enchantmentData) {
                if (pred.field_192467_b != null) {
                    this.addEnchantment(itemStack, pred.field_192467_b, (pred.field_192468_c.field_192517_b != null) ? pred.field_192468_c.field_192517_b.intValue() : 1);
                }
            }
        }
        return itemStack;
    }
    
    private void addEnchantment(final ItemStack item, final Enchantment ench, final int level) {
        if (item.func_77978_p() == null) {
            item.func_77982_d(new NBTTagCompound());
        }
        if (!item.func_77978_p().func_150297_b("ench", 9)) {
            item.func_77978_p().func_74782_a("ench", (NBTBase)new NBTTagList());
        }
        final NBTTagList nbttaglist = item.func_77978_p().func_150295_c("ench", 10);
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        nbttagcompound.func_74777_a("id", (short)Enchantment.func_185258_b(ench));
        nbttagcompound.func_74777_a("lvl", (short)level);
        nbttaglist.func_74742_a((NBTBase)nbttagcompound);
    }
    
    public void setTileNBT(final String json) throws NBTException {
        this.tile = new NBTPredicateExtended(JsonToNBTExtended.getTagFromJson(json));
    }
    
    public void setStateJson(final String json) {
        this.stateJson = json;
    }
    
    public void setLocation(final String location) {
        this.location = location;
    }
    
    public void setMeta(final MinMaxBounds meta) {
        this.meta = meta;
    }
    
    public void setCount(final MinMaxBounds count) {
        this.count = count;
    }
    
    public void setDurability(final MinMaxBounds durability) {
        this.durability = durability;
    }
    
    public void addEnchantment(final EnchantmentPredicate predicate) {
        this.enchantmentData.add(predicate);
    }
    
    public void setPotion(final String potion) throws Exception {
        final PotionType type = PotionType.func_185168_a(potion);
        if (type != null) {
            this.potionType = type;
            return;
        }
        throw new Exception(potion + " is not a valid potion type.");
    }
    
    public void setNBT(final String json) throws NBTException {
        this.nbt = new NBTPredicateExtended(JsonToNBTExtended.getTagFromJson(json));
    }
    
    public void setOre(final String ore) throws Exception {
        if (OreDictionary.doesOreNameExist(ore)) {
            this.oreDict = ore;
            return;
        }
        throw new Exception(ore + " is not a valid ore dictionary name.");
    }
    
    public ItemBlockData meta(final int meta) {
        this.setMeta(new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)));
        return this;
    }
    
    public ItemBlockData state(final String state) {
        this.setStateJson(state);
        return this;
    }
}
