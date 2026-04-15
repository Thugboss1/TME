// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.tile;

import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3i;
import com.feed_the_beast.ftblib.lib.math.BlockDimPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.block.Block;
import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IWorldNameable;
import net.minecraft.tileentity.TileEntity;

public abstract class TileBase extends TileEntity implements IWorldNameable, IChangeCallback
{
    public boolean brokenByCreative;
    private boolean isDirty;
    private IBlockState currentState;
    
    public TileBase() {
        this.brokenByCreative = false;
        this.isDirty = true;
    }
    
    protected abstract void writeData(final NBTTagCompound p0, final EnumSaveType p1);
    
    protected abstract void readData(final NBTTagCompound p0, final EnumSaveType p1);
    
    public String func_70005_c_() {
        return this.func_145748_c_().func_150254_d();
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentTranslation(this.func_145838_q().func_149739_a() + ".name", new Object[0]);
    }
    
    public final NBTTagCompound func_189515_b(NBTTagCompound nbt) {
        nbt = super.func_189515_b(nbt);
        this.writeData(nbt, EnumSaveType.SAVE);
        return nbt;
    }
    
    public final void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.readData(nbt, EnumSaveType.SAVE);
    }
    
    @Nullable
    public final SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound nbt = super.func_189515_b(new NBTTagCompound());
        this.writeData(nbt, EnumSaveType.NET_UPDATE);
        nbt.func_82580_o("id");
        nbt.func_82580_o("x");
        nbt.func_82580_o("y");
        nbt.func_82580_o("z");
        return nbt.func_82582_d() ? null : new SPacketUpdateTileEntity(this.field_174879_c, 0, nbt);
    }
    
    public final void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readData(pkt.func_148857_g(), EnumSaveType.NET_UPDATE);
        this.onUpdatePacket(EnumSaveType.NET_UPDATE);
    }
    
    public final NBTTagCompound func_189517_E_() {
        final NBTTagCompound nbt = super.func_189517_E_();
        this.writeData(nbt, EnumSaveType.NET_FULL);
        nbt.func_82580_o("id");
        return nbt;
    }
    
    public final void handleUpdateTag(final NBTTagCompound tag) {
        this.readData(tag, EnumSaveType.NET_FULL);
        this.onUpdatePacket(EnumSaveType.NET_FULL);
    }
    
    public void onUpdatePacket(final EnumSaveType type) {
        this.func_70296_d();
    }
    
    protected boolean notifyBlock() {
        return true;
    }
    
    public boolean updateComparator() {
        return false;
    }
    
    public void onLoad() {
        this.isDirty = true;
    }
    
    public void func_70296_d() {
        this.isDirty = true;
    }
    
    public void onContentsChanged(final boolean majorChange) {
        this.func_70296_d();
    }
    
    public final void checkIfDirty() {
        if (this.isDirty) {
            this.sendDirtyUpdate();
            this.isDirty = false;
        }
    }
    
    public final Block func_145838_q() {
        return this.getBlockState().func_177230_c();
    }
    
    public final int func_145832_p() {
        return this.getBlockState().func_177230_c().func_176201_c(this.getBlockState());
    }
    
    protected void sendDirtyUpdate() {
        this.func_145836_u();
        if (this.field_145850_b != null) {
            this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
            if (this.notifyBlock()) {
                BlockUtils.notifyBlockUpdate(this.field_145850_b, this.field_174879_c, this.getBlockState());
            }
            if (this.updateComparator() && this.func_145838_q() != Blocks.field_150350_a) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
            }
        }
    }
    
    public void func_145836_u() {
        super.func_145836_u();
        this.currentState = null;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        this.func_145836_u();
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    public IBlockState createState(final IBlockState state) {
        return state;
    }
    
    public IBlockState getBlockState() {
        if (this.currentState == null) {
            if (this.field_145850_b == null) {
                return BlockUtils.AIR_STATE;
            }
            this.currentState = this.createState(this.field_145850_b.func_180495_p(this.func_174877_v()));
        }
        return this.currentState;
    }
    
    public void notifyNeighbors() {
        this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
    }
    
    public void playSound(final SoundEvent event, final SoundCategory category, final float volume, final float pitch) {
        this.field_145850_b.func_184148_a((EntityPlayer)null, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, event, category, volume, pitch);
    }
    
    public BlockDimPos getDimPos() {
        return new BlockDimPos((Vec3i)this.field_174879_c, this.func_145830_o() ? this.field_145850_b.field_73011_w.getDimension() : 0);
    }
    
    public void writeToPickBlock(final ItemStack stack) {
        this.writeToItem(stack);
    }
    
    public void writeToItem(final ItemStack stack) {
        final NBTTagCompound nbt = new NBTTagCompound();
        this.writeData(nbt, EnumSaveType.ITEM);
        if (!nbt.func_82582_d()) {
            final ResourceLocation id = func_190559_a((Class)this.getClass());
            if (id != null) {
                nbt.func_74778_a("id", id.toString());
            }
            final NBTTagList lore = new NBTTagList();
            lore.func_74742_a((NBTBase)new NBTTagString("(+NBT)"));
            final NBTTagCompound display = new NBTTagCompound();
            display.func_74782_a("Lore", (NBTBase)lore);
            stack.func_77983_a("display", (NBTBase)display);
            stack.func_77983_a("BlockEntityTag", (NBTBase)nbt);
        }
    }
    
    public void readFromItem(final ItemStack stack) {
        final NBTTagCompound nbt = BlockUtils.getData(stack);
        if (!nbt.func_82582_d()) {
            this.readData(nbt, EnumSaveType.ITEM);
        }
    }
}
