// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModShulkerweight extends ArmorModifierTrait
{
    protected int max;
    
    public ModShulkerweight(final int count) {
        super("shulkerweight", 11193599, 1, count);
        this.max = count;
    }
    
    protected float getJumpBonus(final ItemStack stack) {
        NBTTagCompound modifierTag = new NBTTagCompound();
        final NBTTagList tagList = TagUtil.getModifiersTagList(TagUtil.getTagSafe(stack));
        final int index = TinkerUtil.getIndexInList(tagList, this.identifier);
        if (index >= 0) {
            modifierTag = tagList.func_150305_b(index);
        }
        final ModifierNBT.IntegerNBT modData = ModifierNBT.readInteger(modifierTag);
        return this.getJumpBonus(modData);
    }
    
    protected float getJumpBonus(final ModifierNBT.IntegerNBT modData) {
        return 0.4f * modData.current / this.max;
    }
    
    @Override
    public void onJumping(final ItemStack armor, final EntityPlayer player, final LivingEvent.LivingJumpEvent evt) {
        player.field_70181_x += this.getJumpBonus(armor);
    }
}
