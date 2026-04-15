// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.tests;

import net.minecraft.init.Blocks;
import de.teamlapen.vampirism.blocks.BlockCastleBlock;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockWeaponTable;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.fluids.BloodHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import java.lang.reflect.Field;
import de.teamlapen.vampirism.VampirismMod;
import java.lang.reflect.Modifier;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.core.ModSounds;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.core.ModItems;
import de.teamlapen.vampirism.core.ModFluids;
import de.teamlapen.vampirism.core.ModEntities;
import de.teamlapen.vampirism.core.ModEnchantments;
import de.teamlapen.vampirism.core.ModBlocks;
import de.teamlapen.vampirism.core.ModBiomes;
import java.util.concurrent.TimeUnit;
import com.google.common.base.Stopwatch;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.world.GameType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class Tests
{
    public static void runTests(final World world, final EntityPlayer player) {
        sendMsg(player, "Starting tests");
        log("Clearing area", new Object[0]);
        clearArea(world);
        final boolean wasCreative = player.func_184812_l_();
        player.func_71033_a(GameType.SURVIVAL);
        player.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 40, 100));
        player.func_184595_k(0.0, 5.0, 0.0);
        final TestInfo info = new TestInfo(world, player, new BlockPos(-20, 2, -20), "BloodFluidHandler");
        runTest(Tests::bloodFluidHandler, info);
        runTest(Tests::blockWeaponTableFluids, info.next("BlockWeaponTableFluids"));
        runLightTest(Tests::checkObjectHolders, "Object holders", player);
        log("Finished tests -> teleporting player", new Object[0]);
        player.func_184595_k(0.0, 5.0, 0.0);
        if (wasCreative) {
            player.func_71033_a(GameType.CREATIVE);
        }
        sendMsg(player, "Finished tests");
    }
    
    private static void runTest(final Tester tester, final TestInfo info) {
        boolean result;
        try {
            result = tester.run(info);
        }
        catch (final Throwable t) {
            log(info.name + " failed with exception %s", t);
            result = false;
        }
        sendMsg(info.player, info.name + " test " + (result ? "§2was successful§r" : "§4failed§r"));
    }
    
    private static void runLightTest(final LightTester tester, final String name, @Nullable final EntityPlayer player) {
        boolean result;
        try {
            result = tester.run();
        }
        catch (final Throwable t) {
            log(name + " failed with exception %s", t);
            result = false;
        }
        if (player != null) {
            sendMsg(player, name + " test " + (result ? "§2was successful§r" : "§4failed§r"));
        }
        else {
            log(name + "test " + (result ? "was successful" : "failed"), new Object[0]);
        }
    }
    
    public static void runBackgroundTests() {
        log("Running background tests", new Object[0]);
        final Stopwatch w = Stopwatch.createStarted();
        runLightTest(Tests::checkObjectHolders, "Object holders", null);
        log("Finished background tests after %s ms", w.stop().elapsed(TimeUnit.MILLISECONDS));
    }
    
    private static boolean checkObjectHolders() {
        boolean failed = !checkObjectHolders(ModBiomes.class);
        failed |= !checkObjectHolders(ModBlocks.class);
        failed |= !checkObjectHolders(ModEnchantments.class);
        failed |= !checkObjectHolders(ModEntities.class);
        failed |= !checkObjectHolders(ModFluids.class);
        failed |= !checkObjectHolders(ModItems.class);
        failed |= !checkObjectHolders(ModPotions.class);
        failed |= !checkObjectHolders(ModSounds.class);
        return !failed;
    }
    
    private static boolean checkObjectHolders(@Nonnull final Class clazz) {
        boolean failed = false;
        for (final Field f : clazz.getFields()) {
            final int mods = f.getModifiers();
            final boolean isMatch = Modifier.isPublic(mods) && Modifier.isStatic(mods) && Modifier.isFinal(mods);
            if (isMatch) {
                try {
                    if (f.get(null) == null) {
                        log("Field %s in class %s is null", f.getName(), clazz.getName());
                        failed = true;
                    }
                }
                catch (final IllegalAccessException e) {
                    VampirismMod.log.e("TEST", e, "Failed to check fields of class %s", clazz.getName());
                    return false;
                }
            }
        }
        return !failed;
    }
    
    private static boolean bloodFluidHandler(final TestInfo info) {
        info.world.func_175656_a(info.pos, ModBlocks.blood_container.func_176223_P());
        final TileEntity t = info.world.func_175625_s(info.pos);
        final IFluidHandler handler = (IFluidHandler)t.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.func_176741_a(info.world.field_73012_v));
        handler.fill(new FluidStack(ModFluids.blood, 10000000), true);
        final int blood = BloodHelper.getBlood(handler);
        assert blood > 0 : "Could not fill blood container";
        ItemStack bloodBottle1 = new ItemStack((Item)ModItems.blood_bottle);
        ItemStack bloodBottle2 = new ItemStack((Item)ModItems.blood_bottle);
        final FluidActionResult result1 = FluidUtil.tryFillContainer(bloodBottle1, handler, Integer.MAX_VALUE, (EntityPlayer)null, true);
        assert result1.isSuccess() : "Transaction 1 failed";
        bloodBottle1 = result1.getResult();
        final FluidActionResult result2 = FluidUtil.tryFillContainer(bloodBottle2, handler, Integer.MAX_VALUE, (EntityPlayer)null, true);
        assert result2.isSuccess() : "Transaction 2 failed";
        bloodBottle2 = result2.getResult();
        assert BloodHelper.getBlood(handler) < blood : "Failed to drain from container into bottles";
        final FluidActionResult result3 = FluidUtil.tryEmptyContainer(bloodBottle1, handler, Integer.MAX_VALUE, (EntityPlayer)null, true);
        assert result3.isSuccess() : "Transaction 3 failed";
        bloodBottle1 = result3.getResult();
        final FluidActionResult result4 = FluidUtil.tryEmptyContainer(bloodBottle2, handler, Integer.MAX_VALUE, (EntityPlayer)null, true);
        assert result4.isSuccess() : "Transaction 4 failed";
        bloodBottle2 = result4.getResult();
        log("%d %d", BloodHelper.getBlood(handler), blood);
        assert BloodHelper.getBlood(handler) == blood : "Lost blood somewhere";
        return true;
    }
    
    private static boolean blockWeaponTableFluids(final TestInfo info) {
        info.world.func_175656_a(info.pos, ModBlocks.weapon_table.func_176223_P());
        info.player.func_184611_a(info.player.func_184600_cs(), new ItemStack(Items.field_151129_at));
        IBlockState block = info.world.func_180495_p(info.pos);
        block.func_177230_c().func_180639_a(info.world, info.pos, block, info.player, info.player.func_184600_cs(), EnumFacing.func_176741_a(info.world.field_73012_v), 0.0f, 0.0f, 0.0f);
        block = info.world.func_180495_p(info.pos);
        assert info.player.func_184586_b(info.player.func_184600_cs()).func_77973_b().equals(Items.field_151133_ar) : "Incorrect Fluid Container Handling";
        log("Block lava level: %s", block.func_177229_b((IProperty)BlockWeaponTable.LAVA));
        assert (int)block.func_177229_b((IProperty)BlockWeaponTable.LAVA) * 200 == 1000 : "Incorrect Fluid Transaction";
        return true;
    }
    
    private static void log(final String msg, final Object... format) {
        VampirismMod.log.w("TEST", msg, format);
    }
    
    private static void sendMsg(final EntityPlayer player, final String msg) {
        player.func_145747_a((ITextComponent)new TextComponentString("§1[V-TEST]§r " + msg));
    }
    
    private static void clearArea(final World world) {
        for (int x = -21; x < 22; ++x) {
            for (int y = 1; y < 22; ++y) {
                for (int z = -21; z < 22; ++z) {
                    final IBlockState s = (y == 1 || x == -21 || x == 21 || z == -21 || z == 21 || y == 21) ? ModBlocks.castle_block.func_176223_P().func_177226_a((IProperty)BlockCastleBlock.VARIANT, (Comparable)BlockCastleBlock.EnumType.DARK_STONE) : Blocks.field_150350_a.func_176223_P();
                    world.func_175656_a(new BlockPos(x, y, z), s);
                }
            }
        }
    }
    
    private static class TestInfo
    {
        final World world;
        final EntityPlayer player;
        BlockPos pos;
        String name;
        
        private TestInfo(final World world, final EntityPlayer player, final BlockPos pos, final String name) {
            this.world = world;
            this.player = player;
            this.pos = pos;
            this.name = name;
        }
        
        private TestInfo next(final String name) {
            int x = this.pos.func_177958_n();
            int z = this.pos.func_177952_p();
            x += 5;
            if (x > 20) {
                x = -20;
                z += 5;
                if (z > 20) {
                    throw new IllegalStateException("Not enough room -> Too many tests");
                }
            }
            this.pos = new BlockPos(x, this.pos.func_177956_o(), z);
            this.name = name;
            return this;
        }
    }
    
    @FunctionalInterface
    private interface LightTester
    {
        Boolean run() throws Throwable;
    }
    
    @FunctionalInterface
    private interface Tester
    {
        Boolean run(final TestInfo p0) throws Throwable;
    }
}
