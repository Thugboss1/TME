// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.world;

import java.util.Arrays;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import org.jetbrains.annotations.NotNull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fluids.Fluid;
import java.util.Iterator;
import java.util.Collection;
import java.util.PriorityQueue;
import java.util.Comparator;
import com.buuz135.industrial.utils.BlockUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidUtil;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraftforge.fluids.FluidRegistry;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.math.BlockPos;
import java.util.Queue;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class FluidPumpTile extends WorkingAreaElectricMachine
{
    private static final String NBT_FLUID = "Fluid";
    private static final String NBT_WORK = "Work";
    private IFluidTank tank;
    private String fluid;
    private Queue<BlockPos> allBlocks;
    private boolean isWorkFinished;
    private int lowestY;
    
    public FluidPumpTile() {
        super(FluidPumpTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.tank = this.addSimpleFluidTank(32000, "output tank", EnumDyeColor.ORANGE, 50, 25, FluidTankType.OUTPUT, fluidStack -> false, fluidStack -> true);
        this.isWorkFinished = false;
        this.lowestY = 256;
    }
    
    @Override
    public void protectedUpdate() {
        super.protectedUpdate();
        if (this.fluid == null && FluidRegistry.lookupFluidForBlock(this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(0, -1, 0)).func_177230_c()) != null) {
            this.fluid = FluidRegistry.lookupFluidForBlock(this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(0, -1, 0)).func_177230_c()).getName();
        }
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q()) || this.isWorkFinished || this.fluid == null) {
            return 0.0f;
        }
        if (this.tank.getFluidAmount() + 1000 > this.tank.getCapacity()) {
            return 0.0f;
        }
        if (this.lowestY == this.field_174879_c.func_177956_o()) {
            this.isWorkFinished = true;
            this.allBlocks = null;
            return 0.0f;
        }
        if (this.allBlocks == null || this.allBlocks.isEmpty()) {
            this.fillCache();
        }
        BlockPos peeked;
        for (peeked = this.allBlocks.peek(); !this.allBlocks.isEmpty() && (this.field_145850_b.func_189509_E(peeked) || !this.isBlockSameFluid(peeked) || this.field_145850_b.func_180495_p(peeked).func_177230_c().func_176201_c(this.field_145850_b.func_180495_p(peeked)) != 0); peeked = this.allBlocks.peek()) {
            this.allBlocks.poll();
            if (!this.allBlocks.isEmpty()) {}
        }
        if (peeked == null) {
            return 0.0f;
        }
        if (this.field_145850_b.func_175625_s(peeked) != null) {
            return 0.0f;
        }
        final IFluidHandler handler = FluidUtil.getFluidHandler(this.field_145850_b, peeked, (EnumFacing)null);
        final FluidStack fluid = handler.drain(1000, true);
        if (fluid != null) {
            if (BlockRegistry.fluidPumpBlock.isReplaceFluidWithCobble()) {
                if (this.field_145850_b.func_175656_a(peeked, Blocks.field_150347_e.func_176223_P())) {
                    this.tank.fill(fluid, true);
                }
            }
            else if (this.field_145850_b.func_175698_g(peeked)) {
                this.tank.fill(fluid, true);
            }
            this.allBlocks.poll();
            return 1.0f;
        }
        return 0.0f;
    }
    
    private void fillCache() {
        int lowerY = this.func_174877_v().func_177956_o();
        for (BlockPos checking : BlockUtils.getBlockPosInAABB(this.getWorkingArea())) {
            final BlockPos blockPos = checking;
            while (this.isBlockSameFluid(checking)) {
                checking = checking.func_177977_b();
            }
            if (checking.func_177956_o() < lowerY) {
                lowerY = checking.func_177956_o();
            }
        }
        this.lowestY = lowerY + 1;
        if (this.allBlocks == null) {
            this.allBlocks = new PriorityQueue<BlockPos>(Comparator.comparingDouble(value -> ((BlockPos)value).func_177957_d((double)this.field_174879_c.func_177958_n(), (double)this.lowestY, (double)this.field_174879_c.func_177952_p())).reversed());
        }
        this.allBlocks.addAll((Collection<?>)BlockUtils.getBlockPosInAABB(this.getWorkingArea().func_72317_d(0.0, (double)(this.lowestY - this.func_174877_v().func_177956_o() + 1), 0.0)));
        this.allBlocks.removeIf(pos1 -> !this.isBlockSameFluid(pos1));
    }
    
    private boolean isBlockSameFluid(final BlockPos pos) {
        final Fluid fluid = FluidRegistry.lookupFluidForBlock(this.field_145850_b.func_180495_p(pos).func_177230_c());
        return fluid != null && fluid.getName().equals(this.fluid);
    }
    
    @Override
    public AxisAlignedBB getWorkingArea() {
        return new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 1)).func_72317_d(0.0, -1.0, 0.0).func_72314_b(Math.ceil(this.getRadius() * this.getRadius() / 2.0f), 0.0, Math.ceil(this.getRadius() * this.getRadius() / 2.0f));
    }
    
    @NotNull
    public NBTTagCompound func_189515_b(@NotNull final NBTTagCompound compound) {
        final NBTTagCompound nbtTagCompound = super.func_189515_b(compound);
        nbtTagCompound.func_74757_a("Work", this.isWorkFinished);
        if (this.fluid != null) {
            nbtTagCompound.func_74778_a("Fluid", this.fluid);
        }
        return nbtTagCompound;
    }
    
    public void func_145839_a(@NotNull final NBTTagCompound compound) {
        this.fluid = null;
        this.isWorkFinished = compound.func_74767_n("Work");
        if (compound.func_74764_b("Fluid")) {
            this.fluid = compound.func_74779_i("Fluid");
        }
        if (this.fluid != null && !FluidRegistry.isFluidRegistered(this.fluid)) {
            this.fluid = null;
        }
        super.func_145839_a(compound);
    }
    
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces(container);
        pieces.add((IGuiContainerPiece)new BasicRenderedGuiPiece(95, 22, 54, 20, null, 0, 0) {
            public void drawForegroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
                super.drawForegroundLayer((BasicTeslaGuiContainer)container, guiX, guiY, mouseX, mouseY);
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)(this.getLeft() + 2), (float)(this.getTop() + 8), 0.0f);
                GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f);
                final FontRenderer renderer = Minecraft.func_71410_x().field_71466_p;
                ItemStackUtils.renderItemIntoGUI((FluidPumpTile.this.fluid == null) ? new ItemStack(Items.field_151133_ar) : FluidUtil.getFilledBucket(new FluidStack(FluidRegistry.getFluid(FluidPumpTile.this.fluid), 1000)), 34, -5, 7);
                renderer.func_78276_b(TextFormatting.DARK_GRAY + new TextComponentTranslation("text.industrialforegoing.display.filter", new Object[0]).func_150260_c(), 0, 0, 16777215);
                GlStateManager.func_179121_F();
            }
            
            public void drawForegroundTopLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
                super.drawForegroundTopLayer((BasicTeslaGuiContainer)container, guiX, guiY, mouseX, mouseY);
                if (this.isInside((BasicTeslaGuiContainer)container, mouseX, mouseY)) {
                    container.drawTooltip((List)Arrays.asList((FluidPumpTile.this.fluid != null) ? FluidRegistry.getFluid(FluidPumpTile.this.fluid).getLocalizedName(new FluidStack(FluidRegistry.getFluid(FluidPumpTile.this.fluid), 1000)) : new TextComponentTranslation("text.industrialforegoing.display.empty", new Object[0]).func_150260_c()), mouseX - guiX, mouseY - guiY);
                }
            }
        });
        return pieces;
    }
    
    @Override
    public int getActionsWork() {
        return 1;
    }
}
