// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.modifiers;

import java.util.Iterator;
import net.minecraft.init.Items;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.TinkerRegistry;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.IModifierDisplay;
import slimeknights.tconstruct.library.modifiers.Modifier;

public class ModFortifyDisplay extends Modifier implements IModifierDisplay
{
    public ModFortifyDisplay() {
        super("fortify");
    }
    
    @Override
    public boolean hasTexturePerMaterial() {
        return true;
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
    }
    
    @Override
    public int getColor() {
        return 14540253;
    }
    
    @Override
    public List<List<ItemStack>> getItems() {
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        for (final IModifier modifier : TinkerRegistry.getAllModifiers()) {
            if (!(modifier instanceof ModFortify)) {
                continue;
            }
            final ItemStack kit = TinkerTools.sharpeningKit.getItemstackWithMaterial(((ModFortify)modifier).material);
            final ItemStack flint = new ItemStack(Items.field_151145_ak);
            builder.add((Object)ImmutableList.of((Object)kit, (Object)flint));
        }
        return (List<List<ItemStack>>)builder.build();
    }
}
