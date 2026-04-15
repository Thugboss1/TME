// 
// Decompiled by Procyon v0.6.0
// 

package appeng.worldgen;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import appeng.api.definitions.IMaterials;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Items;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import appeng.util.inv.IInventoryDestination;
import net.minecraft.item.ItemStack;
import appeng.core.worlddata.WorldData;
import appeng.util.InventoryAdaptor;
import net.minecraft.util.EnumFacing;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import appeng.util.Platform;
import appeng.worldgen.meteorite.FalloutSnow;
import appeng.worldgen.meteorite.FalloutCopy;
import appeng.worldgen.meteorite.FalloutSand;
import appeng.worldgen.meteorite.IMeteoriteWorld;
import appeng.api.definitions.IBlocks;
import java.util.function.Consumer;
import net.minecraft.init.Blocks;
import appeng.api.AEApi;
import java.util.HashSet;
import appeng.worldgen.meteorite.Fallout;
import net.minecraft.nbt.NBTTagCompound;
import appeng.worldgen.meteorite.MeteoriteBlockPutter;
import appeng.api.definitions.IBlockDefinition;
import net.minecraft.block.Block;
import java.util.Collection;

public final class MeteoritePlacer
{
    private static final double PRESSES_SPAWN_CHANCE = 0.7;
    private static final int SKYSTONE_SPAWN_LIMIT = 12;
    private final Collection<Block> validSpawn;
    private final Collection<Block> invalidSpawn;
    private final IBlockDefinition skyChestDefinition;
    private final IBlockDefinition skyStoneDefinition;
    private final MeteoriteBlockPutter putter;
    private double meteoriteSize;
    private double realCrater;
    private double squaredMeteoriteSize;
    private double crater;
    private NBTTagCompound settings;
    private Fallout type;
    
    public MeteoritePlacer() {
        this.validSpawn = new HashSet<Block>();
        this.invalidSpawn = new HashSet<Block>();
        this.putter = new MeteoriteBlockPutter();
        this.meteoriteSize = Math.random() * 6.0 + 2.0;
        this.realCrater = this.meteoriteSize * 2.0 + 5.0;
        this.squaredMeteoriteSize = this.meteoriteSize * this.meteoriteSize;
        this.crater = this.realCrater * this.realCrater;
        final IBlocks blocks = AEApi.instance().definitions().blocks();
        this.skyChestDefinition = blocks.skyStoneChest();
        this.skyStoneDefinition = blocks.skyStoneBlock();
        this.validSpawn.add(Blocks.field_150348_b);
        this.validSpawn.add(Blocks.field_150347_e);
        this.validSpawn.add((Block)Blocks.field_150349_c);
        this.validSpawn.add((Block)Blocks.field_150354_m);
        this.validSpawn.add(Blocks.field_150346_d);
        this.validSpawn.add(Blocks.field_150351_n);
        this.validSpawn.add(Blocks.field_150424_aL);
        this.validSpawn.add(Blocks.field_150366_p);
        this.validSpawn.add(Blocks.field_150352_o);
        this.validSpawn.add(Blocks.field_150482_ag);
        this.validSpawn.add(Blocks.field_150450_ax);
        this.validSpawn.add(Blocks.field_150405_ch);
        this.validSpawn.add(Blocks.field_150432_aD);
        this.validSpawn.add(Blocks.field_150433_aE);
        this.validSpawn.add(Blocks.field_150406_ce);
        this.skyStoneDefinition.maybeBlock().ifPresent(this.invalidSpawn::add);
        this.invalidSpawn.add(Blocks.field_150344_f);
        this.invalidSpawn.add((Block)Blocks.field_150454_av);
        this.invalidSpawn.add(Blocks.field_150411_aY);
        this.invalidSpawn.add((Block)Blocks.field_180413_ao);
        this.invalidSpawn.add((Block)Blocks.field_180410_as);
        this.invalidSpawn.add((Block)Blocks.field_180412_aq);
        this.invalidSpawn.add((Block)Blocks.field_180409_at);
        this.invalidSpawn.add((Block)Blocks.field_150454_av);
        this.invalidSpawn.add((Block)Blocks.field_180411_ar);
        this.invalidSpawn.add((Block)Blocks.field_180414_ap);
        this.invalidSpawn.add(Blocks.field_150336_V);
        this.invalidSpawn.add(Blocks.field_150435_aG);
        this.invalidSpawn.add((Block)Blocks.field_150355_j);
        this.invalidSpawn.add(Blocks.field_150364_r);
        this.invalidSpawn.add(Blocks.field_150363_s);
        this.type = new Fallout(this.putter, this.skyStoneDefinition);
    }
    
