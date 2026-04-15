// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.subtile.ISubTileContainer;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import vazkii.botania.common.block.tile.TileFakeAir;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileBubbell extends SubTileFunctional
{
    private static final int RANGE = 12;
    private static final int RANGE_MINI = 6;
    private static final int COST_PER_TICK = 4;
    private static final String TAG_RANGE = "range";
    int range;
    
    public SubTileBubbell() {
        this.range = 2;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K) {
            return;
        }
        if (this.ticksExisted % 200 == 0) {
            this.sync();
        }
        if (this.mana > 4) {
            this.mana -= 4;
            if (this.ticksExisted % 10 == 0 && this.range < this.getRange()) {
                ++this.range;
            }
            for (final BlockPos pos : BlockPos.func_177975_b(this.getPos().func_177982_a(-this.range, -this.range, -this.range), this.getPos().func_177982_a(this.range, this.range, this.range))) {
                if (this.getPos().func_177951_i((Vec3i)pos) < this.range * this.range) {
                    final IBlockState state = this.supertile.func_145831_w().func_180495_p(pos);
                    if (state.func_185904_a() != Material.field_151586_h) {
                        continue;
                    }
                    this.supertile.func_145831_w().func_180501_a(pos, ModBlocks.fakeAir.func_176223_P(), 2);
                    final TileFakeAir air = (TileFakeAir)this.supertile.func_145831_w().func_175625_s(pos);
                    air.setFlower(this.supertile);
                }
            }
        }
    }
    
    public static boolean isValidBubbell(final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile instanceof ISubTileContainer) {
            final ISubTileContainer container = (ISubTileContainer)tile;
            if (container.getSubTile() != null && container.getSubTile() instanceof SubTileBubbell) {
                final SubTileBubbell bubbell = (SubTileBubbell)container.getSubTile();
                return bubbell.mana > 4;
            }
        }
        return false;
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("range", this.range);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.range = cmp.func_74762_e("range");
    }
    
    @Override
    public int getMaxMana() {
        return 2000;
    }
    
    @Override
    public int getColor() {
        return 905097;
    }
    
    public int getRange() {
        return 12;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Circle(this.toBlockPos(), this.range);
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.bubbell;
    }
    
    public static class Mini extends SubTileBubbell
    {
        @Override
        public int getRange() {
            return 6;
        }
    }
}
