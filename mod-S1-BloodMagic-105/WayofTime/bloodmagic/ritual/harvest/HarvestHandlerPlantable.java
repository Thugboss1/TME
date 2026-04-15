// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.harvest;

import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import WayofTime.bloodmagic.util.BMLog;
import net.minecraft.block.BlockCrops;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.Loader;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraftforge.common.IPlantable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;

public class HarvestHandlerPlantable implements IHarvestHandler
{
    public HarvestHandlerPlantable() {
        HarvestRegistry.registerStandardCrop(Blocks.field_150459_bM, 7);
        HarvestRegistry.registerStandardCrop(Blocks.field_150464_aj, 7);
        HarvestRegistry.registerStandardCrop(Blocks.field_150469_bN, 7);
        HarvestRegistry.registerStandardCrop(Blocks.field_185773_cZ, 3);
        HarvestRegistry.registerStandardCrop(Blocks.field_150388_bm, 3);
        addThirdPartyCrop("actuallyadditions", "blockFlax", 7);
        addThirdPartyCrop("actuallyadditions", "blockCanola", 7);
        addThirdPartyCrop("actuallyadditions", "blockRice", 7);
        addThirdPartyCrop("extrautils2", "redorchid", 6);
        addThirdPartyCrop("extrautils2", "enderlily", 7);
        addThirdPartyCrop("roots", "moonglow", 7);
        addThirdPartyCrop("roots", "terra_moss", 7);
        addThirdPartyCrop("roots", "pereskia", 7);
        addThirdPartyCrop("roots", "wildroot", 7);
        addThirdPartyCrop("roots", "aubergine", 7);
        addThirdPartyCrop("roots", "spirit_herb", 7);
        addPamCrops();
    }
    
    @Override
    public boolean harvest(final World world, final BlockPos pos, final IBlockState state, final List<ItemStack> drops) {
        final NonNullList<ItemStack> blockDrops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        state.func_177230_c().getDrops((NonNullList)blockDrops, (IBlockAccess)world, pos, state, 0);
        boolean foundSeed = false;
        for (final ItemStack stack : blockDrops) {
            if (stack.func_190926_b()) {
                continue;
            }
            if (stack.func_77973_b() instanceof IPlantable) {
                stack.func_190918_g(1);
                foundSeed = true;
                break;
            }
        }
        if (foundSeed) {
            world.func_175656_a(pos, state.func_177230_c().func_176223_P());
            world.func_175718_b(2001, pos, Block.func_176210_f(state));
            for (final ItemStack stack : blockDrops) {
                if (stack.func_190926_b()) {
                    continue;
                }
                drops.add(stack);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public boolean test(final World world, final BlockPos pos, final IBlockState state) {
        return HarvestRegistry.getStandardCrops().containsKey(state.func_177230_c()) && state.func_177230_c().func_176201_c(state) == HarvestRegistry.getStandardCrops().get(state.func_177230_c());
    }
    
    private static void addThirdPartyCrop(final String modid, final String regName, final int matureMeta) {
        if (!Loader.isModLoaded(modid)) {
            return;
        }
        final Block block = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(modid, regName));
        if (block != null && block != Blocks.field_150350_a) {
            HarvestRegistry.registerStandardCrop(block, matureMeta);
        }
    }
    
    private static void addPamCrops() {
        if (!Loader.isModLoaded("harvestcraft")) {
            return;
        }
        try {
            final Class<?> pamRegistry = Class.forName("com.pam.harvestcraft.blocks.CropRegistry");
            final Field names = pamRegistry.getDeclaredField("cropNames");
            final Method getCrop = pamRegistry.getMethod("getCrop", String.class);
            for (final String name : (String[])names.get(null)) {
                final BlockCrops crop = (BlockCrops)getCrop.invoke(null, name);
                HarvestRegistry.registerStandardCrop((Block)crop, crop.func_185526_g());
            }
        }
        catch (final ClassNotFoundException e) {
            BMLog.DEFAULT.error("HarvestCraft integration cancelled; unable to find registry class", new Object[0]);
        }
        catch (final NoSuchMethodException | NoSuchFieldException e2) {
            BMLog.DEFAULT.error("HarvestCraft integration cancelled; unable to find crop name mapper", new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException e2) {
            BMLog.DEFAULT.error("HarvestCraft integration cancelled; crop name lookup broke", new Object[0]);
        }
    }
}
