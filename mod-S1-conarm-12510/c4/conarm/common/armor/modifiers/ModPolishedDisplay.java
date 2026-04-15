// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import c4.conarm.common.ConstructsRegistry;
import slimeknights.tconstruct.library.modifiers.IModifier;
import c4.conarm.lib.ArmoryRegistry;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.IModifierDisplay;
import slimeknights.tconstruct.library.modifiers.Modifier;

public class ModPolishedDisplay extends Modifier implements IModifierDisplay
{
    public ModPolishedDisplay() {
        super("polished_armor");
    }
    
    public boolean hasTexturePerMaterial() {
        return true;
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
    }
    
    public int getColor() {
        return 14540253;
    }
    
    public List<List<ItemStack>> getItems() {
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        for (final IModifier modifier : ArmoryRegistry.getAllArmorModifiers()) {
            if (!(modifier instanceof ModPolished)) {
                continue;
            }
            final ItemStack kit = ConstructsRegistry.polishingKit.getItemstackWithMaterial(((ModPolished)modifier).material);
            final ItemStack sand = new ItemStack((Block)Blocks.field_150354_m);
            builder.add((Object)ImmutableList.of((Object)kit, (Object)sand));
        }
        return (List<List<ItemStack>>)builder.build();
    }
}