    boolean spawnMeteorite(final IMeteoriteWorld w, final NBTTagCompound meteoriteBlob) {
        this.settings = meteoriteBlob;
        final int x = this.settings.func_74762_e("x");
        final int y = this.settings.func_74762_e("y");
        final int z = this.settings.func_74762_e("z");
        this.meteoriteSize = this.settings.func_74769_h("real_sizeOfMeteorite");
        this.realCrater = this.settings.func_74769_h("realCrater");
        this.squaredMeteoriteSize = this.settings.func_74769_h("sizeOfMeteorite");
        this.crater = this.settings.func_74769_h("crater");
        final Block blk = Block.func_149729_e(this.settings.func_74762_e("blk"));
        if (blk == Blocks.field_150354_m) {
            this.type = new FalloutSand(w, x, y, z, this.putter, this.skyStoneDefinition);
        }
        else if (blk == Blocks.field_150405_ch) {
            this.type = new FalloutCopy(w, x, y, z, this.putter, this.skyStoneDefinition);
        }
        else if (blk == Blocks.field_150432_aD || blk == Blocks.field_150433_aE) {
            this.type = new FalloutSnow(w, x, y, z, this.putter, this.skyStoneDefinition);
        }
        final int skyMode = this.settings.func_74762_e("skyMode");
        if (skyMode > 10) {
            this.placeCrater(w, x, y, z);
        }
        this.placeMeteorite(w, x, y, z);
        if (skyMode > 3) {
            this.decay(w, x, y, z);
        }
        w.done();
        return true;
    }
    
    private void placeCrater(final IMeteoriteWorld w, final int x, final int y, final int z) {
        final boolean lava = this.settings.func_74767_n("lava");
        final int maxY = 255;
        final int minX = w.minX(x - 200);
        final int maxX = w.maxX(x + 200);
        final int minZ = w.minZ(z - 200);
        final int maxZ = w.maxZ(z + 200);
        for (int j = y - 5; j < 255; ++j) {
            boolean changed = false;
            for (int i = minX; i < maxX; ++i) {
                for (int k = minZ; k < maxZ; ++k) {
                    final double dx = i - x;
                    final double dz = k - z;
                    final double h = y - this.meteoriteSize + 1.0 + this.type.adjustCrater();
                    final double distanceFrom = dx * dx + dz * dz;
                    if (j > h + distanceFrom * 0.02) {
                        if (lava && j < y && w.getBlockState(i, j, k).func_185904_a().func_76220_a()) {
                            if (j > h + distanceFrom * 0.02) {
                                this.putter.put(w, i, j, k, (Block)Blocks.field_150353_l);
                            }
                        }
                        else {
                            changed = (this.putter.put(w, i, j, k, Platform.AIR_BLOCK) || changed);
                        }
                    }
                }
            }
        }
        for (final Object o : w.getWorld().func_72872_a((Class)EntityItem.class, new AxisAlignedBB((double)w.minX(x - 30), (double)(y - 5), (double)w.minZ(z - 30), (double)w.maxX(x + 30), (double)(y + 30), (double)w.maxZ(z + 30)))) {
            final Entity e = (Entity)o;
            e.func_70106_y();
        }
    }
    
