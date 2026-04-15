// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import net.minecraft.entity.Entity;
import slimeknights.tconstruct.library.modifiers.Modifier;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.DamageSource;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitSplinters extends AbstractTrait
{
    public static DamageSource splinter;
    private static int chance;
    
    public TraitSplinters() {
        super("splinters", TextFormatting.GREEN);
    }
    
    @Override
    public void afterBlockBreak(final ItemStack tool, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase player, final boolean wasEffective) {
        this.splinter(player);
    }
    
    @Override
    public void afterHit(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damageDealt, final boolean wasCritical, final boolean wasHit) {
        this.splinter(player);
    }
    
    private void splinter(final EntityLivingBase player) {
        if (!player.func_130014_f_().field_72995_K && TraitSplinters.random.nextInt(TraitSplinters.chance) == 0) {
            final int oldTime = player.field_70172_ad;
            Modifier.attackEntitySecondary(TraitSplinters.splinter, 0.1f, (Entity)player, true, true);
            player.field_70172_ad = oldTime;
        }
    }
    
    static {
        TraitSplinters.splinter = new DamageSource("splinter").func_76348_h();
        TraitSplinters.chance = 150;
    }
}
