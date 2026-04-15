// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.Blocks;
import com.google.common.collect.HashBiMap;
import java.util.concurrent.Callable;
import net.minecraft.world.World;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.crash.CrashReport;

public class CrashHelper
{
    static final int range = 3;
    static final char[] validLetters;
    static final char[] metaLetters;
    
    public static CrashReport makeDetailedCrashReport(final Throwable throwable, final String message, final Object caller, final Object... curState) {
        final CrashReport crashReport = CrashReport.func_85055_a(throwable, message);
        crashReport.func_85058_a("Calling Thread").func_71507_a("Name", () -> Thread.currentThread().getName());
        if (caller != null) {
            addCallSection(caller, crashReport, "Calling Object");
        }
        for (int i = 0; i < curState.length; i += 2) {
            final Object o = curState[i + 1];
            addCallSection(o, crashReport, "Additional - " + curState[i]);
        }
        return crashReport;
    }
    
    public static CrashReport addSurroundingDetails(final CrashReport report, final String sectionName, final TileEntity tile) {
        if (tile == null) {
            final CrashReportCategory cat = report.func_85058_a("Surroundings" + ((sectionName == null) ? "" : sectionName));
            cat.func_71507_a("Tile?", (Object)"Null");
            return report;
        }
        return addSurroundingDetails(report, sectionName, tile.func_145831_w(), tile.func_174877_v().func_177958_n(), tile.func_174877_v().func_177956_o(), tile.func_174877_v().func_177952_p());
    }
    
