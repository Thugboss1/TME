// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import java.util.Set;
import net.minecraft.util.math.Vec3d;
import appeng.api.util.AEColor;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.util.AEPartLocation;
import net.minecraft.item.ItemStack;

public interface IPartHost extends ICustomCableConnection
{
    IFacadeContainer getFacadeContainer();
    
    boolean canAddPart(final ItemStack p0, final AEPartLocation p1);
    
    AEPartLocation addPart(final ItemStack p0, final AEPartLocation p1, final EntityPlayer p2, final EnumHand p3);
    
    IPart getPart(final AEPartLocation p0);
    
    IPart getPart(final EnumFacing p0);
    
    void removePart(final AEPartLocation p0, final boolean p1);
    
    void markForUpdate();
    
    DimensionalCoord getLocation();
    
    TileEntity getTile();
    
    AEColor getColor();
    
    void clearContainer();
    
    boolean isBlocked(final EnumFacing p0);
    
    SelectedPart selectPart(final Vec3d p0);
    
    void markForSave();
    
    void partChanged();
    
    boolean hasRedstone(final AEPartLocation p0);
    
    boolean isEmpty();
    
    Set<LayerFlags> getLayerFlags();
    
    void cleanup();
    
    void notifyNeighbors();
    
    boolean isInWorld();
}
