// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.flowers;

import tk.zeitheron.botanicadds.init.LexiconBA;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockSkull;
import com.zeitheron.hammercore.net.IPacket;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.zeitheron.hammercore.net.internal.PacketSyncAnyTile;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import tk.zeitheron.botanicadds.flowers.base.Flower;
import vazkii.botania.api.subtile.SubTileFunctional;

@Flower("wither_flower")
public class WitherFlower extends SubTileFunctional
{
    private static final int RANGE = 3;
    
    public void onUpdate() {
        super.onUpdate();
        if (this.mana >= 100 && this.ticksExisted % 10 == 0 && !this.getWorld().field_72995_K && this.redstoneSignal <= 0) {
            final int slowdown = this.getSlowdownFactor();
            for (final EntityItem item : this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-3, -3, -3), this.supertile.func_174877_v().func_177982_a(4, 4, 4)))) {
                if (item.field_70292_b >= 19 + slowdown && !item.field_70128_L) {
                    final ItemStack stack = item.func_92059_d();
                    if (stack.func_190926_b()) {
                        continue;
                    }
                    final Item ssi = Item.func_150898_a(Blocks.field_150425_aM);
                    if (stack.func_77973_b() != ssi && (stack.func_77973_b() != Items.field_151144_bL || stack.func_77952_i() != 1)) {
                        continue;
                    }
                    BlockPos starting = this.getPos();
                    int steps = 0;
                    IBlockState cs;
                    while ((cs = this.getWorld().func_180495_p(starting)).func_177230_c() != Blocks.field_150350_a && cs.func_177230_c() != Blocks.field_150425_aM) {
                        starting = starting.func_177984_a();
                        if (++steps > 5) {
                            return;
                        }
                    }
                    BlockPos soulSandPos = null;
                    BlockPos skullPos = null;
                    for (int i = 0; i < 2; ++i) {
                        final BlockPos cp = starting.func_177981_b(i);
                        if (this.getWorld().func_180495_p(cp).func_177230_c() != Blocks.field_150425_aM) {
                            soulSandPos = cp;
                            break;
                        }
                        if (i == 1) {
                            final BlockPos cp2 = starting.func_177981_b(2);
                            final TileEntity tile = this.getWorld().func_175625_s(cp2);
                            if (!(tile instanceof TileEntitySkull) || ((TileEntitySkull)tile).func_145904_a() != 1) {
                                skullPos = cp2;
                            }
                        }
                    }
                    boolean xValid = true;
                    boolean zValid = true;
                    if (soulSandPos == null) {
                        for (int j = 0; j < 3; j += 2) {
                            final BlockPos cp3 = starting.func_177982_a(j - 1, 1, 0);
                            final Block bl = this.getWorld().func_180495_p(cp3).func_177230_c();
                            if (bl != Blocks.field_150425_aM && bl != Blocks.field_150350_a) {
                                xValid = false;
                                break;
                            }
                        }
                        for (int j = 0; j < 3; j += 2) {
                            final BlockPos cp3 = starting.func_177982_a(0, 1, j - 1);
                            final Block bl = this.getWorld().func_180495_p(cp3).func_177230_c();
                            if (bl != Blocks.field_150425_aM && bl != Blocks.field_150350_a) {
                                zValid = false;
                                break;
                            }
                        }
                        if (xValid) {
                            for (int j = 0; j < 3; j += 2) {
                                final BlockPos cp3 = starting.func_177982_a(j - 1, 1, 0);
                                final Block bl = this.getWorld().func_180495_p(cp3).func_177230_c();
                                if (bl != Blocks.field_150425_aM) {
                                    soulSandPos = cp3;
                                    break;
                                }
                                final BlockPos cp4 = starting.func_177982_a(j - 1, 2, 0);
                                final TileEntity tile2 = this.getWorld().func_175625_s(cp4);
                                if (!(tile2 instanceof TileEntitySkull) || ((TileEntitySkull)tile2).func_145904_a() != 1) {
                                    skullPos = cp4;
                                }
                            }
                        }
                        else if (zValid) {
                            for (int j = 0; j < 3; j += 2) {
                                final BlockPos cp3 = starting.func_177982_a(0, 1, j - 1);
                                final Block bl = this.getWorld().func_180495_p(cp3).func_177230_c();
                                if (bl != Blocks.field_150425_aM) {
                                    soulSandPos = cp3;
                                    break;
                                }
                                final BlockPos cp4 = starting.func_177982_a(0, 2, j - 1);
                                final TileEntity tile2 = this.getWorld().func_175625_s(cp4);
                                if (!(tile2 instanceof TileEntitySkull) || ((TileEntitySkull)tile2).func_145904_a() != 1) {
                                    skullPos = cp4;
                                }
                            }
                        }
                    }
                    if (stack.func_77973_b() == ssi && soulSandPos != null) {
                        stack.func_190918_g(1);
                        this.getWorld().func_175656_a(soulSandPos, Blocks.field_150425_aM.func_176223_P());
                        this.mana -= 100;
                        HCNet.INSTANCE.sendToAllAround((IPacket)new PacketSyncAnyTile(this.supertile), new NetworkRegistry.TargetPoint(this.getWorld().field_73011_w.getDimension(), (double)this.getPos().func_177958_n(), (double)this.getPos().func_177956_o(), (double)this.getPos().func_177952_p(), 256.0));
                    }
                    else {
                        if (stack.func_77973_b() == ssi || skullPos == null || (!xValid && !zValid)) {
                            continue;
                        }
                        this.getWorld().func_175656_a(skullPos, Blocks.field_150465_bP.func_176223_P().func_177226_a((IProperty)BlockSkull.field_176418_a, (Comparable)EnumFacing.UP));
                        final TileEntitySkull te = new TileEntitySkull();
                        te.func_152107_a(1);
                        this.getWorld().func_175690_a(skullPos, (TileEntity)te);
                        stack.func_190918_g(1);
                        this.mana -= 100;
                        HCNet.INSTANCE.sendToAllAround((IPacket)new PacketSyncAnyTile(this.supertile), new NetworkRegistry.TargetPoint(this.getWorld().field_73011_w.getDimension(), (double)this.getPos().func_177958_n(), (double)this.getPos().func_177956_o(), (double)this.getPos().func_177952_p(), 256.0));
                        Blocks.field_150465_bP.func_180679_a(this.getWorld(), skullPos, te);
                    }
                }
            }
        }
    }
    
    public boolean acceptsRedstone() {
        return true;
    }
    
    public int getMaxMana() {
        return 700;
    }
    
    public int getColor() {
        return 1776411;
    }
    
    public LexiconEntry getEntry() {
        return LexiconBA.wither_flower;
    }
}
