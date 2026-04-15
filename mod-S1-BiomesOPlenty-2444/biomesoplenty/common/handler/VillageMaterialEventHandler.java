// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockPlanks;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.block.BlockStairs;
import net.minecraft.util.EnumFacing;
import biomesoplenty.common.block.BlockBOPLog;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLog;
import net.minecraftforge.fml.common.eventhandler.Event;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.block.BlockBOPPlanks;
import net.minecraft.init.Blocks;
import biomesoplenty.api.biome.BOPBiomes;
import net.minecraftforge.event.terraingen.BiomeEvent;

public class VillageMaterialEventHandler
{
    @SubscribeEvent
    public void getVillageBlockID(final BiomeEvent.GetVillageBlockID event) {
        if (BOPBiomes.brushland.isPresent() && event.getBiome() == BOPBiomes.brushland.get()) {
            if (event.getOriginal().func_177230_c() == Blocks.field_150344_f) {
                event.setReplacement(BlockBOPPlanks.paging.getVariantState(BOPWoods.EBONY));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150364_r || event.getOriginal().func_177230_c() == Blocks.field_150363_s) {
                final BlockLog.EnumAxis axis = (BlockLog.EnumAxis)event.getOriginal().func_177229_b((IProperty)BlockLog.field_176299_a);
                event.setReplacement(BlockBOPLog.paging.getVariantState(BOPWoods.EBONY).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)axis));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150347_e) {
                event.setReplacement(BlockBOPLog.paging.getVariantState(BOPWoods.EBONY).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150476_ad) {
                final EnumFacing facing = (EnumFacing)event.getOriginal().func_177229_b((IProperty)BlockStairs.field_176309_a);
                event.setReplacement(BOPBlocks.ebony_stairs.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)facing));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_180407_aO) {
                event.setReplacement(BOPBlocks.ebony_fence.func_176223_P());
                event.setResult(Event.Result.DENY);
            }
        }
        if (BOPBiomes.coniferous_forest.isPresent() && event.getBiome() == BOPBiomes.coniferous_forest.get()) {
            if (event.getOriginal().func_177230_c() == Blocks.field_150344_f) {
                event.setReplacement(BlockBOPPlanks.paging.getVariantState(BOPWoods.FIR));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150364_r || event.getOriginal().func_177230_c() == Blocks.field_150363_s) {
                final BlockLog.EnumAxis axis = (BlockLog.EnumAxis)event.getOriginal().func_177229_b((IProperty)BlockLog.field_176299_a);
                event.setReplacement(BlockBOPLog.paging.getVariantState(BOPWoods.FIR).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)axis));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150347_e) {
                event.setReplacement(BlockBOPLog.paging.getVariantState(BOPWoods.FIR).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150476_ad) {
                final EnumFacing facing = (EnumFacing)event.getOriginal().func_177229_b((IProperty)BlockStairs.field_176309_a);
                event.setReplacement(BOPBlocks.fir_stairs.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)facing));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_180407_aO) {
                event.setReplacement(BOPBlocks.fir_fence.func_176223_P());
                event.setResult(Event.Result.DENY);
            }
        }
        if (BOPBiomes.grove.isPresent() && event.getBiome() == BOPBiomes.grove.get()) {
            if (event.getOriginal().func_177230_c() == Blocks.field_150344_f) {
                event.setReplacement(Blocks.field_150344_f.func_176223_P().func_177226_a((IProperty)BlockPlanks.field_176383_a, (Comparable)BlockPlanks.EnumType.DARK_OAK));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150364_r || event.getOriginal().func_177230_c() == Blocks.field_150363_s) {
                final BlockLog.EnumAxis axis = (BlockLog.EnumAxis)event.getOriginal().func_177229_b((IProperty)BlockLog.field_176299_a);
                event.setReplacement(Blocks.field_150363_s.func_176223_P().func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)BlockPlanks.EnumType.DARK_OAK).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)axis));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150347_e) {
                event.setReplacement(Blocks.field_150363_s.func_176223_P().func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)BlockPlanks.EnumType.DARK_OAK).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150476_ad) {
                final EnumFacing facing = (EnumFacing)event.getOriginal().func_177229_b((IProperty)BlockStairs.field_176309_a);
                event.setReplacement(Blocks.field_150401_cl.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)facing));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_180407_aO) {
                event.setReplacement(Blocks.field_180406_aS.func_176223_P());
                event.setResult(Event.Result.DENY);
            }
        }
        if (BOPBiomes.lush_desert.isPresent() && event.getBiome() == BOPBiomes.lush_desert.get()) {
            if (event.getOriginal().func_177230_c() == Blocks.field_150344_f) {
                event.setReplacement(Blocks.field_150344_f.func_176223_P().func_177226_a((IProperty)BlockPlanks.field_176383_a, (Comparable)BlockPlanks.EnumType.ACACIA));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150364_r || event.getOriginal().func_177230_c() == Blocks.field_150363_s) {
                final BlockLog.EnumAxis axis = (BlockLog.EnumAxis)event.getOriginal().func_177229_b((IProperty)BlockLog.field_176299_a);
                event.setReplacement(Blocks.field_150363_s.func_176223_P().func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)BlockPlanks.EnumType.ACACIA).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)axis));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150476_ad) {
                final EnumFacing facing = (EnumFacing)event.getOriginal().func_177229_b((IProperty)BlockStairs.field_176309_a);
                event.setReplacement(Blocks.field_150400_ck.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)facing));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_180407_aO) {
                event.setReplacement(Blocks.field_180405_aT.func_176223_P());
                event.setResult(Event.Result.DENY);
            }
        }
        if (BOPBiomes.meadow.isPresent() && event.getBiome() == BOPBiomes.meadow.get()) {
            if (event.getOriginal().func_177230_c() == Blocks.field_150344_f) {
                event.setReplacement(Blocks.field_150344_f.func_176223_P().func_177226_a((IProperty)BlockPlanks.field_176383_a, (Comparable)BlockPlanks.EnumType.SPRUCE));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150364_r || event.getOriginal().func_177230_c() == Blocks.field_150363_s) {
                final BlockLog.EnumAxis axis = (BlockLog.EnumAxis)event.getOriginal().func_177229_b((IProperty)BlockLog.field_176299_a);
                event.setReplacement(Blocks.field_150364_r.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)BlockPlanks.EnumType.SPRUCE).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)axis));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150476_ad) {
                final EnumFacing facing = (EnumFacing)event.getOriginal().func_177229_b((IProperty)BlockStairs.field_176309_a);
                event.setReplacement(Blocks.field_150485_bF.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)facing));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_180407_aO) {
                event.setReplacement(Blocks.field_180408_aP.func_176223_P());
                event.setResult(Event.Result.DENY);
            }
        }
        if (BOPBiomes.outback.isPresent() && event.getBiome() == BOPBiomes.outback.get()) {
            if (event.getOriginal().func_177230_c() == Blocks.field_150344_f) {
                event.setReplacement(Blocks.field_150344_f.func_176223_P().func_177226_a((IProperty)BlockPlanks.field_176383_a, (Comparable)BlockPlanks.EnumType.ACACIA));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150364_r || event.getOriginal().func_177230_c() == Blocks.field_150363_s) {
                final BlockLog.EnumAxis axis = (BlockLog.EnumAxis)event.getOriginal().func_177229_b((IProperty)BlockLog.field_176299_a);
                event.setReplacement(Blocks.field_150363_s.func_176223_P().func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)BlockPlanks.EnumType.ACACIA).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)axis));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150347_e) {
                event.setReplacement(Blocks.field_150363_s.func_176223_P().func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)BlockPlanks.EnumType.ACACIA).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_150476_ad) {
                final EnumFacing facing = (EnumFacing)event.getOriginal().func_177229_b((IProperty)BlockStairs.field_176309_a);
                event.setReplacement(Blocks.field_150400_ck.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)facing));
                event.setResult(Event.Result.DENY);
            }
            if (event.getOriginal().func_177230_c() == Blocks.field_180407_aO) {
                event.setReplacement(Blocks.field_180405_aT.func_176223_P());
                event.setResult(Event.Result.DENY);
            }
        }
    }
}
