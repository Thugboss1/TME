// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModAmphibious extends ArmorModifierTrait
{
    private static final String TAG_OXYGEN = "oxygen";
    private static final int MAX_CAPACITY = 1200;
    
    public ModAmphibious() {
        super("amphibious", 52479);
        this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.SingleAspect((IModifier)this) });
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (!world.field_72995_K) {
            final ModifierTagHolder modtag = ModifierTagHolder.getModifier(armor, this.getModifierIdentifier());
            final OxygenData data = (OxygenData)modtag.getTagData((Class)OxygenData.class);
            if (player.func_70090_H()) {
                if (player.func_70086_ai() < 300 && data.oxygen > 0) {
                    this.addOxygen(modtag, data, -1);
                    player.func_70050_g(player.func_70086_ai() + 1);
                }
            }
            else if (this.canStoreOxygen(data)) {
                this.addOxygen(modtag, data, 2);
            }
        }
    }
    
    private boolean canStoreOxygen(final OxygenData data) {
        return data.oxygen < 1200;
    }
    
    private void addOxygen(final ModifierTagHolder modtag, final OxygenData data, final int amount) {
        data.oxygen = MathHelper.func_76125_a(data.oxygen + amount, 0, 1200);
        modtag.save();
    }
    
    public List<String> getExtraInfo(final ItemStack armor, final NBTTagCompound modifierTag) {
        final OxygenData data = (OxygenData)ModifierNBT.readTag(modifierTag, (Class)OxygenData.class);
        assert data != null;
        final String loc = String.format("modifier.%s.extra", this.getIdentifier());
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, new Object[] { data.oxygen / 20 }));
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.HEAD && super.canApplyCustom(stack);
    }
    
    public static class OxygenData extends ModifierNBT
    {
        public int oxygen;
        
        public OxygenData() {
            this.oxygen = 0;
        }
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.oxygen = tag.func_74762_e("oxygen");
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74768_a("oxygen", this.oxygen);
        }
    }
}
