// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.chameleon.resources.IItemMeshMapper;

public class ItemUpgradeRedstone extends ItemUpgrade implements IItemMeshMapper
{
    public ItemUpgradeRedstone(final String registryName, final String unlocalizedName) {
        super(registryName, unlocalizedName);
        this.func_77627_a(true);
    }
    
    public String func_77667_c(@Nonnull final ItemStack itemStack) {
        return super.func_77658_a() + "." + EnumUpgradeRedstone.byMetadata(itemStack.func_77960_j()).getUnlocalizedName();
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(creativeTabs)) {
            for (final EnumUpgradeRedstone upgrade : EnumUpgradeRedstone.values()) {
                list.add((Object)new ItemStack((Item)this, 1, upgrade.getMetadata()));
            }
        }
    }
    
    public List<Pair<ItemStack, ModelResourceLocation>> getMeshMappings() {
        final List<Pair<ItemStack, ModelResourceLocation>> mappings = new ArrayList<Pair<ItemStack, ModelResourceLocation>>();
        for (final EnumUpgradeRedstone type : EnumUpgradeRedstone.values()) {
            final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName().toString() + '_' + type.func_176610_l(), "inventory");
            mappings.add((Pair<ItemStack, ModelResourceLocation>)Pair.of((Object)new ItemStack((Item)this, 1, type.getMetadata()), (Object)location));
        }
        return mappings;
    }
}
