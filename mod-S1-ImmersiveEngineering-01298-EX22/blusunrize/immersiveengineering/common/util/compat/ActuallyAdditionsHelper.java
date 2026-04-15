// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.IEContent;
import de.ellpeck.actuallyadditions.api.farmer.FarmerResult;
import de.ellpeck.actuallyadditions.api.internal.IFarmer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import de.ellpeck.actuallyadditions.api.farmer.IFarmerBehavior;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import net.minecraft.init.Items;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fluids.Fluid;
import blusunrize.immersiveengineering.api.crafting.SqueezerRecipe;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;

public class ActuallyAdditionsHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
        final Fluid canolaOil = FluidRegistry.getFluid("canolaoil");
        if (canolaOil != null) {
            SqueezerRecipe.addRecipe(new FluidStack(canolaOil, 80), ItemStack.field_190927_a, "cropCanola", 6400);
        }
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
        final Item coffeeSeeds = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("actuallyadditions", "item_coffee_seed"));
        final Item coffeeBeans = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("actuallyadditions", "item_coffee_beans"));
        final Block coffeeBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("actuallyadditions", "block_coffee"));
        if (coffeeSeeds != null && coffeeBeans != null && coffeeBlock != null) {
            BelljarHandler.cropHandler.register(new ItemStack(coffeeSeeds), new ItemStack[] { new ItemStack(coffeeBeans, 3), new ItemStack(coffeeSeeds) }, new ItemStack(Blocks.field_150346_d), coffeeBlock.func_176223_P());
        }
        final Item riceSeeds = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("actuallyadditions", "item_rice_seed"));
        final Item food = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("actuallyadditions", "item_food"));
        final Block riceBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("actuallyadditions", "block_rice"));
        if (riceSeeds != null && food != null && riceBlock != null) {
            BelljarHandler.cropHandler.register(new ItemStack(riceSeeds), new ItemStack[] { new ItemStack(food, 2, 16), new ItemStack(riceSeeds) }, new ItemStack(Blocks.field_150346_d), riceBlock.func_176223_P());
        }
        final Item canolaSeeds = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("actuallyadditions", "item_canola_seed"));
        final Item misc = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("actuallyadditions", "item_misc"));
        final Block canolaBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("actuallyadditions", "block_canola"));
        if (canolaSeeds != null && misc != null && canolaBlock != null) {
            BelljarHandler.cropHandler.register(new ItemStack(canolaSeeds), new ItemStack[] { new ItemStack(misc, 3, 13), new ItemStack(canolaSeeds) }, new ItemStack(Blocks.field_150346_d), canolaBlock.func_176223_P());
        }
        final Item flaxSeeds = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("actuallyadditions", "item_flax_seed"));
        final Block flaxBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("actuallyadditions", "block_flax"));
        if (flaxSeeds != null && flaxBlock != null) {
            BelljarHandler.cropHandler.register(new ItemStack(flaxSeeds), new ItemStack[] { new ItemStack(Items.field_151007_F, 4), new ItemStack(flaxSeeds) }, new ItemStack(Blocks.field_150346_d), flaxBlock.func_176223_P());
        }
        final Item fertilizer = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("actuallyadditions", "item_fertilizer"));
        if (fertilizer != null) {
            BelljarHandler.registerBasicItemFertilizer(new ItemStack(fertilizer), 1.25f);
        }
        ActuallyAdditionsAPI.addFarmerBehavior((IFarmerBehavior)new HempFarmBehavior());
    }
    
    private static class HempFarmBehavior implements IFarmerBehavior
    {
        public FarmerResult tryPlantSeed(final ItemStack seed, final World world, final BlockPos pos, final IFarmer farmer) {
            final int use = 250;
            if (farmer.getEnergy() < use || seed.func_77973_b() != IEContent.itemSeeds) {
                return FarmerResult.FAIL;
            }
            if (IEContent.blockCrop.func_176196_c(world, pos)) {
                world.func_180501_a(pos, IEContent.blockCrop.func_176223_P(), 2);
                farmer.extractEnergy(use);
                return FarmerResult.SUCCESS;
            }
            return FarmerResult.STOP_PROCESSING;
        }
        
        public FarmerResult tryHarvestPlant(final World world, final BlockPos pos, final IFarmer farmer) {
            final int use = 250;
            if (farmer.getEnergy() >= use) {
                final IBlockState state = world.func_180495_p(pos);
                final BlockPos up = pos.func_177984_a();
                final IBlockState stateUp = world.func_180495_p(up);
                if (IEContent.blockCrop == state.func_177230_c() && state.func_177230_c().func_176201_c(state) == 4 && stateUp.func_177230_c() == IEContent.blockCrop) {
                    final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    stateUp.func_177230_c().getDrops((NonNullList)drops, (IBlockAccess)world, up, stateUp, 0);
                    final NonNullList<ItemStack> seeds = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    for (final ItemStack stack : drops) {
                        if (stack.func_77973_b() == IEContent.itemSeeds) {
                            seeds.add((Object)new ItemStack((Item)IEContent.itemSeeds));
                            stack.func_190918_g(1);
                        }
                    }
                    if (!seeds.isEmpty() && farmer.canAddToSeeds((List)seeds)) {
                        farmer.addToSeeds((List)seeds);
                        seeds.clear();
                    }
                    if (!seeds.isEmpty()) {
                        drops.addAll((Collection)seeds);
                    }
                    if (!drops.isEmpty() && farmer.canAddToOutput((List)drops)) {
                        if (IEContent.blockCrop == stateUp.func_177230_c()) {
                            world.func_175718_b(2001, up, Block.func_176210_f(state));
                            world.func_175698_g(up);
                        }
                        farmer.extractEnergy(use);
                        farmer.addToOutput((List)drops);
                    }
                    return FarmerResult.SUCCESS;
                }
            }
            return FarmerResult.FAIL;
        }
        
        public int getPriority() {
            return 10;
        }
    }
}
