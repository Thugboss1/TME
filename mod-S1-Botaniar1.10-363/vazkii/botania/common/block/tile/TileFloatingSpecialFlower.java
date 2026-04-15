// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IFloatingFlower;

public class TileFloatingSpecialFlower extends TileSpecialFlower implements IFloatingFlower
{
    public static final String TAG_ISLAND_TYPE = "islandType";
    private IslandType type;
    
    public TileFloatingSpecialFlower() {
        this.type = IslandType.GRASS;
    }
    
    @Override
    public boolean isOnSpecialSoil() {
        return false;
    }
    
    @Override
    public ItemStack getDisplayStack() {
        return ItemBlockSpecialFlower.ofType(this.subTileName);
    }
    
    @Override
    public IslandType getIslandType() {
        return this.type;
    }
    
    @Override
    public void setIslandType(final IslandType type) {
        this.type = type;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        super.writePacketNBT(cmp);
        cmp.func_74778_a("islandType", this.type.toString());
    }
    
    @Override
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity packet) {
        final IslandType oldType = this.getIslandType();
        super.onDataPacket(net, packet);
        if (oldType != this.getIslandType()) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        super.readPacketNBT(cmp);
        this.type = IslandType.ofType(cmp.func_74779_i("islandType"));
    }
    
    @Override
    public int getSlowdownFactor() {
        final IslandType type = this.getIslandType();
        if (type == IslandType.MYCEL) {
            return 10;
        }
        if (type == IslandType.PODZOL) {
            return 5;
        }
        return 0;
    }
}
