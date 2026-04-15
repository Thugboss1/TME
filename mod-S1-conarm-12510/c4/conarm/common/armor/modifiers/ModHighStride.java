// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import c4.conarm.common.network.SetStepHeightPacket;
import net.minecraft.entity.player.EntityPlayerMP;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModHighStride extends ArmorModifierTrait
{
    public ModHighStride() {
        super("high_stride", 9211020, 2, 0);
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        final NBTTagCompound tag = TinkerUtil.getModifierTag(armor, this.identifier);
        final ModifierNBT data = ModifierNBT.readTag(tag);
        if (player instanceof EntityPlayerMP) {
            float stepHeight = 0.6f;
            if (!player.func_70093_af()) {
                stepHeight += data.level;
            }
            TinkerNetwork.sendTo((AbstractPacket)new SetStepHeightPacket(stepHeight), (EntityPlayerMP)player);
        }
    }
    
    @Override
    public void onArmorRemoved(final ItemStack armor, final EntityPlayer player, final int slot) {
        if (player instanceof EntityPlayerMP) {
            TinkerNetwork.sendTo((AbstractPacket)new SetStepHeightPacket(0.6f), (EntityPlayerMP)player);
        }
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.FEET && super.canApplyCustom(stack);
    }
}
