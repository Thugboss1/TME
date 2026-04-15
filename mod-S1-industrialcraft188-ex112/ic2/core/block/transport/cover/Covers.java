// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.transport.cover;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import ic2.core.util.Util;
import ic2.core.util.LogCategory;
import ic2.core.IC2;
import net.minecraft.nbt.NBTTagCompound;
import ic2.core.util.StackUtil;
import net.minecraft.util.EnumFacing;
import ic2.core.block.TileEntityBlock;
import net.minecraft.item.ItemStack;
import ic2.core.block.comp.TileEntityComponent;

public class Covers extends TileEntityComponent
{
    protected ItemStack[] covers;
    
    public Covers(final TileEntityBlock parent) {
        super(parent);
        this.covers = new ItemStack[6];
    }
    
    public void addCover(final EnumFacing side, final ItemStack cover) {
        if (StackUtil.isEmpty(this.covers[side.ordinal()])) {
            final ItemStack ret = cover.func_77946_l();
            final NBTTagCompound nbtTagCompound = StackUtil.getOrCreateNbtData(ret);
            nbtTagCompound.func_74774_a("side", (byte)side.ordinal());
            this.covers[side.ordinal()] = ret;
        }
    }
    
    public ItemStack removeCover(final EnumFacing side) {
        final ItemStack ret = this.covers[side.ordinal()];
        ret.func_77982_d((NBTTagCompound)null);
        this.covers[side.ordinal()] = null;
        return ret;
    }
    
    public boolean hasCover(final EnumFacing side) {
        return !StackUtil.isEmpty(this.covers[side.ordinal()]);
    }
    
    public ICoverItem getCoverItem(final EnumFacing side) {
        final ItemStack stack = this.covers[side.ordinal()];
        if (StackUtil.isEmpty(stack)) {
            return null;
        }
        return (ICoverItem)stack.func_77973_b();
    }
    
    @Override
    public void readFromNbt(final NBTTagCompound nbt) {
        final NBTTagList coversTag = nbt.func_150295_c("covers", 10);
        for (int i = 0; i < coversTag.func_74745_c(); ++i) {
            final NBTTagCompound coverTag = coversTag.func_150305_b(i);
            final int index = coverTag.func_74771_c("facing") & 0xFF;
            if (index >= this.covers.length) {
                IC2.log.error(LogCategory.Block, "Can't load cover for %s, index %d is out of bounds.", Util.toString(this.parent), index);
            }
            else {
                final ItemStack cover = new ItemStack(coverTag);
                if (StackUtil.isEmpty(cover)) {
                    IC2.log.warn(LogCategory.Block, "Can't load cover %s for %s, index %d, no matching item for %d:%d.", StackUtil.toStringSafe(cover), Util.toString(this.parent), index, coverTag.func_74765_d("id"), coverTag.func_74765_d("Damage"));
                }
                else {
                    if (!StackUtil.isEmpty(this.covers[index])) {
                        IC2.log.error(LogCategory.Block, "Loading cover to non-empty cover for %s, index %d, replacing %s with %s.", Util.toString(this.parent), index, this.covers[index], cover);
                    }
                    this.covers[index] = cover;
                }
            }
        }
    }
    
    @Override
    public NBTTagCompound writeToNbt() {
        final NBTTagCompound ret = new NBTTagCompound();
        final NBTTagList coversTag = new NBTTagList();
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final ItemStack cover = this.covers[facing.ordinal()];
            if (!StackUtil.isEmpty(cover)) {
                final NBTTagCompound coverTag = new NBTTagCompound();
                coverTag.func_74774_a("facing", (byte)facing.ordinal());
                cover.func_77955_b(coverTag);
                coversTag.func_74742_a((NBTBase)coverTag);
            }
        }
        ret.func_74782_a("covers", (NBTBase)coversTag);
        return ret;
    }
    
    @Override
    public boolean enableWorldTick() {
        return !this.parent.func_145831_w().field_72995_K;
    }
    
    @Override
    public void onWorldTick() {
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            if (!StackUtil.isEmpty(this.covers[facing.ordinal()])) {
                ((ICoverItem)this.covers[facing.ordinal()].func_77973_b()).onTick(this.covers[facing.ordinal()], (ICoverHolder)this.parent);
            }
        }
    }
}
