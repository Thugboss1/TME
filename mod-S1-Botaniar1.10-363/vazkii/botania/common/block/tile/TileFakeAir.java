// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.block.subtile.functional.SubTileBubbell;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;

public class TileFakeAir extends TileMod
{
    private static final String TAG_FLOWER_X = "flowerX";
    private static final String TAG_FLOWER_Y = "flowerY";
    private static final String TAG_FLOWER_Z = "flowerZ";
    private BlockPos flowerPos;
    
    public TileFakeAir() {
        this.flowerPos = BlockPos.field_177992_a;
    }
    
    public void setFlower(final TileEntity tile) {
        this.flowerPos = tile.func_174877_v();
    }
    
    public boolean canStay() {
        return SubTileBubbell.isValidBubbell(this.field_145850_b, this.flowerPos);
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound par1nbtTagCompound) {
        final NBTTagCompound ret = super.func_189515_b(par1nbtTagCompound);
        ret.func_74768_a("flowerX", this.flowerPos.func_177958_n());
        ret.func_74768_a("flowerY", this.flowerPos.func_177956_o());
        ret.func_74768_a("flowerZ", this.flowerPos.func_177952_p());
        return ret;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound par1nbtTagCompound) {
        super.func_145839_a(par1nbtTagCompound);
        this.flowerPos = new BlockPos(par1nbtTagCompound.func_74762_e("flowerX"), par1nbtTagCompound.func_74762_e("flowerY"), par1nbtTagCompound.func_74762_e("flowerZ"));
    }
}
