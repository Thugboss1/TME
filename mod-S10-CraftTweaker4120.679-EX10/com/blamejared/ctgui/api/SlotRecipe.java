// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.api;

import crafttweaker.api.data.IData;
import net.minecraft.nbt.NBTBase;
import crafttweaker.mc1120.data.NBTConverter;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.HashMap;
import net.minecraft.inventory.IInventory;
import java.util.Map;
import net.minecraft.inventory.Slot;

public class SlotRecipe extends Slot
{
    private Map<String, Boolean> propertyMap;
    private Map<String, Integer> properties;
    
    public SlotRecipe(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
        this.propertyMap = new HashMap<String, Boolean>();
        this.properties = new HashMap<String, Integer>();
    }
    
    public ItemStack func_190901_a(final EntityPlayer playerIn, final ItemStack stack) {
        this.propertyMap.clear();
        this.properties.clear();
        return super.func_190901_a(playerIn, stack);
    }
    
    public int func_75219_a() {
        return 1;
    }
    
    public boolean func_75214_a(@Nullable final ItemStack stack) {
        return true;
    }
    
    public String getItemString() {
        final boolean matchAny = this.getPropertyFromMap("matchNotEmpty");
        final boolean metaWildcard = this.getPropertyFromMap("anyMetadata");
        boolean oreDict = this.getPropertyFromMap("oreDictionary");
        if (this.func_75211_c().func_190926_b()) {
            return "null";
        }
        String stackName = ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)this.func_75211_c().func_77973_b())).toString();
        final StringBuilder builder = new StringBuilder("<");
        if (oreDict) {
            final int[] ids = OreDictionary.getOreIDs(this.func_75211_c());
            if (ids.length != 0) {
                stackName = "ore:" + OreDictionary.getOreName(ids[0]);
            }
            else {
                oreDict = false;
            }
        }
        if (matchAny) {
            stackName = "*";
        }
        builder.append(stackName);
        if (!oreDict && !matchAny && (metaWildcard || this.func_75211_c().func_77952_i() != 0)) {
            builder.append(':').append((metaWildcard || this.func_75211_c().func_77952_i() == 32767) ? "*" : Integer.valueOf(this.func_75211_c().func_77952_i()));
        }
        builder.append('>');
        if (this.getPropertyFromMap("anyDamage")) {
            builder.append(".anyDamage()");
        }
        if (this.getPropertyFromMap("onlyDamage")) {
            builder.append(".onlyDamaged()");
        }
        if (this.getPropertyFromMap("gted")) {
            builder.append(".onlyDamageAtLeast(").append(this.getProperty("gted")).append(')');
        }
        if (this.getPropertyFromMap("ltd")) {
            builder.append(".onlyDamageAtMost(").append(this.getProperty("ltd")).append(')');
        }
        if (this.getPropertyFromMap("betweenDamage")) {
            builder.append(".onlyDamageBetween(").append(this.getProperty("betweenDamageX")).append(", ").append(this.getProperty("betweenDamageY")).append(')');
        }
        if (this.getPropertyFromMap("noreturn")) {
            builder.append(".noReturn()");
        }
        if (this.getPropertyFromMap("nbt")) {
            final IData data = NBTConverter.from((NBTBase)this.func_75211_c().func_77978_p(), false);
            if (data != null) {
                builder.append(String.format(".withTag(%s)", data.toString()));
                if (!(this instanceof SlotRecipeOutput)) {
                    builder.append(String.format(".onlyWithTag(%s)", data.toString()));
                }
            }
        }
        if (this.func_75211_c().func_190916_E() > 1) {
            builder.append(" * ").append(this.func_75211_c().func_190916_E());
        }
        return builder.toString();
    }
    
    boolean getPropertyFromMap(final String key) {
        return this.propertyMap.containsKey(key) && this.propertyMap.get(key);
    }
    
    int getProperty(final String key) {
        if (this.properties.containsKey(key)) {
            return this.properties.get(key);
        }
        return 0;
    }
    
    public Map<String, Boolean> getPropertyMap() {
        return this.propertyMap;
    }
    
    public Map<String, Integer> getProperties() {
        return this.properties;
    }
}
