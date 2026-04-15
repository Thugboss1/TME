// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.tiles.crafting;

import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import thaumcraft.common.blocks.devices.BlockInlay;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import thaumcraft.common.tiles.TileThaumcraftInventory;

public class TilePedestal extends TileThaumcraftInventory
{
    public TilePedestal() {
        super(1);
        this.syncedSlots = new int[] { 0 };
    }
    
    @Override
    public int func_70297_j_() {
        return 1;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), (double)(this.func_174877_v().func_177958_n() + 1), (double)(this.func_174877_v().func_177956_o() + 2), (double)(this.func_174877_v().func_177952_p() + 1));
    }
    
    @Override
    public boolean func_94041_b(final int par1, final ItemStack stack2) {
        return stack2.func_190926_b() || this.func_70301_a(par1).func_190926_b();
    }
    
    public void setInventorySlotContentsFromInfusion(final int par1, final ItemStack stack2) {
        this.func_70299_a(par1, stack2);
        this.func_70296_d();
        if (!this.field_145850_b.field_72995_K) {
            this.syncTile(false);
        }
    }
    
    public BlockPos findInstabilityMitigator() {
        if (this.func_145832_p() > 0) {
            final BlockPos pp = this.seekSourceRecursive(this.field_174879_c, this.func_145832_p());
            if (pp != null) {
                return pp;
            }
        }
        return null;
    }
    
    private BlockPos seekSourceRecursive(final BlockPos pos, final int lastCharge) {
        for (final EnumFacing face : EnumFacing.field_176754_o) {
            final BlockPos pp = pos.func_177972_a(face);
            final int ss = BlockInlay.getSourceStrengthAt((IBlockAccess)this.field_145850_b, pp);
            if (ss >= 5) {
                return pp;
            }
            final IBlockState bs = this.field_145850_b.func_180495_p(pp);
            if (bs.func_177228_b().containsKey((Object)BlockInlay.CHARGE)) {
                final int charge = (int)bs.func_177229_b((IProperty)BlockInlay.CHARGE);
                if (charge > lastCharge) {
                    final BlockPos ob = this.seekSourceRecursive(pp, charge);
                    if (ob != null) {
                        return ob;
                    }
                }
            }
        }
        return null;
    }
    
    public boolean func_145842_c(final int i, final int j) {
        if (i == 11) {
            if (this.field_145850_b.field_72995_K) {
                FXDispatcher.INSTANCE.drawBamf(this.field_174879_c.func_177984_a(), 0.75f, 0.0f, 0.5f, true, true, null);
            }
            return true;
        }
        if (i == 12) {
            if (this.field_145850_b.field_72995_K) {
                FXDispatcher.INSTANCE.drawBamf(this.field_174879_c.func_177984_a(), true, true, null);
            }
            return true;
        }
        if (i == 5) {
            if (this.field_145850_b.field_72995_K) {
                FXDispatcher.INSTANCE.drawPedestalShield(this.field_174879_c);
            }
            return true;
        }
        return super.func_145842_c(i, j);
    }
}
