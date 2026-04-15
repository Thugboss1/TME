// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions;

import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;

public class CommonMethods
{
    public static final DamageSource chaosBurst;
    private static final short gracePeriod = 100;
    
    public static float subtractShielding(final EntityPlayer player, final float damageAmount, final float entropyDamageStatic, final float entropyDamageFactor) {
        final CustomArmorHandler.ArmorSummery summary = new CustomArmorHandler.ArmorSummery().getSummery(player);
        if (summary == null || summary.protectionPoints <= 1.0f) {
            return 0.0f;
        }
        final float newEntropy = Math.min(summary.entropy + entropyDamageStatic + damageAmount * entropyDamageFactor / 20.0f, 100.0f);
        float totalAbsorbed = 0.0f;
        int remainingPoints = 0;
        for (int i = 0; i < summary.allocation.length; ++i) {
            if (summary.allocation[i] != 0.0f) {
                final ItemStack armor = (ItemStack)summary.armorStacks.get(i);
                final float dmgShear = summary.allocation[i] / summary.protectionPoints;
                final float dmg = dmgShear * damageAmount;
                final float absorbed = Math.min(dmg, summary.allocation[i]);
                totalAbsorbed += absorbed;
                final float[] allocation = summary.allocation;
                final int n = i;
                allocation[n] -= absorbed;
                remainingPoints += (int)summary.allocation[i];
                ItemNBTHelper.setFloat(armor, "ProtectionPoints", summary.allocation[i]);
                ItemNBTHelper.setFloat(armor, "ShieldEntropy", newEntropy);
            }
        }
        summary.saveStacks(player);
        return totalAbsorbed;
    }
    
    public static float subtractShielding(final EntityPlayer player, final float damageAmount) {
        return subtractShielding(player, damageAmount, 1.0f, 1.0f);
    }
    
    public static boolean cheatCheck(final ItemStack stack, final World world) {
        final long containerTime = ItemNBTHelper.getLong(stack, "cheatCheck", 0L);
        final long serverTime = world.func_82737_E();
        boolean isCheating = false;
        if (containerTime < serverTime - 100L && containerTime > 100L) {
            isCheating = true;
        }
        ItemNBTHelper.setLong(stack, "cheatCheck", serverTime);
        return isCheating;
    }
    
    public static void explodeEntity(final Vec3D pos, final World world) {
        world.func_184134_a(pos.x, pos.y, pos.z, DESoundHandler.beam, SoundCategory.MASTER, 0.25f, 0.5f, false);
        world.func_184134_a(pos.x, pos.y, pos.z, DESoundHandler.fusionComplete, SoundCategory.MASTER, 1.0f, 2.0f, false);
        if (world.field_72995_K) {
            for (int i = 0; i < 5; ++i) {
                BCEffectHandler.spawnFX(DEParticles.ARROW_SHOCKWAVE, world, pos, pos, 128.0, new int[] { 2 });
            }
        }
    }
    
    public static void explodeEntity(final BlockPos pos, final World world) {
        explodeEntity(new Vec3D(pos), world);
    }
    
    static {
        chaosBurst = new DamageSource("chaosBurst").func_76348_h();
    }
}
