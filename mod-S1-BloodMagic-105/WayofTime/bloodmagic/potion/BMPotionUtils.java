// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.potion;

import WayofTime.bloodmagic.recipe.alchemyTable.AlchemyTablePotionAugmentRecipe;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.PotionEffect;
import java.util.Collection;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.potion.Potion;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.util.DamageSourceBloodMagic;
import net.minecraft.block.Block;
import net.minecraft.block.IGrowable;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import net.minecraft.entity.EntityLivingBase;
import java.util.Random;

public class BMPotionUtils
{
    public static Random rand;
    
    public static double damageMobAndGrowSurroundingPlants(final EntityLivingBase entity, final int horizontalRadius, final int verticalRadius, final double damageRatio, final int maxPlantsGrown) {
        final World world = entity.func_130014_f_();
        if (world.field_72995_K) {
            return 0.0;
        }
        if (entity.field_70128_L) {
            return 0.0;
        }
        double incurredDamage = 0.0;
        final List<BlockPos> growList = new ArrayList<BlockPos>();
        for (int i = 0; i < maxPlantsGrown; ++i) {
            final BlockPos blockPos = entity.func_180425_c().func_177982_a(BMPotionUtils.rand.nextInt(horizontalRadius * 2 + 1) - horizontalRadius, BMPotionUtils.rand.nextInt(verticalRadius * 2 + 1) - verticalRadius, BMPotionUtils.rand.nextInt(horizontalRadius * 2 + 1) - horizontalRadius);
            final IBlockState state = world.func_180495_p(blockPos);
            if (!BloodMagicAPI.INSTANCE.getBlacklist().getGreenGrove().contains(state) && state.func_177230_c() instanceof IGrowable) {
                growList.add(blockPos);
            }
        }
        final Iterator<BlockPos> iterator = growList.iterator();
        while (iterator.hasNext()) {
            final BlockPos blockPos = iterator.next();
            final Block block = world.func_180495_p(blockPos).func_177230_c();
            final IBlockState preBlockState = world.func_180495_p(blockPos);
            for (int n = 0; n < 10; ++n) {
                block.func_180650_b(world, blockPos, world.func_180495_p(blockPos), world.field_73012_v);
            }
            final IBlockState newState = world.func_180495_p(blockPos);
            if (!newState.equals(preBlockState)) {
                world.func_175718_b(2001, blockPos, Block.func_149682_b(newState.func_177230_c()) + (newState.func_177230_c().func_176201_c(newState) << 12));
                incurredDamage += damageRatio;
            }
        }
        if (incurredDamage > 0.0) {
            entity.func_70097_a((DamageSource)DamageSourceBloodMagic.INSTANCE, (float)incurredDamage);
        }
        return incurredDamage;
    }
    
    public static double getLengthAugment(final ItemStack flaskStack, final Potion potion) {
        NBTHelper.checkNBT(flaskStack);
        final NBTTagCompound tag = flaskStack.func_77978_p();
        return tag.func_74769_h("length:" + potion.func_76393_a());
    }
    
    public static void setLengthAugment(final ItemStack flaskStack, final Potion potion, double value) {
        if (value < 0.0) {
            value = 0.0;
        }
        NBTHelper.checkNBT(flaskStack);
        final NBTTagCompound tag = flaskStack.func_77978_p();
        tag.func_74780_a("length:" + potion.func_76393_a(), value);
    }
    
    public static int getAugmentedLength(final int originalLength, final double lengthAugment, final double powerAugment) {
        return Math.max((int)(originalLength * (Math.pow(2.6666667461395264, lengthAugment) * Math.pow(0.5, powerAugment))), 1);
    }
    
    public static ItemStack setEffects(final ItemStack stack, final Collection<PotionEffect> effects) {
        if (effects.isEmpty()) {
            return stack;
        }
        final NBTTagCompound nbttagcompound = stack.func_77942_o() ? stack.func_77978_p() : new NBTTagCompound();
        final NBTTagList nbttaglist = new NBTTagList();
        for (final PotionEffect potioneffect : effects) {
            nbttaglist.func_74742_a((NBTBase)potioneffect.func_82719_a(new NBTTagCompound()));
        }
        nbttagcompound.func_74782_a("CustomPotionEffects", (NBTBase)nbttaglist);
        stack.func_77982_d(nbttagcompound);
        return stack;
    }
    
    public static AlchemyTablePotionAugmentRecipe getLengthAugmentRecipe(final int lpDrained, final int ticksRequired, final int tierRequired, final List<ItemStack> inputItems, final PotionEffect baseEffect, final double lengthAugment) {
        return new AlchemyTablePotionAugmentRecipe(lpDrained, ticksRequired, tierRequired, inputItems, baseEffect, lengthAugment, 0);
    }
    
    public static AlchemyTablePotionAugmentRecipe getPowerAugmentRecipe(final int lpDrained, final int ticksRequired, final int tierRequired, final List<ItemStack> inputItems, final PotionEffect baseEffect, final int powerAugment) {
        return new AlchemyTablePotionAugmentRecipe(lpDrained, ticksRequired, tierRequired, inputItems, baseEffect, 0.0, powerAugment);
    }
    
    public static AlchemyTablePotionAugmentRecipe getLengthAugmentRecipe(final int lpDrained, final int ticksRequired, final int tierRequired, final ItemStack inputItem, final PotionEffect baseEffect, final double lengthAugment) {
        return new AlchemyTablePotionAugmentRecipe(lpDrained, ticksRequired, tierRequired, inputItem, baseEffect, lengthAugment, 0);
    }
    
    public static AlchemyTablePotionAugmentRecipe getPowerAugmentRecipe(final int lpDrained, final int ticksRequired, final int tierRequired, final ItemStack inputItem, final PotionEffect baseEffect, final int powerAugment) {
        return new AlchemyTablePotionAugmentRecipe(lpDrained, ticksRequired, tierRequired, inputItem, baseEffect, 0.0, powerAugment);
    }
    
    static {
        BMPotionUtils.rand = new Random();
    }
}
