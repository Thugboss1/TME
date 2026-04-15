// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import net.minecraft.tileentity.TileEntity;
import forestry.api.multiblock.IMultiblockComponent;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.util.math.BlockPos;
import forestry.core.utils.Translator;
import net.minecraft.world.World;

public abstract class RectangularMultiblockControllerBase extends MultiblockControllerForestry
{
    private final IMultiblockSizeLimits sizeLimits;
    
    protected RectangularMultiblockControllerBase(final World world, final IMultiblockSizeLimits sizeLimits) {
        super(world);
        this.sizeLimits = sizeLimits;
    }
    
    @Override
    protected void isMachineWhole() throws MultiblockValidationException {
        final int minX = this.sizeLimits.getMinimumXSize();
        final int minY = this.sizeLimits.getMinimumYSize();
        final int minZ = this.sizeLimits.getMinimumZSize();
        if (this.connectedParts.size() < this.sizeLimits.getMinimumNumberOfBlocksForAssembledMachine()) {
            throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.small", minX, minY, minZ));
        }
        final BlockPos maximumCoord = this.getMaximumCoord();
        final BlockPos minimumCoord = this.getMinimumCoord();
        final int deltaX = maximumCoord.func_177958_n() - minimumCoord.func_177958_n() + 1;
        final int deltaY = maximumCoord.func_177956_o() - minimumCoord.func_177956_o() + 1;
        final int deltaZ = maximumCoord.func_177952_p() - minimumCoord.func_177952_p() + 1;
        final int maxX = this.sizeLimits.getMaximumXSize();
        final int maxY = this.sizeLimits.getMaximumYSize();
        final int maxZ = this.sizeLimits.getMaximumZSize();
        if (maxX > 0 && deltaX > maxX) {
            throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.large.x", maxX));
        }
        if (maxY > 0 && deltaY > maxY) {
            throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.large.y", maxY));
        }
        if (maxZ > 0 && deltaZ > maxZ) {
            throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.large.z", maxZ));
        }
        if (deltaX < minX) {
            throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.small.x", minX));
        }
        if (deltaY < minY) {
            throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.small.y", minY));
        }
        if (deltaZ < minZ) {
            throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.small.z", minZ));
        }
        final Class<? extends RectangularMultiblockControllerBase> myClass = this.getClass();
        for (int x = minimumCoord.func_177958_n(); x <= maximumCoord.func_177958_n(); ++x) {
            for (int y = minimumCoord.func_177956_o(); y <= maximumCoord.func_177956_o(); ++y) {
                for (int z = minimumCoord.func_177952_p(); z <= maximumCoord.func_177952_p(); ++z) {
                    final BlockPos pos = new BlockPos(x, y, z);
                    final TileEntity te = TileUtil.getTile((IBlockAccess)this.world, pos);
                    IMultiblockComponent part;
                    if (te instanceof IMultiblockComponent) {
                        part = (IMultiblockComponent)te;
                        if (!myClass.equals(part.getMultiblockLogic().getController().getClass())) {
                            throw new MultiblockValidationException(Translator.translateToLocalFormatted("for.multiblock.error.invalid.part", Translator.translateToLocal(this.getUnlocalizedType())));
                        }
                    }
                    else {
                        part = null;
                    }
                    int extremes = 0;
                    if (x == minimumCoord.func_177958_n()) {
                        ++extremes;
                    }
                    if (y == minimumCoord.func_177956_o()) {
                        ++extremes;
                    }
                    if (z == minimumCoord.func_177952_p()) {
                        ++extremes;
                    }
                    if (x == maximumCoord.func_177958_n()) {
                        ++extremes;
                    }
                    if (y == maximumCoord.func_177956_o()) {
                        ++extremes;
                    }
                    if (z == maximumCoord.func_177952_p()) {
                        ++extremes;
                    }
                    if (extremes >= 1) {
                        final int exteriorLevel = y - minimumCoord.func_177956_o();
                        if (part != null) {
                            this.isGoodForExteriorLevel(part, exteriorLevel);
                        }
                        else {
                            this.isBlockGoodForExteriorLevel(exteriorLevel, this.world, pos);
                        }
                    }
                    else if (part != null) {
                        this.isGoodForInterior(part);
                    }
                    else {
                        this.isBlockGoodForInterior(this.world, pos);
                    }
                }
            }
        }
    }
    
    protected IMultiblockSizeLimits getSizeLimits() {
        return this.sizeLimits;
    }
    
    protected abstract void isGoodForExteriorLevel(final IMultiblockComponent p0, final int p1) throws MultiblockValidationException;
    
    protected abstract void isGoodForInterior(final IMultiblockComponent p0) throws MultiblockValidationException;
}
