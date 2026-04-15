// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.tileentity.TileEntity;
import noppes.npcs.api.ITimers;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDoor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import noppes.npcs.blocks.tiles.TileScriptedDoor;
import noppes.npcs.api.block.IBlockScriptedDoor;

public class BlockScriptedDoorWrapper extends BlockWrapper implements IBlockScriptedDoor
{
    private TileScriptedDoor tile;
    
    public BlockScriptedDoorWrapper(final World world, final Block block, final BlockPos pos) {
        super(world, block, pos);
        this.tile = (TileScriptedDoor)super.tile;
    }
    
    @Override
    public boolean getOpen() {
        final IBlockState state = this.world.getMCWorld().func_180495_p(this.pos);
        return ((Boolean)state.func_177229_b((IProperty)BlockDoor.field_176519_b)).equals(true);
    }
    
    @Override
    public void setOpen(final boolean open) {
        if (this.getOpen() == open || this.isRemoved()) {
            return;
        }
        final IBlockState state = this.world.getMCWorld().func_180495_p(this.pos);
        ((BlockDoor)this.block).func_176512_a((World)this.world.getMCWorld(), this.pos, open);
    }
    
    @Override
    public void setBlockModel(final String name) {
        Block b = null;
        if (name != null) {
            b = Block.func_149684_b(name);
        }
        this.tile.setItemModel(b);
    }
    
    @Override
    public String getBlockModel() {
        return Block.field_149771_c.func_177774_c((Object)this.tile.blockModel) + "";
    }
    
    @Override
    public ITimers getTimers() {
        return this.tile.timers;
    }
    
    @Override
    public float getHardness() {
        return this.tile.blockHardness;
    }
    
    @Override
    public void setHardness(final float hardness) {
        this.tile.blockHardness = hardness;
    }
    
    @Override
    public float getResistance() {
        return this.tile.blockResistance;
    }
    
    @Override
    public void setResistance(final float resistance) {
        this.tile.blockResistance = resistance;
    }
    
    @Override
    protected void setTile(final TileEntity tile) {
        this.tile = (TileScriptedDoor)tile;
        super.setTile(tile);
    }
}
