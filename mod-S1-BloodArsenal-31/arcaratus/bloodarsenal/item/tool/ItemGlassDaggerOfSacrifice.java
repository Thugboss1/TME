// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraft.util.DamageSource;
import arcaratus.bloodarsenal.util.DamageSourceGlass;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import WayofTime.bloodmagic.util.helper.PlayerSacrificeHelper;
import arcaratus.bloodarsenal.ConfigHandler;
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
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemGlassDaggerOfSacrifice extends Item implements IVariantProvider
{
    public ItemGlassDaggerOfSacrifice(final String name) {
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_77625_d(1);
        this.func_77664_n();
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (target == null || attacker == null || attacker.func_130014_f_().field_72995_K || attacker instanceof FakePlayer || (attacker instanceof EntityPlayer && !(attacker instanceof EntityPlayerMP))) {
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
        lifeEssence *= (int)ConfigHandler.values.glassDaggerOfSacrificeLPMultiplier;
        if (PlayerSacrificeHelper.findAndFillAltar(attacker.func_130014_f_(), target, lifeEssence, true)) {
            target.func_130014_f_().func_184148_a((EntityPlayer)null, target.field_70165_t, target.field_70163_u, target.field_70161_v, SoundEvents.field_187646_bt, SoundCategory.BLOCKS, 0.5f, 2.6f + (target.func_130014_f_().field_73012_v.nextFloat() - target.func_130014_f_().field_73012_v.nextFloat()) * 0.8f);
            target.func_70606_j(-1.0f);
            target.func_70645_a((DamageSource)DamageSourceGlass.INSTANCE);
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect("tooltip.bloodarsenal.glass_dagger_of_sacrifice.desc", new Object[0]))));
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
