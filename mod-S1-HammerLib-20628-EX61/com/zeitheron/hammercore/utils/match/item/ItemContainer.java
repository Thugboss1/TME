// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.match.item;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import com.google.common.base.Predicate;

public class ItemContainer implements Predicate<ItemStack>
{
    private final String item;
    private final int count;
    private final int damage;
    private final String nbt;
    private final String oredictNames;
    private final String mod;
    private final byte type;
    ItemMatchParams defParams;
    
    public static ItemContainer create(final ItemStack stack) {
        return new ItemContainer(stack);
    }
    
    public static ItemContainer create(final String od) {
        return new ItemContainer(od);
    }
    
    private ItemContainer(final ItemStack stack) {
        this.defParams = new ItemMatchParams().setUseOredict(true);
        this.item = stack.func_77973_b().getRegistryName().toString();
        this.count = stack.func_190916_E();
        this.nbt = stack.func_77978_p() + "";
        final int[] oredicts = OreDictionary.getOreIDs(stack);
        String ods = "";
        for (final int i : oredicts) {
            ods = ods + OreDictionary.getOreName(i) + ";";
        }
        if (ods.endsWith(";")) {
            ods = ods.substring(0, ods.length() - 1);
        }
        this.oredictNames = ods;
        this.mod = stack.func_77973_b().getRegistryName().func_110624_b();
        this.damage = stack.func_77952_i();
        this.type = 0;
    }
    
    private ItemContainer(final String oredict) {
        this.defParams = new ItemMatchParams().setUseOredict(true);
        this.oredictNames = oredict;
        this.item = null;
        this.count = 0;
        this.damage = -1;
        this.nbt = null;
        this.mod = null;
        this.type = 1;
    }
    
    public int getCount() {
        return this.count;
    }
    
    public int getDamage() {
        return (this.damage == -1) ? 32767 : this.damage;
    }
    
    public Object getItem() {
        return (this.item != null) ? Item.field_150901_e.func_82594_a((Object)new ResourceLocation(this.item)) : this.oredictNames.split(";");
    }
    
    public boolean matches(final ItemContainer other, final ItemMatchParams params) {
        final boolean modOK = !params.useMod || (this.mod != null && other.mod != null && other.mod.equals(this.mod));
        final boolean nbtOK = !params.useNBT || (this.nbt != null && other.nbt != null && other.nbt.equals(this.nbt));
        final boolean dmgOK = !params.useDamage || this.damage == other.damage || this.damage == -1 || other.damage == -1 || this.damage == 32767 || other.damage == 32767;
        final boolean itmOK = itemsMatch(this.item, other.item);
        final boolean ctnOK = !params.useCount || this.count == other.count;
        final boolean ordOK = params.useOredict && oredictMatches(this.oredictNames, other.oredictNames);
        return ordOK || (modOK && nbtOK && dmgOK && itmOK && ctnOK);
    }
    
    public boolean matches(final ItemStack stack, final ItemMatchParams params) {
        return this.matches(new ItemContainer(stack), params);
    }
    
    private static boolean itemsMatch(final String a, final String b) {
        return a == b || (a != null && b != null && a.equals(b));
    }
    
    private static boolean oredictMatches(final String a, final String b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        for (final String as : a.split(";")) {
            if (b.contains(as)) {
                return true;
            }
        }
        return false;
    }
    
    public byte getType() {
        return this.type;
    }
    
    public boolean apply(final ItemStack input) {
        return this.matches(input, this.defParams);
    }
}