    private void placeMeteorite(final IMeteoriteWorld w, final int x, final int y, final int z) {
        this.skyStoneDefinition.maybeBlock().ifPresent(block -> this.placeMeteoriteSkyStone(w, x, y, z, block));
        if (AEConfig.instance().isFeatureEnabled(AEFeature.SPAWN_PRESSES_IN_METEORITES)) {
            this.skyChestDefinition.maybeBlock().ifPresent(block -> this.putter.put(w, x, y, z, block));
            final TileEntity te = w.getTileEntity(x, y, z);
            final InventoryAdaptor ap = InventoryAdaptor.getAdaptor(te, EnumFacing.UP);
            if (ap != null) {
                int primary = Math.max(1, (int)(Math.random() * 4.0));
                if (primary > 3) {
                    primary = 3;
                }
                for (int zz = 0; zz < primary; ++zz) {
                    boolean duplicate;
                    do {
                        duplicate = false;
                        int r;
                        if (Math.random() > 0.7) {
                            r = WorldData.instance().storageData().getNextOrderedValue("presses");
                        }
                        else {
                            r = (int)(Math.random() * 1000.0);
                        }
                        ItemStack toAdd = ItemStack.field_190927_a;
                        final IMaterials materials = AEApi.instance().definitions().materials();
                        switch (r % 4) {
                            case 0: {
                                toAdd = materials.calcProcessorPress().maybeStack(1).orElse(ItemStack.field_190927_a);
                                break;
                            }
                            case 1: {
                                toAdd = materials.engProcessorPress().maybeStack(1).orElse(ItemStack.field_190927_a);
                                break;
                            }
                            case 2: {
                                toAdd = materials.logicProcessorPress().maybeStack(1).orElse(ItemStack.field_190927_a);
                                break;
                            }
                            case 3: {
                                toAdd = materials.siliconPress().maybeStack(1).orElse(ItemStack.field_190927_a);
                                break;
                            }
                        }
                        if (!toAdd.func_190926_b()) {
                            if (ap.simulateRemove(1, toAdd, null).func_190926_b()) {
                                ap.addItems(toAdd);
                            }
                            else {
                                duplicate = true;
                            }
                        }
                    } while (duplicate);
                }
                for (int secondary = Math.max(1, (int)(Math.random() * 3.0)), zz2 = 0; zz2 < secondary; ++zz2) {
                    switch ((int)(Math.random() * 1000.0) % 3) {
                        case 0: {
                            final int amount = (int)(Math.random() * 12.0 + 1.0);
                            this.skyStoneDefinition.maybeStack(amount).ifPresent(ap::addItems);
                            break;
                        }
                        case 1: {
                            final List<ItemStack> possibles = new ArrayList<ItemStack>();
                            possibles.addAll((Collection<? extends ItemStack>)OreDictionary.getOres("nuggetIron"));
                            possibles.addAll((Collection<? extends ItemStack>)OreDictionary.getOres("nuggetCopper"));
                            possibles.addAll((Collection<? extends ItemStack>)OreDictionary.getOres("nuggetTin"));
                            possibles.addAll((Collection<? extends ItemStack>)OreDictionary.getOres("nuggetSilver"));
                            possibles.addAll((Collection<? extends ItemStack>)OreDictionary.getOres("nuggetLead"));
                            possibles.addAll((Collection<? extends ItemStack>)OreDictionary.getOres("nuggetPlatinum"));
                            possibles.addAll((Collection<? extends ItemStack>)OreDictionary.getOres("nuggetNickel"));
                            possibles.addAll((Collection<? extends ItemStack>)OreDictionary.getOres("nuggetAluminium"));
                            possibles.addAll((Collection<? extends ItemStack>)OreDictionary.getOres("nuggetElectrum"));
                            possibles.add(new ItemStack(Items.field_151074_bl));
                            ItemStack nugget = Platform.pickRandom(possibles);
                            if (!nugget.func_190926_b()) {
                                nugget = nugget.func_77946_l();
                                nugget.func_190920_e((int)(Math.random() * 12.0) + 1);
                                ap.addItems(nugget);
                                break;
                            }
                            break;
                        }
                    }
                }
            }
        }
    }
    
    private void placeMeteoriteSkyStone(final IMeteoriteWorld w, final int x, final int y, final int z, final Block block) {
        final int meteorXLength = w.minX(x - 8);
        final int meteorXHeight = w.maxX(x + 8);
        final int meteorZLength = w.minZ(z - 8);
        final int meteorZHeight = w.maxZ(z + 8);
        for (int i = meteorXLength; i < meteorXHeight; ++i) {
            for (int j = y - 8; j < y + 8; ++j) {
                for (int k = meteorZLength; k < meteorZHeight; ++k) {
                    final double dx = i - x;
                    final double dy = j - y;
                    final double dz = k - z;
                    if (dx * dx * 0.7 + dy * dy * ((j > y) ? 1.4 : 0.8) + dz * dz * 0.7 < this.squaredMeteoriteSize) {
                        this.putter.put(w, i, j, k, block);
                    }
                }
            }
        }
    }
    
