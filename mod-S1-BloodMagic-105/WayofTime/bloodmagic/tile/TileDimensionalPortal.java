// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraft.util.math.BlockPos;
import com.google.common.base.Strings;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.tile.base.TileBase;

public class TileDimensionalPortal extends TileBase
{
    public String portalID;
    public int masterStoneX;
    public int masterStoneY;
    public int masterStoneZ;
    
    public TileDimensionalPortal() {
        this.portalID = "";
    }
    
    @Override
    public void deserialize(final NBTTagCompound tagCompound) {
        this.portalID = tagCompound.func_74779_i("PortalRitualID");
        this.masterStoneX = tagCompound.func_74762_e("masterStoneX");
        this.masterStoneY = tagCompound.func_74762_e("masterStoneY");
        this.masterStoneZ = tagCompound.func_74762_e("masterStoneZ");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tagCompound) {
        tagCompound.func_74778_a("PortalRitualID", Strings.isNullOrEmpty(this.portalID) ? "" : this.portalID);
        tagCompound.func_74768_a("masterStoneX", this.masterStoneX);
        tagCompound.func_74768_a("masterStoneY", this.masterStoneY);
        tagCompound.func_74768_a("masterStoneZ", this.masterStoneZ);
        return tagCompound;
    }
    
    public BlockPos getMasterStonePos() {
        return new BlockPos(this.masterStoneX, this.masterStoneY, this.masterStoneZ);
    }
    
    public void setMasterStonePos(final BlockPos blockPos) {
        this.masterStoneX = blockPos.func_177958_n();
        this.masterStoneY = blockPos.func_177956_o();
        this.masterStoneZ = blockPos.func_177952_p();
    }
}
