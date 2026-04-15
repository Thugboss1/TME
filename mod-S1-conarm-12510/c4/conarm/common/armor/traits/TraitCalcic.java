// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBucketMilk;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.common.MinecraftForge;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitCalcic extends AbstractArmorTrait
{
    public TraitCalcic() {
        super("calcic", 16777215);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onItemUse(final LivingEntityUseItemEvent.Start evt) {
        if (evt.getItem().func_77973_b() instanceof ItemBucketMilk && evt.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)evt.getEntityLiving();
            for (final ItemStack armor : player.func_184193_aE()) {
                if (armor.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(armor) && TinkerUtil.hasTrait(TagUtil.getTagSafe(armor), this.getModifierIdentifier())) {
                    final ModifierTagHolder modtag = ModifierTagHolder.getModifier(armor, this.getModifierIdentifier());
                    final Data data = (Data)modtag.getTagData((Class)Data.class);
                    data.milk = true;
                    modtag.save();
                }
            }
        }
    }
    
    @SubscribeEvent
    public void finishMilk(final LivingEntityUseItemEvent.Finish evt) {
        if (evt.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)evt.getEntityLiving();
            int level = 0;
            for (final ItemStack armor : player.func_184193_aE()) {
                if (armor.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(armor) && TinkerUtil.hasTrait(TagUtil.getTagSafe(armor), this.getModifierIdentifier())) {
                    final ModifierTagHolder modtag = ModifierTagHolder.getModifier(armor, this.getModifierIdentifier());
                    final Data data = (Data)modtag.getTagData((Class)Data.class);
                    if (!data.milk) {
                        continue;
                    }
                    ArmorHelper.healArmor(armor, 10, player, EntityLiving.func_184640_d(armor).func_188454_b());
                    ++level;
                    data.milk = false;
                    modtag.save();
                }
            }
            if (level > 0) {
                player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 100 * level, level - 1));
            }
        }
    }
    
    public static class Data extends ModifierNBT
    {
        boolean milk;
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.milk = tag.func_74767_n("milk");
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74757_a("milk", this.milk);
        }
    }
}