    private void decay(final IMeteoriteWorld w, final int x, final int y, final int z) {
        double randomShit = 0.0;
        final int meteorXLength = w.minX(x - 30);
        final int meteorXHeight = w.maxX(x + 30);
        final int meteorZLength = w.minZ(z - 30);
        final int meteorZHeight = w.maxZ(z + 30);
        for (int i = meteorXLength; i < meteorXHeight; ++i) {
            for (int k = meteorZLength; k < meteorZHeight; ++k) {
                for (int j = y - 9; j < y + 30; ++j) {
                    Block blk = w.getBlock(i, j, k);
                    if (blk != Blocks.field_150353_l) {
                        if (blk.func_176200_f((IBlockAccess)w.getWorld(), new BlockPos(i, j, k))) {
                            blk = Platform.AIR_BLOCK;
                            final Block blk_b = w.getBlock(i, j + 1, k);
                            if (blk_b != blk) {
                                final IBlockState meta_b = w.getBlockState(i, j + 1, k);
                                w.setBlock(i, j, k, meta_b, 3);
                            }
                            else if (randomShit < 100.0 * this.crater) {
                                final double dx = i - x;
                                final double dy = j - y;
                                final double dz = k - z;
                                final double dist = dx * dx + dy * dy + dz * dz;
                                final Block xf = w.getBlock(i, j - 1, k);
                                if (!xf.func_176200_f((IBlockAccess)w.getWorld(), new BlockPos(i, j - 1, k))) {
                                    final double extraRange = Math.random() * 0.6;
                                    final double height = this.crater * (extraRange + 0.2) - Math.abs(dist - this.crater * 1.7);
                                    if (xf != blk && height > 0.0 && Math.random() > 0.6) {
                                        ++randomShit;
                                        this.type.getRandomFall(w, i, j, k);
                                    }
                                }
                            }
                        }
                        else {
                            final Block blk_b = w.getBlock(i, j + 1, k);
                            if (blk_b == Platform.AIR_BLOCK && Math.random() > 0.4) {
                                final double dx = i - x;
                                final double dy = j - y;
                                final double dz = k - z;
                                if (dx * dx + dy * dy + dz * dz < this.crater * 1.6) {
                                    this.type.getRandomInset(w, i, j, k);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    double getSqDistance(final int x, final int z) {
        final int chunkX = this.settings.func_74762_e("x") - x;
        final int chunkZ = this.settings.func_74762_e("z") - z;
        return chunkX * chunkX + chunkZ * chunkZ;
    }
    
    public boolean spawnMeteorite(final IMeteoriteWorld w, final int x, final int y, final int z) {
        if (!w.isNether()) {
            return false;
        }
        Block blk = w.getBlock(x, y, z);
        if (!this.validSpawn.contains(blk)) {
            return false;
        }
        (this.settings = new NBTTagCompound()).func_74768_a("x", x);
        this.settings.func_74768_a("y", y);
        this.settings.func_74768_a("z", z);
        this.settings.func_74768_a("blk", Block.func_149682_b(blk));
        this.settings.func_74780_a("real_sizeOfMeteorite", this.meteoriteSize);
        this.settings.func_74780_a("realCrater", this.realCrater);
        this.settings.func_74780_a("sizeOfMeteorite", this.squaredMeteoriteSize);
        this.settings.func_74780_a("crater", this.crater);
        this.settings.func_74757_a("lava", Math.random() > 0.9);
        if (blk == Blocks.field_150354_m) {
            this.type = new FalloutSand(w, x, y, z, this.putter, this.skyStoneDefinition);
        }
        else if (blk == Blocks.field_150405_ch) {
            this.type = new FalloutCopy(w, x, y, z, this.putter, this.skyStoneDefinition);
        }
        else if (blk == Blocks.field_150432_aD || blk == Blocks.field_150433_aE) {
            this.type = new FalloutSnow(w, x, y, z, this.putter, this.skyStoneDefinition);
        }
        int realValidBlocks = 0;
        for (int i = x - 6; i < x + 6; ++i) {
            for (int j = y - 6; j < y + 6; ++j) {
                for (int k = z - 6; k < z + 6; ++k) {
                    blk = w.getBlock(i, j, k);
                    if (this.validSpawn.contains(blk)) {
                        ++realValidBlocks;
                    }
                }
            }
        }
        int validBlocks = 0;
        for (int l = x - 15; l < x + 15; ++l) {
            for (int m = y - 15; m < y + 15; ++m) {
                for (int k2 = z - 15; k2 < z + 15; ++k2) {
                    blk = w.getBlock(l, m, k2);
                    if (this.invalidSpawn.contains(blk)) {
                        return false;
                    }
                    if (this.validSpawn.contains(blk)) {
                        ++validBlocks;
                    }
                }
            }
        }
        final int minBlocks = 200;
        if (validBlocks > 200 && realValidBlocks > 80) {
            int skyMode = 0;
            for (int i2 = x - 15; i2 < x + 15; ++i2) {
                for (int j2 = y - 15; j2 < y + 11; ++j2) {
                    for (int k3 = z - 15; k3 < z + 15; ++k3) {
                        if (w.canBlockSeeTheSky(i2, j2, k3)) {
                            ++skyMode;
                        }
                    }
                }
            }
            boolean solid = true;
            for (int j2 = y - 15; j2 < y - 1; ++j2) {
                if (w.getBlock(x, j2, z) == Platform.AIR_BLOCK) {
                    solid = false;
                }
            }
            if (!solid) {
                skyMode = 0;
            }
            if (skyMode > 10) {
                this.placeCrater(w, x, y, z);
            }
            this.placeMeteorite(w, x, y, z);
            if (skyMode > 3) {
                this.decay(w, x, y, z);
            }
            this.settings.func_74768_a("skyMode", skyMode);
            w.done();
            WorldData.instance().spawnData().addNearByMeteorites(w.getWorld().field_73011_w.getDimension(), x >> 4, z >> 4, this.settings);
            return true;
        }
        return false;
    }
    
    NBTTagCompound getSettings() {
        return this.settings;
    }
}
