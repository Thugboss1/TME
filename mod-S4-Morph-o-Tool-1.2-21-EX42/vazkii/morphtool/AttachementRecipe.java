// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool;

import net.minecraft.util.NonNullList;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import vazkii.arl.recipe.ModRecipe;

public class AttachementRecipe extends ModRecipe
{
    public AttachementRecipe() {
        super(new ResourceLocation("morphtool", "attachment"));
    }
    
    public boolean func_77569_a(final InventoryCrafting var1, final World var2) {
        boolean foundTool = false;
        boolean foundTarget = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (this.isTarget(stack)) {
                    if (foundTarget) {
                        return false;
                    }
                    foundTarget = true;
                }
                else {
                    if (stack.func_77973_b() != ModItems.tool) {
                        return false;
                    }
                    if (foundTool) {
                        return false;
                    }
                    foundTool = true;
                }
            }
        }
        return foundTool && foundTarget;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        ItemStack tool = ItemStack.field_190927_a;
        ItemStack target = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() == ModItems.tool) {
                    tool = stack;
                }
                else {
                    target = stack;
                }
            }
        }
        final ItemStack copy = tool.func_77946_l();
        NBTTagCompound cmp = copy.func_77978_p();
        if (cmp == null) {
            cmp = new NBTTagCompound();
            copy.func_77982_d(cmp);
        }
        if (!cmp.func_74764_b("morphtool:data")) {
            cmp.func_74782_a("morphtool:data", (NBTBase)new NBTTagCompound());
        }
        final NBTTagCompound morphData = cmp.func_74775_l("morphtool:data");
        final String mod = MorphingHandler.getModFromStack(target);
        if (morphData.func_74764_b(mod)) {
            return ItemStack.field_190927_a;
        }
        final NBTTagCompound modCmp = new NBTTagCompound();
        target.func_77955_b(modCmp);
        morphData.func_74782_a(mod, (NBTBase)modCmp);
        return copy;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return false;
    }
    
    public boolean isTarget(final ItemStack stack) {
        if (stack.func_190926_b() || MorphingHandler.isMorphTool(stack)) {
            return false;
        }
        final String mod = MorphingHandler.getModFromStack(stack);
        if (mod.equals("minecraft")) {
            return false;
        }
        if (ConfigHandler.allItems) {
            return true;
        }
        if (ConfigHandler.blacklistedMods.contains(mod)) {
            return false;
        }
        final ResourceLocation registryNameRL = stack.func_77973_b().getRegistryName();
        final String registryName = registryNameRL.toString();
        if (ConfigHandler.whitelistedItems.contains(registryName) || ConfigHandler.whitelistedItems.contains(registryName + ":" + stack.func_77952_i())) {
            return true;
        }
        final String itemName = registryNameRL.func_110623_a().toLowerCase();
        for (final String s : ConfigHandler.whitelistedNames) {
            if (itemName.contains(s.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
    }
}
