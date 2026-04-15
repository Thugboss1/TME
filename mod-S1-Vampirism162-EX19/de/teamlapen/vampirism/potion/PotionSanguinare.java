// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion;

import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import de.teamlapen.vampirism.api.entity.IExtendedCreatureVampirism;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.entity.ExtendedCreature;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.VampirismMod;
import java.util.List;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.EntityLivingBase;

public class PotionSanguinare extends VampirismPotion
{
    public static void addRandom(final EntityLivingBase entity, final boolean player) {
        final int avgDuration = 20 * (player ? Balance.vp.SANGUINARE_AVG_DURATION : Balance.mobProps.SANGUINARE_AVG_DURATION);
        final int duration = (int)((entity.func_70681_au().nextFloat() + 0.5f) * avgDuration);
        final PotionEffect effect = new PotionSanguinareEffect(ModPotions.sanguinare, duration);
        Preconditions.checkNotNull((Object)effect);
        if (!Balance.general.CAN_CANCEL_SANGUINARE) {
            effect.setCurativeItems((List)new ArrayList());
        }
        try {
            entity.func_70690_d(effect);
        }
        catch (final Exception e) {
            VampirismMod.log.e("PotionSanguinare", e, "Somehow failed to add potion effect ", new Object[0]);
        }
    }
    
    public PotionSanguinare(final String name, final boolean badEffect, final int potionColor) {
        super(name, badEffect, potionColor);
        this.setIconIndex(1, 0).func_111184_a(SharedMonsterAttributes.field_111264_e, "22663B89-116E-49DC-9B6B-9971489B5BE5", 2.0, 0);
    }
    
    public boolean func_76397_a(final int duration, final int p_76397_2_) {
        return duration == 2;
    }
    
    public void func_76394_a(final EntityLivingBase entity, final int p_76394_2_) {
        if (entity instanceof EntityCreature) {
            final IExtendedCreatureVampirism creature = ExtendedCreature.get((EntityCreature)entity);
            creature.makeVampire();
        }
        if (entity instanceof EntityPlayer) {
            VampirePlayer.get((EntityPlayer)entity).onSanguinareFinished();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderInventoryEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc) {
        final String s1 = I18n.func_135052_a(this.func_76393_a(), new Object[0]);
        mc.field_71466_p.func_175063_a(s1, (float)(x + 10 + 18), (float)(y + 6), 16777215);
        final String s2 = "Unknown";
        mc.field_71466_p.func_175063_a(s2, (float)(x + 10 + 18), (float)(y + 6 + 10), 8355711);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean shouldRenderInvText(final PotionEffect effect) {
        return false;
    }
    
    public List<ItemStack> getCurativeItems() {
        final List<ItemStack> l = super.getCurativeItems();
        l.add(new ItemStack((Item)ModItems.garlic_bread));
        return l;
    }
}
