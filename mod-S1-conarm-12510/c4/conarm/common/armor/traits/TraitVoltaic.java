// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import slimeknights.tconstruct.shared.client.ParticleEffect;
import slimeknights.tconstruct.tools.TinkerTools;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import com.google.common.base.Predicate;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import slimeknights.tconstruct.common.Sounds;
import net.minecraft.entity.player.EntityPlayerMP;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import c4.conarm.lib.armor.ArmorCore;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitVoltaic extends AbstractArmorTrait
{
    public TraitVoltaic() {
        super("voltaic", 16777215);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onLivingHurt(final LivingHurtEvent evt) {
        if (evt.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)evt.getEntityLiving();
            int level = 0;
            for (final ItemStack armor : player.func_184193_aE()) {
                if (armor.func_77973_b() instanceof ArmorCore && TinkerUtil.hasTrait(TagUtil.getTagSafe(armor), this.identifier)) {
                    final ModifierTagHolder modtag = ModifierTagHolder.getModifier(armor, this.getModifierIdentifier());
                    final ChargeData data = (ChargeData)modtag.getTagData((Class)ChargeData.class);
                    if (data.charge < 25.0f) {
                        continue;
                    }
                    ++level;
                    this.discharge(armor, modtag, data);
                }
            }
            if (level > 0) {
                if (player instanceof EntityPlayerMP) {
                    Sounds.playSoundForAll((Entity)player, Sounds.shocking_discharge, 1.0f, 1.0f);
                }
                final double radius = 2.0 * level;
                final BlockPos pos = player.func_180425_c();
                final List<Entity> entities = player.field_70170_p.func_175674_a((Entity)player, new AxisAlignedBB(pos.func_177958_n() - radius, pos.func_177956_o() - radius, pos.func_177952_p() - radius, pos.func_177958_n() + radius, pos.func_177956_o() + radius, pos.func_177952_p() + radius), (Predicate)TraitUtils.IS_LIVING);
                for (final Entity entity : entities) {
                    if (attackEntitySecondary((DamageSource)new EntityDamageSource("lightningBolt", (Entity)player).func_180138_v(), 2.0f * level, entity, false, true, false)) {
                        TinkerTools.proxy.spawnEffectParticle(ParticleEffect.Type.HEART_ELECTRO, entity, 5);
                    }
                }
            }
        }
    }
    
    @Override
    public float onHurt(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, float newDamage, final LivingHurtEvent evt) {
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(armor, this.getModifierIdentifier());
        final ChargeData data = (ChargeData)modtag.getTagData((Class)ChargeData.class);
        if (source == DamageSource.field_180137_b) {
            this.addCharge(25.0f, armor, (Entity)player, data);
            modtag.save();
            newDamage -= damage * 0.25f;
            return newDamage;
        }
        if (data.charge < 25.0f) {
            this.addCharge(damage * 0.25f, armor, (Entity)player, data);
            modtag.save();
        }
        return newDamage;
    }
    
    private void addCharge(final float change, final ItemStack armor, final Entity entity, final ChargeData data) {
        data.charge += change;
        if (data.charge >= 25.0f) {
            TagUtil.setEnchantEffect(armor, true);
            if (entity instanceof EntityPlayerMP) {
                Sounds.PlaySoundForPlayer(entity, Sounds.shocking_charged, 0.8f, 0.8f + 0.2f * TraitVoltaic.random.nextFloat());
            }
        }
    }
    
    private void discharge(final ItemStack armor, final ModifierTagHolder modtag, final ChargeData data) {
        data.charge = 0.0f;
        modtag.save();
        TagUtil.setEnchantEffect(armor, false);
    }
    
    public static class ChargeData extends ModifierNBT
    {
        float charge;
        
        public void read(final NBTTagCompound tag) {
            super.read(tag);
            this.charge = tag.func_74760_g("charge");
        }
        
        public void write(final NBTTagCompound tag) {
            super.write(tag);
            tag.func_74776_a("charge", this.charge);
        }
    }
}
