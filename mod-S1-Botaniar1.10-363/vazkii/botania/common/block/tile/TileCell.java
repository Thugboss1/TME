// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;

public class TileCell extends TileMod
{
    private static final String TAG_GENERATION = "generation";
    private static final String TAG_TICKED = "ticked";
    private static final String TAG_FLOWER_X = "flowerX";
    private static final String TAG_FLOWER_Y = "flowerY";
    private static final String TAG_FLOWER_Z = "flowerZ";
    private static final String TAG_VALID_X = "validX";
    private static final String TAG_VALID_Y = "validY";
    private static final String TAG_VALID_Z = "validZ";
    private int generation;
    private boolean ticked;
    private BlockPos flowerCoords;
    private BlockPos validCoords;
    
    public TileCell() {
        this.flowerCoords = new BlockPos(0, -1, 0);
        this.validCoords = new BlockPos(0, -1, 0);
    }
    
    public void setGeneration(final TileEntity flower, final int gen) {
        this.generation = gen;
        if (!this.ticked) {
            this.flowerCoords = flower.func_174877_v();
            this.validCoords = this.func_174877_v();
            this.ticked = true;
        }
        else if (!this.matchCoords(this.validCoords, this) || !this.matchCoords(this.flowerCoords, flower)) {
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
    }
    
    public boolean isSameFlower(final TileEntity flower) {
        return this.matchCoords(this.validCoords, this) && this.matchCoords(this.flowerCoords, flower);
    }
    
    private boolean matchCoords(final BlockPos coords, final TileEntity tile) {
        return coords.equals((Object)tile.func_174877_v());
    }
    
    public int getGeneration() {
        return this.generation;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("generation", this.generation);
        cmp.func_74757_a("ticked", this.ticked);
        if (this.ticked) {
            cmp.func_74768_a("flowerX", this.flowerCoords.func_177958_n());
            cmp.func_74768_a("flowerY", this.flowerCoords.func_177956_o());
            cmp.func_74768_a("flowerZ", this.flowerCoords.func_177952_p());
            cmp.func_74768_a("validX", this.validCoords.func_177958_n());
            cmp.func_74768_a("validY", this.validCoords.func_177956_o());
            cmp.func_74768_a("validZ", this.validCoords.func_177952_p());
        }
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.generation = cmp.func_74762_e("generation");
        this.ticked = cmp.func_74767_n("ticked");
        if (this.ticked) {
            this.flowerCoords = new BlockPos(cmp.func_74762_e("flowerX"), cmp.func_74762_e("flowerY"), cmp.func_74762_e("flowerZ"));
            this.validCoords = new BlockPos(cmp.func_74762_e("validX"), cmp.func_74762_e("validY"), cmp.func_74762_e("validZ"));
        }
    }
}
