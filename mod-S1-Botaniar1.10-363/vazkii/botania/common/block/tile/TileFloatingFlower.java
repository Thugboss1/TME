// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IFloatingFlower;

public class TileFloatingFlower extends TileMod implements IFloatingFlower
{
    public static final String TAG_ISLAND_TYPE = "islandType";
    public static ItemStack forcedStack;
    private IslandType type;
    
    public TileFloatingFlower() {
        this.type = IslandType.GRASS;
    }
    
    @Override
    public ItemStack getDisplayStack() {
        if (!TileFloatingFlower.forcedStack.func_190926_b()) {
            final ItemStack retStack = TileFloatingFlower.forcedStack;
            TileFloatingFlower.forcedStack = ItemStack.field_190927_a;
            return retStack;
        }
        final EnumDyeColor color = (EnumDyeColor)((this.field_145850_b.func_180495_p(this.func_174877_v()).func_177230_c() != ModBlocks.floatingFlower) ? EnumDyeColor.WHITE : this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.COLOR));
        return new ItemStack(ModBlocks.shinyFlower, 1, color.func_176765_a());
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
    public IslandType getIslandType() {
        return this.type;
    }
    
    @Override
    public void setIslandType(final IslandType type) {
        this.type = type;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74778_a("islandType", this.type.toString());
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.type = IslandType.ofType(cmp.func_74779_i("islandType"));
    }
    
    static {
        TileFloatingFlower.forcedStack = ItemStack.field_190927_a;
    }
}
