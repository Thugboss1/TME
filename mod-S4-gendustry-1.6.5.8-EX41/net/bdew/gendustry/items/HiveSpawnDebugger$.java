// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items;

import net.bdew.gendustry.custom.CustomHives$;
import net.minecraft.util.text.ITextComponent;
import scala.collection.Seq;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import net.bdew.lib.helpers.ChatHelper$;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import scala.Option;
import net.minecraft.world.biome.Biome;
import net.bdew.gendustry.custom.hives.HiveSpawnCondition;
import scala.collection.mutable.StringBuilder;
import scala.Function1;
import forestry.api.core.EnumTemperature;
import forestry.api.core.EnumHumidity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.bdew.gendustry.custom.hives.HiveDescription;
import net.bdew.lib.items.BaseItem;

public final class HiveSpawnDebugger$ extends BaseItem
{
    public static final HiveSpawnDebugger$ MODULE$;
    
    static {
        new HiveSpawnDebugger$();
    }
    
    public HiveSpawnDebugger.CheckResult checkSpawnLocation(final HiveDescription hive, final World world, final BlockPos pos) {
        final Biome biome = world.func_180494_b(pos);
        HiveSpawnDebugger.CheckResult checkResult;
        if (hive.isGoodBiome(biome)) {
            if (hive.isGoodHumidity(EnumHumidity.getFromValue(biome.func_76727_i()))) {
                if (hive.isGoodTemperature(EnumTemperature.getFromValue(biome.func_180626_a(pos)))) {
                    if (pos.func_177956_o() > hive.yMax() || pos.func_177956_o() < hive.yMin()) {
                        checkResult = new HiveSpawnDebugger.CheckResultFailed("Incorrect Y level");
                    }
                    else {
                        final Option failed = hive.conditions().find((Function1)new HiveSpawnDebugger$$anonfun.HiveSpawnDebugger$$anonfun$1(world, pos));
                        checkResult = (failed.isDefined() ? new HiveSpawnDebugger.CheckResultFailed(new StringBuilder().append((Object)"Condition failed: ").append((Object)((HiveSpawnCondition)failed.get()).getDescription()).toString()) : new HiveSpawnDebugger.CheckResultSuccess());
                    }
                }
                else {
                    checkResult = new HiveSpawnDebugger.CheckResultFailed("Wrong Temperature");
                }
            }
            else {
                checkResult = new HiveSpawnDebugger.CheckResultFailed("Wrong Humidity");
            }
        }
        else {
            checkResult = new HiveSpawnDebugger.CheckResultFailed("Wrong Biome");
        }
        return checkResult;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            player.func_145747_a((ITextComponent)ChatHelper$.MODULE$.str2chat(new StringOps(Predef$.MODULE$.augmentString(" ==== Checking Spawn At (%s) ===")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { pos }))));
            CustomHives$.MODULE$.hives().withFilter((Function1)new HiveSpawnDebugger$$anonfun$onItemUse.HiveSpawnDebugger$$anonfun$onItemUse$1()).foreach((Function1)new HiveSpawnDebugger$$anonfun$onItemUse.HiveSpawnDebugger$$anonfun$onItemUse$2(player, world, pos, facing));
        }
        return EnumActionResult.SUCCESS;
    }
    
    private HiveSpawnDebugger$() {
        super("hive_spawn_debugger");
        MODULE$ = this;
    }
}
