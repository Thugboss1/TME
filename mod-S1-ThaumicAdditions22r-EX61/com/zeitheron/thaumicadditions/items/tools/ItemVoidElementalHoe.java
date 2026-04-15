// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.tools;

import net.minecraftforge.common.util.EnumHelper;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import thaumcraft.common.config.ConfigItems;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.zeitheron.thaumicadditions.TAReconstructed;
import net.minecraft.item.Item;
import thaumcraft.common.items.tools.ItemElementalHoe;

public class ItemVoidElementalHoe extends ItemElementalHoe
{
    public static final Item.ToolMaterial TOOLMAT_VOID_ELEMENTAL;
    
    public ItemVoidElementalHoe() {
        super(ItemVoidElementalHoe.TOOLMAT_VOID_ELEMENTAL);
        TAReconstructed.resetRegistryName((IForgeRegistryEntry.Impl<?>)this);
        ConfigItems.ITEM_VARIANT_HOLDERS.remove(this);
        this.func_77655_b("void_elemental_hoe");
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (!worldIn.field_72995_K && stack.func_77952_i() > 0 && entityIn.field_70173_aa % 10 == 0 && worldIn.field_73012_v.nextBoolean()) {
            final float cd = AuraHelper.drainVis(worldIn, entityIn.func_180425_c(), 0.1f, true);
            if (cd >= 0.1f) {
                AuraHelper.drainVis(worldIn, entityIn.func_180425_c(), 0.1f, false);
                stack.func_77964_b(stack.func_77952_i() - 1);
            }
        }
    }
    
    public boolean func_82789_a(final ItemStack stack1, final ItemStack stack2) {
        return stack2.func_77969_a(new ItemStack(ItemsTC.ingots, 1, 1));
    }
    
    static {
        TOOLMAT_VOID_ELEMENTAL = EnumHelper.addToolMaterial("TAR_VOID_ELEMENTAL", 3, 1500, 9.0f, 3.0f, 18).setRepairItem(new ItemStack(ItemsTC.ingots, 1, 1));
    }
}
