// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.modifiers.IToggleable;
import c4.conarm.lib.modifiers.AccessoryModifier;

public abstract class AbstractToggleAccessoryModifier extends AccessoryModifier implements IToggleable
{
    private static final String TAG_TOGGLE = "toggle";
    protected boolean damagesArmor;
    
    public AbstractToggleAccessoryModifier(final String identifier, final boolean damagesArmor) {
        super(identifier);
        this.damagesArmor = damagesArmor;
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (!world.field_72995_K && this.damagesArmor && player.field_70173_aa % 100 == 0 && this.getToggleData(armor).toggle) {
            ArmorHelper.damageArmor(armor, DamageSource.field_76377_j, 1, player, EntityLiving.func_184640_d(armor).func_188454_b());
        }
    }
    
    @Override
    public void onKeybinding(final ItemStack armor, final EntityPlayer player) {
        this.toggle(armor, player);
    }
    
    private void toggle(final ItemStack stack, final EntityPlayer player) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(stack, this.getModifierIdentifier());
        final ToggleData data = (ToggleData)modtag.getTagData((Class)ToggleData.class);
        if (!data.toggle && this.damagesArmor) {
            ArmorHelper.damageArmor(stack, DamageSource.field_76377_j, 3, player, EntityLiving.func_184640_d(stack).func_188454_b());
        }
        data.toggle = !data.toggle;
        modtag.save();
    }
    
    protected ToggleData getToggleData(final ItemStack stack) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(stack, this.getModifierIdentifier());
        return (ToggleData)modtag.getTagData((Class)ToggleData.class);
    }
    
    @Override
    public boolean getToggleStatus(final ItemStack stack) {
        return this.getToggleData(stack).toggle;
    }
    
    public static class ToggleData extends ModifierNBT
    {
        public boolean toggle;
        
        public ToggleData() {
            this.toggle = false;
        }
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.toggle = tag.func_74767_n("toggle");
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74757_a("toggle", this.toggle);
        }
    }
}
