// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.world;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.api.extractor.ExtractorEntry;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraftforge.fluids.Fluid;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class TreeFluidExtractorTile extends CustomSidedTileEntity
{
    private IFluidTank tank;
    private int id;
    
    public TreeFluidExtractorTile() {
        super(TreeFluidExtractorTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.tank = this.addFluidTank((Fluid)FluidsRegistry.LATEX, 8000, EnumDyeColor.GRAY, "Latex tank", new BoundingRectangle(17, 25, 18, 54));
    }
    
    protected boolean supportsAddons() {
        return false;
    }
    
    protected void innerUpdate() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return;
        }
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        if (this.tank.getFluidAmount() == 8000) {
            return;
        }
        if (this.field_145850_b.func_82737_E() % 5L == 0L) {
            final ExtractorEntry extractorEntry = ExtractorEntry.getExtractorEntry(this.field_145850_b, this.field_174879_c.func_177972_a(this.getFacing().func_176734_d()));
            if (extractorEntry != null) {
                final WoodLodProgress woodLog = WoodLodProgress.getWoodLogOrDefault(this.field_145850_b, this.field_174879_c.func_177972_a(this.getFacing().func_176734_d()));
                this.tank.fill(extractorEntry.getFluidStack(), true);
                if (this.id == 0) {
                    this.id = this.field_145850_b.field_73012_v.nextInt();
                }
                if (this.field_145850_b.field_73012_v.nextDouble() <= extractorEntry.getBreakChance()) {
                    woodLog.setProgress(woodLog.getProgress() + 1);
                }
                if (woodLog.getProgress() > 7) {
                    woodLog.setProgress(0);
                    this.field_145850_b.func_175698_g(this.field_174879_c.func_177972_a(this.getFacing().func_176734_d()));
                }
            }
        }
    }
    
    protected boolean acceptsFluidItem(final ItemStack stack) {
        return ItemStackUtils.acceptsFluidItem(stack);
    }
    
    protected void processFluidItems(final ItemStackHandler fluidItems) {
        ItemStackUtils.fillItemFromTank(fluidItems, this.tank);
    }
    
    public boolean getAllowRedstoneControl() {
        return false;
    }
    
    protected boolean getShowPauseDrawerPiece() {
        return false;
    }
    
    public static class WoodLodProgress
    {
        public static List<WoodLodProgress> woodLodProgressList;
        private World world;
        private BlockPos blockPos;
        private int progress;
        private int breakID;
        
        public WoodLodProgress(final World world, final BlockPos blockPos) {
            this.world = world;
            this.blockPos = blockPos;
            this.progress = 0;
            this.breakID = world.field_73012_v.nextInt();
            WoodLodProgress.woodLodProgressList.add(this);
        }
        
        public static WoodLodProgress getWoodLogOrDefault(final World world, final BlockPos pos) {
            for (final WoodLodProgress progress : WoodLodProgress.woodLodProgressList) {
                if (progress.getBlockPos().equals((Object)pos) && progress.getWorld().equals(world)) {
                    return progress;
                }
            }
            return new WoodLodProgress(world, pos);
        }
        
        public static void remove(final World world, final BlockPos pos) {
            WoodLodProgress.woodLodProgressList.remove(getWoodLogOrDefault(world, pos));
        }
        
        public World getWorld() {
            return this.world;
        }
        
        public BlockPos getBlockPos() {
            return this.blockPos;
        }
        
        public int getProgress() {
            return this.progress;
        }
        
        public int getBreakID() {
            return this.breakID;
        }
        
        public void setWorld(final World world) {
            this.world = world;
        }
        
        public void setBlockPos(final BlockPos blockPos) {
            this.blockPos = blockPos;
        }
        
        public void setProgress(final int progress) {
            this.progress = progress;
        }
        
        public void setBreakID(final int breakID) {
            this.breakID = breakID;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof WoodLodProgress)) {
                return false;
            }
            final WoodLodProgress other = (WoodLodProgress)o;
            if (!other.canEqual(this)) {
                return false;
            }
            final Object this$world = this.getWorld();
            final Object other$world = other.getWorld();
            Label_0065: {
                if (this$world == null) {
                    if (other$world == null) {
                        break Label_0065;
                    }
                }
                else if (this$world.equals(other$world)) {
                    break Label_0065;
                }
                return false;
            }
            final Object this$blockPos = this.getBlockPos();
            final Object other$blockPos = other.getBlockPos();
            if (this$blockPos == null) {
                if (other$blockPos == null) {
                    return this.getProgress() == other.getProgress() && this.getBreakID() == other.getBreakID();
                }
            }
            else if (this$blockPos.equals(other$blockPos)) {
                return this.getProgress() == other.getProgress() && this.getBreakID() == other.getBreakID();
            }
            return false;
        }
        
        protected boolean canEqual(final Object other) {
            return other instanceof WoodLodProgress;
        }
        
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final Object $world = this.getWorld();
            result = result * 59 + (($world == null) ? 43 : $world.hashCode());
            final Object $blockPos = this.getBlockPos();
            result = result * 59 + (($blockPos == null) ? 43 : $blockPos.hashCode());
            result = result * 59 + this.getProgress();
            result = result * 59 + this.getBreakID();
            return result;
        }
        
        @Override
        public String toString() {
            return "TreeFluidExtractorTile.WoodLodProgress(world=" + this.getWorld() + ", blockPos=" + this.getBlockPos() + ", progress=" + this.getProgress() + ", breakID=" + this.getBreakID() + ")";
        }
        
        static {
            WoodLodProgress.woodLodProgressList = new ArrayList<WoodLodProgress>();
        }
    }
}
