// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.misc;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.items.TeslaWrench;
import com.buuz135.industrial.proxy.client.infopiece.BlackHoleInfoPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.proxy.client.infopiece.IHasDisplayStack;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class BlackHoleTankTile extends CustomSidedTileEntity implements IHasDisplayStack
{
    private IFluidTank tank;
    private boolean hadFluid;
    
    public BlackHoleTankTile() {
        super(BlackHoleTankTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.tank = this.addSimpleFluidTank(Integer.MAX_VALUE, "Tank", EnumDyeColor.CYAN, 6, 25, FluidTankType.BOTH, fluidStack -> true, fluidStack -> true);
    }
    
    protected void innerUpdate() {
        if (this.hadFluid != this.tank.getFluidAmount() > 0) {
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
            this.hadFluid = (this.tank.getFluidAmount() > 0);
        }
    }
    
    protected boolean supportsAddons() {
        return false;
    }
    
    @Override
    public ItemStack getItemStack() {
        if (this.tank.getFluid() == null || FluidUtil.getFilledBucket(this.tank.getFluid()).func_190926_b()) {
            return new ItemStack(Items.field_151133_ar);
        }
        return FluidUtil.getFilledBucket(this.tank.getFluid());
    }
    
    @Override
    public int getAmount() {
        return this.tank.getFluidAmount();
    }
    
    @Override
    public String getDisplayNameUnlocalized() {
        return (this.tank.getFluid() == null) ? "text.industrialforegoing.display.empty" : this.tank.getFluid().getLocalizedName();
    }
    
    @Override
    public int getDisplayAmount() {
        return this.getAmount();
    }
    
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> list = super.getGuiContainerPieces(container);
        list.add((IGuiContainerPiece)new BlackHoleInfoPiece(this, 44, 25));
        return list;
    }
    
    public IFluidTank getTank() {
        return this.tank;
    }
    
    public boolean getAllowRedstoneControl() {
        return false;
    }
    
    protected boolean getShowPauseDrawerPiece() {
        return false;
    }
    
    @NotNull
    public EnumActionResult onWrenchUse(@NotNull final TeslaWrench wrench, @NotNull final EntityPlayer player, @NotNull final World world, @NotNull final BlockPos pos, @NotNull final EnumHand hand, @NotNull final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.PASS;
    }
}
