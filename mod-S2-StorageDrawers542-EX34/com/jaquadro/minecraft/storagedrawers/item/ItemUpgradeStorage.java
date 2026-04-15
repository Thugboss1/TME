// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.chameleon.resources.IItemMeshMapper;

public class ItemUpgradeStorage extends ItemUpgrade implements IItemMeshMapper
{
    public ItemUpgradeStorage(final String registryName, final String unlocalizedName) {
        super(registryName, unlocalizedName);
        this.func_77627_a(true);
        this.setAllowMultiple(true);
    }
    
    public String func_77667_c(@Nonnull final ItemStack itemStack) {
        return super.func_77658_a() + "." + EnumUpgradeStorage.byMetadata(itemStack.func_77960_j()).getUnlocalizedName();
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(@Nonnull final ItemStack itemStack, @Nullable final World world, final List<String> list, final ITooltipFlag advanced) {
        final EnumUpgradeStorage upgrade = EnumUpgradeStorage.byMetadata(itemStack.func_77960_j());
        if (upgrade != null) {
            final int mult = StorageDrawers.config.getStorageUpgradeMultiplier(upgrade.getLevel());
            list.add(I18n.func_135052_a("storagedrawers.upgrade.description", new Object[] { mult }));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(creativeTabs)) {
            for (final EnumUpgradeStorage upgrade : EnumUpgradeStorage.values()) {
                list.add((Object)new ItemStack((Item)this, 1, upgrade.getMetadata()));
            }
        }
    }
    
    public List<Pair<ItemStack, ModelResourceLocation>> getMeshMappings() {
        final List<Pair<ItemStack, ModelResourceLocation>> mappings = new ArrayList<Pair<ItemStack, ModelResourceLocation>>();
        for (final EnumUpgradeStorage type : EnumUpgradeStorage.values()) {
            final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName().toString() + '_' + type.func_176610_l(), "inventory");
            mappings.add((Pair<ItemStack, ModelResourceLocation>)Pair.of((Object)new ItemStack((Item)this, 1, type.getMetadata()), (Object)location));
        }
        return mappings;
    }
}
