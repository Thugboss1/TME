// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import mekanism.common.util.ItemRegistryUtils;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.material.Material;
import mekanism.common.util.StackUtils;
import java.util.Iterator;
import java.util.List;
import mekanism.common.OreDictCache;
import net.minecraft.item.ItemStack;

public abstract class Finder
{
    public abstract boolean modifies(final ItemStack p0);
    
    public static class FirstFinder extends Finder
    {
        @Override
        public boolean modifies(final ItemStack stack) {
            return true;
        }
    }
    
    public static class OreDictFinder extends Finder
    {
        public String oreDictName;
        
        public OreDictFinder(final String name) {
            this.oreDictName = name;
        }
        
        @Override
        public boolean modifies(final ItemStack stack) {
            final List<String> oreKeys = OreDictCache.getOreDictName(stack);
            if (oreKeys.isEmpty()) {
                return false;
            }
            for (final String oreKey : oreKeys) {
                if (this.oreDictName.equals(oreKey) || this.oreDictName.equals("*")) {
                    return true;
                }
                if (this.oreDictName.endsWith("*") && !this.oreDictName.startsWith("*")) {
                    if (oreKey.startsWith(this.oreDictName.substring(0, this.oreDictName.length() - 1))) {
                        return true;
                    }
                    continue;
                }
                else if (this.oreDictName.startsWith("*") && !this.oreDictName.endsWith("*")) {
                    if (oreKey.endsWith(this.oreDictName.substring(1))) {
                        return true;
                    }
                    continue;
                }
                else {
                    if (this.oreDictName.startsWith("*") && this.oreDictName.endsWith("*") && oreKey.contains(this.oreDictName.substring(1, this.oreDictName.length() - 1))) {
                        return true;
                    }
                    continue;
                }
            }
            return false;
        }
    }
    
    public static class ItemStackFinder extends Finder
    {
        public ItemStack itemType;
        
        public ItemStackFinder(final ItemStack type) {
            this.itemType = type;
        }
        
        @Override
        public boolean modifies(final ItemStack stack) {
            return this.itemType.func_77981_g() ? StackUtils.equalsWildcard(this.itemType, stack) : (this.itemType.func_77973_b() == stack.func_77973_b());
        }
    }
    
    public static class MaterialFinder extends Finder
    {
        public Material materialType;
        
        public MaterialFinder(final Material type) {
            this.materialType = type;
        }
        
        @Override
        public boolean modifies(final ItemStack stack) {
            return !stack.func_190926_b() && stack.func_77973_b() instanceof ItemBlock && Block.func_149634_a(stack.func_77973_b()).func_176203_a(stack.func_77952_i()).func_185904_a() == this.materialType;
        }
    }
    
    public static class ModIDFinder extends Finder
    {
        public String modID;
        
        public ModIDFinder(final String mod) {
            this.modID = mod;
        }
        
        @Override
        public boolean modifies(final ItemStack stack) {
            if (stack.func_190926_b()) {
                return false;
            }
            final String id = ItemRegistryUtils.getMod(stack);
            if (this.modID.equals(id) || this.modID.equals("*")) {
                return true;
            }
            if (this.modID.endsWith("*") && !this.modID.startsWith("*")) {
                return id.startsWith(this.modID.substring(0, this.modID.length() - 1));
            }
            if (this.modID.startsWith("*") && !this.modID.endsWith("*")) {
                return id.endsWith(this.modID.substring(1));
            }
            return this.modID.startsWith("*") && this.modID.endsWith("*") && id.contains(this.modID.substring(1, this.modID.length() - 1));
        }
    }
}
