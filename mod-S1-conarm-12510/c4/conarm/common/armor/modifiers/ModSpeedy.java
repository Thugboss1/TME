// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import slimeknights.tconstruct.library.Util;
import c4.conarm.lib.utils.ConstructUtils;
import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.UUID;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModSpeedy extends ArmorModifierTrait
{
    protected static final UUID[] SPEED_MODIFIERS;
    protected int max;
    
    public ModSpeedy(final int count) {
        super("speedy", 9502720, 3, count);
        this.max = count;
    }
    
    public void getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack, final Multimap<String, AttributeModifier> attributeMap) {
        if (slot == EntityLiving.func_184640_d(stack)) {
            attributeMap.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(ModSpeedy.SPEED_MODIFIERS[slot.func_188454_b()], "Speedy modifier", (double)this.getSpeedBonus(stack), 2));
        }
    }
    
    protected float getSpeedBonus(final ItemStack stack) {
        NBTTagCompound modifierTag = new NBTTagCompound();
        final NBTTagList tagList = TagUtil.getModifiersTagList(TagUtil.getTagSafe(stack));
        final int index = TinkerUtil.getIndexInList(tagList, this.identifier);
        if (index >= 0) {
            modifierTag = tagList.func_150305_b(index);
        }
        final ModifierNBT.IntegerNBT modData = ModifierNBT.readInteger(modifierTag);
        return this.getSpeedBonus(modData);
    }
    
    protected float getSpeedBonus(final ModifierNBT.IntegerNBT modData) {
        return 0.05f * modData.current / this.max;
    }
    
    @Override
    public String getTooltip(final NBTTagCompound modifierTag, final boolean detailed) {
        return this.getLeveledTooltip(modifierTag, detailed);
    }
    
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getIdentifier());
        final ImmutableList.Builder<String> builder = (ImmutableList.Builder<String>)ImmutableList.builder();
        final float bonus = this.getSpeedBonus(ModifierNBT.readInteger(modifierTag));
        builder.add((Object)Util.translateFormatted(loc, new Object[] { ConstructUtils.dfPercentSpec.format(bonus) }));
        return (List<String>)builder.build();
    }
    
    static {
        SPEED_MODIFIERS = new UUID[] { UUID.fromString("857af40b-def8-47e3-a838-527933eca586"), UUID.fromString("1fd2c8fb-5a76-4e6f-bccd-c27f2287ad1b"), UUID.fromString("54e47051-19ac-4e59-9e54-4f256484408a"), UUID.fromString("ac16532f-d0b0-4b23-a89a-85ecaa3b5d7d") };
    }
}
