// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.client.model.ParameterizedItemModel;
import io.github.phantamanta44.libnine.item.L9ItemSubs;

public class ItemMaterial extends L9ItemSubs implements ParameterizedItemModel.IParamaterized
{
    public ItemMaterial() {
        super("material", Type.values().length);
    }
    
    public void getModelMutations(final ItemStack stack, final ParameterizedItemModel.Mutation m) {
        m.mutate("type", Type.fromStack(stack).getMutation());
    }
    
    public enum Type
    {
        FLUIX_STEEL, 
        STEEL_PROCESS_DUST, 
        STEEL_PROCESS_INGOT, 
        COAL_DUST, 
        MACHINE_CORE, 
        SPACE_GEM, 
        PARALLEL_PROCESSOR, 
        SPEC_CORE, 
        SPEC_CORE_2, 
        SPEC_CORE_4, 
        SPEC_CORE_8, 
        SPEC_CORE_16, 
        SPEC_CORE_32, 
        SPEC_CORE_64, 
        SPEC_PROCESSOR;
        
        public static Type fromStack(final ItemStack stack) {
            return fromMeta(stack.func_77960_j());
        }
        
        public static Type fromMeta(final int meta) {
            return values()[meta];
        }
        
        public String getMutation() {
            return this.name().toLowerCase();
        }
        
        public ItemStack newStack(final int count) {
            return new ItemStack((Item)ThrEngItems.MATERIAL, count, this.ordinal());
        }
    }
}
