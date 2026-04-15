// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.util.DamageSourceBloodMagic;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import WayofTime.bloodmagic.util.helper.PlayerSacrificeHelper;
import WayofTime.bloodmagic.util.helper.PurificationHelper;
import net.minecraft.entity.passive.EntityAnimal;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemDaggerOfSacrifice extends Item implements IVariantProvider
{
    public ItemDaggerOfSacrifice() {
        this.func_77655_b("bloodmagic.daggerOfSacrifice");
        this.func_77637_a(BloodMagic.TAB_BM);
        this.func_77625_d(1);
        this.func_77664_n();
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (attacker instanceof FakePlayer) {
            return false;
        }
        if (target == null || attacker == null || attacker.func_130014_f_().field_72995_K || (attacker instanceof EntityPlayer && !(attacker instanceof EntityPlayerMP))) {
            return false;
        }
        if (!target.func_184222_aU()) {
            return false;
        }
        if (target instanceof EntityPlayer) {
            return false;
        }
        if (target.func_70631_g_() && !(target instanceof IMob)) {
            return false;
        }
        if (target.field_70128_L || target.func_110143_aJ() < 0.5f) {
            return false;
        }
        final EntityEntry entityEntry = EntityRegistry.getEntry((Class)target.getClass());
        if (entityEntry == null) {
            return false;
        }
        final int lifeEssenceRatio = BloodMagicAPI.INSTANCE.getValueManager().getSacrificial().getOrDefault(entityEntry.getRegistryName(), 25);
        if (lifeEssenceRatio <= 0) {
            return false;
        }
        int lifeEssence = (int)(lifeEssenceRatio * target.func_110143_aJ());
        if (target instanceof EntityAnimal) {
            lifeEssence *= (int)(1.0 + PurificationHelper.getCurrentPurity((EntityAnimal)target));
        }
        if (target.func_70631_g_()) {
            lifeEssence *= (int)0.5f;
        }
        if (PlayerSacrificeHelper.findAndFillAltar(attacker.func_130014_f_(), target, lifeEssence, true)) {
            target.func_130014_f_().func_184148_a((EntityPlayer)null, target.field_70165_t, target.field_70163_u, target.field_70161_v, SoundEvents.field_187646_bt, SoundCategory.BLOCKS, 0.5f, 2.6f + (target.func_130014_f_().field_73012_v.nextFloat() - target.func_130014_f_().field_73012_v.nextFloat()) * 0.8f);
            target.func_70606_j(-1.0f);
            target.func_70645_a((DamageSource)DamageSourceBloodMagic.INSTANCE);
        }
        return false;
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
