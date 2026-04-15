// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item;

import net.minecraft.item.EnumDyeColor;
import net.minecraft.init.Items;
import net.minecraftforge.fml.common.Loader;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.block.IGrowable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemFertilizer extends ItemMulti implements IInitializer
{
    public static ItemStack fertilizerBasic;
    public static ItemStack fertilizerRich;
    public static ItemStack fertilizerFlux;
    
    public ItemFertilizer() {
        super("thermalfoundation");
        this.func_77655_b("fertilizer");
        this.func_77637_a(ThermalFoundation.tabUtils);
    }
    
    private boolean growBlock(final World world, final BlockPos pos, final IBlockState state) {
        if (state.func_177230_c() instanceof IGrowable) {
            final IGrowable growable = (IGrowable)state.func_177230_c();
            if (growable.func_176473_a(world, pos, state, world.field_72995_K)) {
                if (ServerHelper.isServerWorld(world) && growable.func_180670_a(world, world.field_73012_v, pos, state)) {
                    growable.func_176474_b(world, world.field_73012_v, pos, state);
                    world.func_175718_b(2005, pos, 0);
                }
                return true;
            }
        }
        return false;
    }
    
    private boolean onApplyBonemeal(final ItemStack stack, final World world, final BlockPos pos, final EntityPlayer player, final EnumHand hand, final int radius) {
        final IBlockState state = world.func_180495_p(pos);
        final int hook = ForgeEventFactory.onApplyBonemeal(player, world, pos, state, stack, hand);
        if (hook != 0) {
            return hook > 0;
        }
        boolean used = false;
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        for (int i = x - radius; i <= x + radius; ++i) {
            for (int k = z - radius; k <= z + radius; ++k) {
                final BlockPos pos2 = new BlockPos(i, y, k);
                used |= this.growBlock(world, pos2, world.func_180495_p(pos2));
            }
        }
        if (used) {
            stack.func_190918_g(1);
        }
        return used;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos.func_177972_a(facing), facing, stack)) {
            return EnumActionResult.PASS;
        }
        final int radius = 1 + ItemHelper.getItemDamage(stack);
        if (this.onApplyBonemeal(stack, world, pos, player, hand, radius)) {
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("fertilizer"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        ItemFertilizer.fertilizerBasic = this.addItem(0, "fertilizerBasic");
        ItemFertilizer.fertilizerRich = this.addItem(1, "fertilizerRich");
        ItemFertilizer.fertilizerFlux = this.addItem(2, "fertilizerFlux", EnumRarity.UNCOMMON);
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(ItemFertilizer.fertilizerBasic, 4), new Object[] { "dustWood", "dustWood", "dustSaltpeter", "crystalSlag" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(ItemFertilizer.fertilizerBasic, 16), new Object[] { "dustCharcoal", "dustSaltpeter", "crystalSlag" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(ItemFertilizer.fertilizerRich, 4), new Object[] { "dustWood", "dustWood", "dustSaltpeter", "crystalSlagRich" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(ItemFertilizer.fertilizerRich, 16), new Object[] { "dustCharcoal", "dustSaltpeter", "crystalSlagRich" });
        if (!Loader.isModLoaded("thermalexpansion")) {
            RecipeHelper.addShapelessRecipe(ItemFertilizer.fertilizerRich, new Object[] { ItemFertilizer.fertilizerBasic, new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.WHITE.func_176767_b()) });
            RecipeHelper.addShapelessRecipe(ItemFertilizer.fertilizerFlux, new Object[] { ItemFertilizer.fertilizerRich, "dustRedstone" });
        }
        return true;
    }
}
