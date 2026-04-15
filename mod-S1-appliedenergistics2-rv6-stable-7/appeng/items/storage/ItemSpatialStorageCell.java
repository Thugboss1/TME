// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.storage;

import appeng.util.Platform;
import appeng.spatial.StorageHelper;
import net.minecraft.util.math.BlockPos;
import appeng.api.implementations.TransitionResult;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import appeng.capabilities.Capabilities;
import net.minecraftforge.common.DimensionManager;
import appeng.core.AppEng;
import appeng.api.storage.ISpatialDimension;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.api.util.WorldCoord;
import appeng.core.localization.GuiText;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import appeng.api.implementations.items.ISpatialStorageCell;
import appeng.items.AEBaseItem;

public class ItemSpatialStorageCell extends AEBaseItem implements ISpatialStorageCell
{
    private static final String NBT_CELL_ID_KEY = "StorageCellID";
    private static final String NBT_SIZE_X_KEY = "sizeX";
    private static final String NBT_SIZE_Y_KEY = "sizeY";
    private static final String NBT_SIZE_Z_KEY = "sizeZ";
    private final int maxRegion;
    
    public ItemSpatialStorageCell(final int spatialScale) {
        this.func_77625_d(1);
        this.maxRegion = spatialScale;
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        final int id = this.getStoredDimensionID(stack);
        if (id >= 0) {
            lines.add(GuiText.CellId.getLocal() + ": " + id);
        }
        final WorldCoord wc = this.getStoredSize(stack);
        if (wc.x > 0) {
            lines.add(GuiText.StoredSize.getLocal() + ": " + wc.x + " x " + wc.y + " x " + wc.z);
        }
    }
    
    @Override
    public boolean isSpatialStorage(final ItemStack is) {
        return true;
    }
    
    @Override
    public int getMaxStoredDim(final ItemStack is) {
        return this.maxRegion;
    }
    
    @Override
    public ISpatialDimension getSpatialDimension() {
        final int id = AppEng.instance().getStorageDimensionID();
        World w = (World)DimensionManager.getWorld(id);
        if (w == null) {
            DimensionManager.initDimension(id);
            w = (World)DimensionManager.getWorld(id);
        }
        if (w != null && w.hasCapability((Capability)Capabilities.SPATIAL_DIMENSION, (EnumFacing)null)) {
            return (ISpatialDimension)w.getCapability((Capability)Capabilities.SPATIAL_DIMENSION, (EnumFacing)null);
        }
        return null;
    }
    
    @Override
    public WorldCoord getStoredSize(final ItemStack is) {
        if (is.func_77942_o()) {
            final NBTTagCompound c = is.func_77978_p();
            return new WorldCoord(c.func_74762_e("sizeX"), c.func_74762_e("sizeY"), c.func_74762_e("sizeZ"));
        }
        return new WorldCoord(0, 0, 0);
    }
    
    @Override
    public int getStoredDimensionID(final ItemStack is) {
        if (is.func_77942_o()) {
            final NBTTagCompound c = is.func_77978_p();
            return c.func_74762_e("StorageCellID");
        }
        return -1;
    }
    
    @Override
    public TransitionResult doSpatialTransition(final ItemStack is, final World w, final WorldCoord min, final WorldCoord max, final int playerId) {
        final int targetX = max.x - min.x - 1;
        final int targetY = max.y - min.y - 1;
        final int targetZ = max.z - min.z - 1;
        final int maxSize = this.getMaxStoredDim(is);
        final BlockPos targetSize = new BlockPos(targetX, targetY, targetZ);
        final ISpatialDimension manager = this.getSpatialDimension();
        int cellid = this.getStoredDimensionID(is);
        if (cellid < 0) {
            cellid = manager.createNewCellDimension(targetSize, playerId);
        }
        try {
            if (manager.isCellDimension(cellid)) {
                final BlockPos scale = manager.getCellContentSize(cellid);
                if (scale.equals((Object)targetSize) && targetX <= maxSize && targetY <= maxSize && targetZ <= maxSize) {
                    final BlockPos offset = manager.getCellDimensionOrigin(cellid);
                    this.setStorageCell(is, cellid, targetSize);
                    StorageHelper.getInstance().swapRegions(w, min.x + 1, min.y + 1, min.z + 1, manager.getWorld(), offset.func_177958_n(), offset.func_177956_o(), offset.func_177952_p(), targetX - 1, targetY - 1, targetZ - 1);
                    return new TransitionResult(true, 0.0);
                }
            }
            return new TransitionResult(false, 0.0);
        }
        finally {
            if (manager.isCellDimension(cellid) && this.getStoredDimensionID(is) < 0) {
                manager.deleteCellDimension(cellid);
            }
        }
    }
    
    private void setStorageCell(final ItemStack is, final int id, final BlockPos size) {
        final NBTTagCompound c = Platform.openNbtData(is);
        c.func_74768_a("StorageCellID", id);
        c.func_74768_a("sizeX", size.func_177958_n());
        c.func_74768_a("sizeY", size.func_177956_o());
        c.func_74768_a("sizeZ", size.func_177952_p());
    }
}
