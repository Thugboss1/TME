// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import com.brandon3055.brandonscore.utils.Teleporter;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.items.tools.Dislocator;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.crafting.IRecipe;

public class RecipeDislocatorClone implements IRecipe
{
    private ResourceLocation name;
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        final ItemStack slot1 = inv.func_70301_a(0);
        final ItemStack slot2 = inv.func_70301_a(1);
        return slot1 != null && slot1.func_77973_b() instanceof Dislocator && slot2 != null && slot2.func_77973_b() instanceof Dislocator;
    }
    
    @Nullable
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        final ItemStack source = inv.func_70301_a(0);
        final ItemStack target = inv.func_70301_a(1);
        if (source.func_190926_b() || target.func_190926_b() || !source.func_77942_o() || !(source.func_77973_b() instanceof Dislocator) || !(target.func_77973_b() instanceof Dislocator)) {
            return ItemStack.field_190927_a;
        }
        final ItemStack output = target.func_77946_l();
        NBTTagList sourceList = new NBTTagList();
        if (source.func_77973_b() == DEFeatures.dislocator) {
            final Teleporter.TeleportLocation location = ((Dislocator)source.func_77973_b()).getLocation(source, null);
            location.setName("*-Copy-*");
            final NBTTagCompound compound = new NBTTagCompound();
            location.writeToNBT(compound);
            sourceList.func_74742_a((NBTBase)compound);
        }
        else if (source.func_77973_b() == DEFeatures.dislocatorAdvanced) {
            sourceList = ItemNBTHelper.getCompound(source).func_150295_c("Locations", 10);
        }
        if (output.func_77973_b() == DEFeatures.dislocator) {
            final Teleporter.TeleportLocation location = ((Dislocator)source.func_77973_b()).getLocation(source, null);
            if (location == null) {
                return ItemStack.field_190927_a;
            }
            final NBTTagCompound compound = new NBTTagCompound();
            location.writeToNBT(compound);
            compound.func_74757_a("IsSet", true);
            output.func_77982_d(compound);
        }
        else if (output.func_77973_b() == DEFeatures.dislocatorAdvanced) {
            final NBTTagCompound compound2 = ItemNBTHelper.getCompound(output);
            final NBTTagList targetList = compound2.func_150295_c("Locations", 10);
            for (int i = 0; i < sourceList.func_74745_c(); ++i) {
                boolean matchFound = false;
                final Teleporter.TeleportLocation sourceLocation = new Teleporter.TeleportLocation();
                final NBTTagCompound sourceCompound = sourceList.func_150305_b(i);
                sourceLocation.readFromNBT(sourceCompound);
                for (int j = 0; j < targetList.func_74745_c(); ++j) {
                    final Teleporter.TeleportLocation targetLocation = new Teleporter.TeleportLocation();
                    targetLocation.readFromNBT(targetList.func_150305_b(j));
                    if (sourceLocation.hashCode() == targetLocation.hashCode()) {
                        matchFound = true;
                        break;
                    }
                }
                if (!matchFound) {
                    targetList.func_74742_a((NBTBase)sourceCompound);
                }
            }
            compound2.func_74782_a("Locations", (NBTBase)targetList);
        }
        return output;
    }
    
    @Nullable
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final ItemStack stack = inv.func_70301_a(0);
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        if (!stack.func_190926_b()) {
            list.set(0, (Object)stack.func_77946_l());
        }
        return list;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2;
    }
    
    public IRecipe setRegistryName(final ResourceLocation name) {
        this.name = name;
        return (IRecipe)this;
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        return this.name;
    }
    
    public Class<IRecipe> getRegistryType() {
        return IRecipe.class;
    }
}
