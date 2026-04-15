// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.block;

import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.base.Preconditions;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;

public class TileEntityMetadata extends TileEntity
{
    private int meta;
    private boolean droppedBlock;
    
    public TileEntityMetadata() {
        this.droppedBlock = false;
    }
    
    @Nullable
    public static TileEntityMetadata getTile(final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileEntityMetadata)) {
            return null;
        }
        return (TileEntityMetadata)tile;
    }
    
    public static ItemStack getItemStack(final Block block, final int damage) {
        final Item item = Item.func_150898_a(block);
        Preconditions.checkNotNull((Object)item, "Could not get item for block %s", (Object)block);
        final ItemStack itemStack = new ItemStack(item, 1, 0);
        setItemDamage(itemStack, damage);
        return itemStack;
    }
    
    public static void setItemDamage(final ItemStack item, final int i) {
        item.func_77964_b(Math.min(i, 16387));
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("meta", i);
        item.func_77982_d(tag);
    }
    
    public static int getItemDamage(final ItemStack item) {
        if (item.func_77942_o() && item.func_77978_p().func_74764_b("meta")) {
            return item.func_77978_p().func_74762_e("meta");
        }
        return item.func_77952_i();
    }
    
    public static int getTileMetadata(final IBlockAccess world, final BlockPos pos) {
        final TileEntityMetadata tile = getTile(world, pos);
        return (tile == null) ? 0 : tile.getTileMetadata();
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 42) {
            this.meta = type;
            this.func_70296_d();
        }
        return true;
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        if (this.field_145850_b != null) {
            this.setTileMetadata(nbt.func_74762_e("meta"), this.field_145850_b.field_72995_K);
        }
        else {
            this.meta = nbt.func_74762_e("meta");
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("meta", this.meta);
        return nbt;
    }
    
    public int getTileMetadata() {
        return this.meta;
    }
    
    public void setTileMetadata(final int meta, final boolean notify) {
        if (this.meta != meta) {
            this.meta = meta;
            if (notify) {
                final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
                this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
            }
        }
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        this.func_145839_a(pkt.func_148857_g());
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }
    
    public boolean hasDroppedBlock() {
        return this.droppedBlock;
    }
    
    public void dropBlock() {
        this.droppedBlock = true;
    }
}
