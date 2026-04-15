// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import vazkii.botania.api.item.IExoflameHeatable;
import net.minecraft.block.BlockFurnace;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileExoflame extends SubTileFunctional
{
    private static final int RANGE = 5;
    private static final int RANGE_Y = 2;
    private static final int COST = 300;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K) {
            return;
        }
        boolean did = false;
        for (final BlockPos pos : BlockPos.func_177980_a(this.getPos().func_177982_a(-5, -2, -5), this.getPos().func_177982_a(5, 2, 5))) {
            final TileEntity tile = this.supertile.func_145831_w().func_175625_s(pos);
            final Block block = this.supertile.func_145831_w().func_180495_p(pos).func_177230_c();
            if (tile != null) {
                if (tile instanceof TileEntityFurnace && (block == Blocks.field_150460_al || block == Blocks.field_150470_am)) {
                    final TileEntityFurnace furnace = (TileEntityFurnace)tile;
                    final boolean canSmelt = canFurnaceSmelt(furnace);
                    if (!canSmelt || this.mana <= 2) {
                        continue;
                    }
                    if (furnace.func_174887_a_(0) < 2) {
                        if (furnace.func_174887_a_(0) == 0) {
                            BlockFurnace.func_176446_a(true, this.supertile.func_145831_w(), pos);
                        }
                        furnace.func_174885_b(0, 200);
                        this.mana = Math.max(0, this.mana - 300);
                    }
                    if (this.ticksExisted % 2 == 0) {
                        furnace.func_174885_b(2, Math.min(199, furnace.func_174887_a_(2) + 1));
                    }
                    did = true;
                    if (this.mana <= 0) {
                        break;
                    }
                    continue;
                }
                else {
                    if (!(tile instanceof IExoflameHeatable)) {
                        continue;
                    }
                    final IExoflameHeatable heatable = (IExoflameHeatable)tile;
                    if (!heatable.canSmelt() || this.mana <= 2) {
                        continue;
                    }
                    if (heatable.getBurnTime() == 0) {
                        heatable.boostBurnTime();
                        this.mana = Math.max(0, this.mana - 300);
                    }
                    if (this.ticksExisted % 2 == 0) {
                        heatable.boostCookTime();
                    }
                    if (this.mana <= 0) {
                        break;
                    }
                    continue;
                }
            }
        }
        if (did) {
            this.sync();
        }
    }
    
    public static boolean canFurnaceSmelt(final TileEntityFurnace furnace) {
        if (furnace.func_70301_a(0).func_190926_b()) {
            return false;
        }
        final ItemStack itemstack = FurnaceRecipes.func_77602_a().func_151395_a(furnace.func_70301_a(0));
        if (itemstack.func_190926_b()) {
            return false;
        }
        if (furnace.func_70301_a(2).func_190926_b()) {
            return true;
        }
        if (!furnace.func_70301_a(2).func_77969_a(itemstack)) {
            return false;
        }
        final int result = furnace.func_70301_a(2).func_190916_E() + itemstack.func_190916_E();
        return result <= 64 && result <= itemstack.func_77976_d();
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 5);
    }
    
    @Override
    public int getMaxMana() {
        return 300;
    }
    
    @Override
    public int getColor() {
        return 6690304;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.exoflame;
    }
}