    public static CrashReport addSurroundingDetails(final CrashReport report, final String sectionName, final World world, final int x, final int y, final int z) {
        final CrashReportCategory cat = report.func_85058_a("Surroundings" + ((sectionName == null) ? "" : sectionName));
        if (world == null) {
            cat.func_71507_a("World", (Object)"Null");
            cat.func_71507_a("Pos", (Object)(x + "," + y + "," + z));
            return report;
        }
        cat.func_71507_a("Dim", () -> String.valueOf(world.field_73011_w.getDimension()));
        cat.func_71507_a("Dim_Name", () -> "" + world.field_73011_w.func_186058_p().func_186065_b());
        cat.func_71507_a("Pos", (Object)(x + "," + y + "," + z));
        cat.func_71507_a("NeighbourBlocks", (Object)new Callable<String>() {
            @Override
            public String call() throws Exception {
                final HashBiMap<Block, String> map = (HashBiMap<Block, String>)HashBiMap.create();
                map.put((Object)Blocks.field_150350_a, (Object)" ");
                final StringBuilder builder = new StringBuilder("\n\n");
                for (int dy = -3; dy <= 3; ++dy) {
                    for (int dx = -3; dx <= 3; ++dx) {
                        builder.append("\t\t");
                        if (dx == -3) {
                            builder.append("dy = ").append(dy);
                        }
                        else {
                            builder.append("\t");
                        }
                        builder.append("[ ");
                        for (int dz = -3; dz <= 3; ++dz) {
                            final int x2 = x + dx;
                            final int y2 = y + dy;
                            final int z2 = z + dz;
                            if (world.func_175667_e(new BlockPos(x2, y2, z2))) {
                                final IBlockState state = world.func_180495_p(new BlockPos(x2, y2, z2));
                                final Block block = state.func_177230_c();
                                builder.append(this.getNameForObject(block, map));
                                final int meta = block.func_176201_c(state);
                                if (meta < 0 || meta > 15) {
                                    builder.append('!');
                                }
                                else if (meta == 0 && block == Blocks.field_150350_a) {
                                    builder.append(' ');
                                }
                                else {
                                    builder.append(CrashHelper.metaLetters[meta]);
                                }
                            }
                            else {
                                map.put((Object)null, (Object)"X");
                                builder.append("XX");
                            }
                            builder.append(" ");
                        }
                        builder.append(']').append('\n');
                    }
                    builder.append('\n');
                }
                for (final Map.Entry<Block, String> entry : map.entrySet()) {
                    builder.append("\t\t'");
                    builder.append(entry.getValue());
                    builder.append("': ");
                    final Block block2 = entry.getKey();
                    if (block2 == null) {
                        builder.append("No Block Present");
                    }
                    else {
                        builder.append(Block.field_149771_c.func_177774_c((Object)block2));
                    }
                    builder.append('\n');
                }
                return builder.toString();
            }
            
            public String getNameForObject(final Block block, final HashBiMap<Block, String> map) {
                String s = (String)map.get((Object)block);
                if (s != null) {
                    return s;
                }
                String name = ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)block)).toString();
                if (name != null && name.length() > 0) {
                    final int i = name.indexOf(58);
                    if (i >= 0) {
                        name = name.substring(i + 1, name.length());
                    }
                    final String t = name.substring(0, 1).toUpperCase();
                    if (!map.containsValue((Object)t)) {
                        map.put((Object)block, (Object)t);
                        return t;
                    }
                    for (final char c : name.toCharArray()) {
                        if (Character.isUpperCase(c) && !map.containsValue((Object)String.valueOf(c))) {
                            map.put((Object)block, (Object)String.valueOf(c));
                            return String.valueOf(c);
                        }
                    }
                    for (final char c : name.toCharArray()) {
                        if (!map.containsValue((Object)String.valueOf(c))) {
                            map.put((Object)block, (Object)String.valueOf(c));
                            return String.valueOf(c);
                        }
                    }
                }
                for (final char c2 : CrashHelper.validLetters) {
                    if (!map.containsValue((Object)String.valueOf(c2))) {
                        map.put((Object)block, (Object)String.valueOf(c2));
                        return String.valueOf(c2);
                    }
                }
                s = "#" + map.size();
                map.put((Object)block, (Object)s);
                return s;
            }
        });
        return report;
    }
    
    public static void addCallSection(final Object object, final CrashReport crashReport, final String sectionName) {
        final CrashReportCategory category = crashReport.func_85058_a(sectionName);
        if (object == null) {
            category.func_71507_a("Null?", (Object)"Null");
            return;
        }
        if (object instanceof Enum) {
            category.func_71507_a("Value", (Object)(object.toString() + " . " + ((Enum)object).ordinal()));
            return;
        }
        if (object instanceof Throwable) {
            category.func_71499_a("Throwable", (Throwable)object);
            return;
        }
        category.func_71507_a("Class", () -> object.getClass().getName());
        category.func_71507_a("ToString", (Object)object::toString);
        if (object instanceof TileEntity) {
            final TileEntity tile = (TileEntity)object;
            tile.func_145828_a(category);
            category.func_71507_a("Tile Pos", () -> String.format("%d,%d,%d", tile.func_174877_v().func_177958_n(), tile.func_174877_v().func_177956_o(), tile.func_174877_v().func_177952_p()));
            category.func_71507_a("Tile NBT", () -> {
                final NBTTagCompound tag = new NBTTagCompound();
                tile.func_189515_b(tag);
                return tag.toString();
            });
        }
    }
    
    public static void addInventoryContents(final CrashReport report, final String categoryName, final IItemHandler inv) {
        final CrashReportCategory category = report.func_85058_a(categoryName);
        if (inv == null) {
            category.func_71507_a("Null?", (Object)"Null");
            return;
        }
        category.func_71507_a("InventoryContents", () -> {
            final StringBuilder builder = new StringBuilder("\n\n");
            builder.append(inv.toString()).append(" - ").append(inv.getSlots());
            for (int i = 0; i < inv.getSlots(); ++i) {
                builder.append(i).append(" - ");
                ItemStack stackInSlot;
                try {
                    stackInSlot = inv.getStackInSlot(i);
                }
                catch (final Exception e) {
                    builder.append("Errored - ").append(e.toString()).append("\n");
                    continue;
                }
                builder.append(stackInSlot.func_190926_b() ? "Empty" : stackInSlot.toString()).append("\n");
            }
            builder.append("\n\n");
            return builder.toString();
        });
    }
    
    public static void addInventoryContents(final CrashReport report, final String categoryName, final IInventory inv) {
        final CrashReportCategory category = report.func_85058_a(categoryName);
        if (inv == null) {
            category.func_71507_a("Null?", (Object)"Null");
            return;
        }
        category.func_71507_a("InventoryContents", () -> {
            final StringBuilder builder = new StringBuilder("\n\n");
            builder.append(inv.toString()).append(" - ").append(inv.func_70302_i_());
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                builder.append(i).append(" - ");
                ItemStack stackInSlot;
                try {
                    stackInSlot = inv.func_70301_a(i);
                }
                catch (final Exception e) {
                    builder.append("Errored - ").append(e.toString()).append("\n");
                    continue;
                }
                builder.append(stackInSlot.func_190926_b() ? "Empty" : stackInSlot.toString()).append("\n");
            }
            builder.append("\n\n");
            return builder.toString();
        });
    }
    
    public static CrashReport makeDetailedCrashReport(final Exception e, final String inserting) {
        return makeDetailedCrashReport(e, inserting, null, new Object[0]);
    }
    
    static {
        validLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz!$%^&*()`_+\"\\@'{}[]~/|<>,.?:;".toCharArray();
        metaLetters = "0123456789ABCDEF".toCharArray();
    }
}
