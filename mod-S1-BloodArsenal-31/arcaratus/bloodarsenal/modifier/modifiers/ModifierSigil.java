// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import net.minecraft.nbt.NBTBase;
import WayofTime.bloodmagic.iface.ISigil;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.helper.TextHelper;
import joptsimple.internal.Strings;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierSigil extends Modifier
{
    private boolean activated;
    
    public ModifierSigil() {
        super("sigil", 1, EnumModifierType.ABILITY);
        this.activated = false;
        this.setAltName();
    }
    
    @Override
    public String getAlternateName(final ItemStack itemStack) {
        return (itemStack.func_77942_o() && !Strings.isNullOrEmpty(itemStack.func_77978_p().func_74779_i("itemStackName"))) ? (itemStack.func_77978_p().func_74779_i("itemStackName") + " (" + TextHelper.localizeEffect("tooltip.bloodmagic." + (this.activated ? "activated" : "deactivated"), new Object[0]) + ") ") : "";
    }
    
    @Override
    public void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int itemSlot, final int level) {
        if (this.activated && itemStack.func_77942_o()) {
            final NBTTagCompound data = itemStack.func_77978_p().func_74775_l("itemStack");
            final ItemStack sigilStack = new ItemStack(data);
            if (!sigilStack.func_190926_b()) {
                sigilStack.func_77973_b().func_77663_a(itemStack, world, entity, itemSlot, true);
                if (world.func_72820_D() % 100L == 0L) {
                    StasisModifiable.getModifiableFromStack(itemStack).incrementModifierTracker(itemStack, this);
                }
            }
        }
    }
    
    @Override
    public void onRightClick(final ItemStack itemStack, final World world, final EntityPlayer player, final int level) {
        this.activated = !this.activated;
        if (itemStack.func_77942_o()) {
            final NBTTagCompound data = itemStack.func_77978_p().func_74775_l("itemStack");
            final ItemStack sigilStack = new ItemStack(data);
            if (this.activated) {
                BloodArsenalUtils.sendPlayerMessage(player, TextHelper.localizeEffect("chat.bloodarsenal.sigil_activated", new Object[] { sigilStack.func_82833_r() }), true);
            }
            else {
                BloodArsenalUtils.sendPlayerMessage(player, TextHelper.localizeEffect("chat.bloodarsenal.sigil_deactivated", new Object[] { sigilStack.func_82833_r() }), true);
            }
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74757_a("activated", this.activated);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.activated = tag.func_74767_n("activated");
    }
    
    @Override
    public void writeSpecialNBT(final ItemStack itemStack, final ItemStack extra, final int level) {
        final NBTTagCompound tag = itemStack.func_77978_p();
        final NBTTagCompound sigilTag = new NBTTagCompound();
        if (!extra.func_190926_b() && extra.func_77973_b() instanceof ISigil) {
            extra.func_77955_b(sigilTag);
        }
        tag.func_74782_a("itemStack", (NBTBase)sigilTag);
        tag.func_74778_a("itemStackName", extra.func_82833_r());
    }
    
    @Override
    public NBTTagCompound getSpecialNBT(final ItemStack itemStack) {
        final NBTTagCompound tag = itemStack.func_77978_p();
        final NBTTagCompound specialTag = new NBTTagCompound();
        specialTag.func_74782_a("itemStack", tag.func_74781_a("itemStack"));
        specialTag.func_74778_a("itemStackName", tag.func_74779_i("itemStackName"));
        return specialTag;
    }
    
    @Override
    public void removeSpecialNBT(final ItemStack itemStack) {
        final NBTTagCompound tag = itemStack.func_77978_p();
        tag.func_82580_o("itemStack");
        tag.func_82580_o("itemStackName");
    }
}
