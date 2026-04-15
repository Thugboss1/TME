// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tinkering;

import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.utils.TagUtil;
import java.util.Iterator;
import slimeknights.tconstruct.common.config.Config;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class MaterialItem extends Item implements IMaterialItem
{
    public MaterialItem() {
        this.func_77627_a(true);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (final Material mat : TinkerRegistry.getAllMaterials()) {
                subItems.add((Object)this.getItemstackWithMaterial(mat));
                if (!Config.listAllPartMaterials) {
                    break;
                }
            }
        }
    }
    
    public String getMaterialID(final ItemStack stack) {
        return this.getMaterial(stack).identifier;
    }
    
    public Material getMaterial(final ItemStack stack) {
        final NBTTagCompound tag = TagUtil.getTagSafe(stack);
        return TinkerRegistry.getMaterial(tag.func_74779_i("Material"));
    }
    
    public ItemStack getItemstackWithMaterial(final Material material) {
        final ItemStack stack = new ItemStack((Item)this);
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("Material", material.identifier);
        stack.func_77982_d(tag);
        return stack;
    }
}
