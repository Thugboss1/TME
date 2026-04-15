// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.iface.IAlchemyArray;
import net.minecraft.tileentity.TileEntity;

public class AlchemyArrayEffectUpdraft extends AlchemyArrayEffect
{
    public AlchemyArrayEffectUpdraft(final String key) {
        super(key);
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        return false;
    }
    
    @Override
    public void onEntityCollidedWithBlock(final IAlchemyArray array, final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        double motionY = 1.0;
        final double motionYGlowstoneMod = 0.1;
        final double motionYFeatherMod = 0.05;
        entity.field_70143_R = 0.0f;
        final TileAlchemyArray tileArray = (TileAlchemyArray)array;
        motionY += motionYGlowstoneMod * (tileArray.func_70301_a(0).func_190916_E() - 1);
        motionY += motionYFeatherMod * (tileArray.func_70301_a(1).func_190916_E() - 1);
        entity.field_70181_x = motionY;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectUpdraft(this.key);
    }
}
