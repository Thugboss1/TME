// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.armor.ArmorModifications;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitAridiculous extends AbstractArmorTrait
{
    public TraitAridiculous() {
        super("aridiculous", TextFormatting.DARK_RED);
    }
    
    @Override
    public ArmorModifications getModifications(final EntityPlayer player, final ArmorModifications mods, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        mods.addEffectiveness(this.calcAridiculousness(player.func_130014_f_(), player.func_180425_c()) / 10.0f);
        return mods;
    }
    
    private float calcAridiculousness(final World world, final BlockPos pos) {
        final Biome biome = world.getBiomeForCoordsBody(pos);
        final float rain = world.func_72896_J() ? (biome.func_76727_i() / 2.0f) : 0.0f;
        return (float)(Math.pow(1.25, 3.0 * (0.5f + biome.func_180626_a(pos) - biome.func_76727_i())) - 1.25) - rain;
    }
}
