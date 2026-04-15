// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemPotion;
import net.minecraft.potion.Potion;
import net.minecraft.nbt.NBTTagCompound;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.PotionUtils;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierBeneficialPotion extends Modifier
{
    public ModifierBeneficialPotion() {
        super("beneficial_potion", Constants.Modifiers.BENEFICIAL_POTION_COUNTER.length, EnumModifierType.HANDLE);
        this.setAltName();
    }
    
    @Override
    public String getAlternateName(final ItemStack itemStack) {
        return itemStack.func_77942_o() ? itemStack.func_77978_p().func_74779_i("itemStackName") : "\u4f55\u3060\u3088!";
    }
    
    @Override
    public void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int itemSlot, final int level) {
        if (ModifierBeneficialPotion.random.nextInt(level + 1) >= ModifierBeneficialPotion.random.nextInt(this.getMaxLevel()) && entity instanceof EntityPlayer && itemStack.func_77942_o()) {
            final NBTTagCompound data = itemStack.func_77978_p().func_74775_l("itemStack");
            final Potion potion = PotionUtils.func_185189_a(new ItemStack(data)).get(0).func_188419_a();
            final EntityPlayer player = (EntityPlayer)entity;
            if (potion.func_76403_b() && world.func_72820_D() % (40 * this.getMaxLevel() - 20 * level) == 0L) {
                potion.func_180793_a((Entity)player, (Entity)player, (EntityLivingBase)player, level, 1.0);
            }
            else {
                player.func_70690_d(new PotionEffect(potion, 20 + 40 * (level + 1), level));
            }
            StasisModifiable.getModifiableFromStack(itemStack).incrementModifierTracker(itemStack, this);
        }
    }
    
    @Override
    public void writeSpecialNBT(final ItemStack itemStack, final ItemStack extra, final int level) {
        final NBTTagCompound tag = itemStack.func_77978_p();
        final NBTTagCompound potionTag = new NBTTagCompound();
        String potionName = "";
        if (!extra.func_190926_b() && extra.func_77973_b() instanceof ItemPotion) {
            extra.func_77955_b(potionTag);
            potionName = PotionUtils.func_185189_a(extra).get(0).func_188419_a().func_76393_a();
        }
        tag.func_74782_a("itemStack", (NBTBase)potionTag);
        tag.func_74778_a("itemStackName", potionName);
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
