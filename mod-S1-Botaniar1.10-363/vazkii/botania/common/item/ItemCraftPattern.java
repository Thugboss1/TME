// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.TileCraftCrate;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemCraftPattern extends ItemMod
{
    public ItemCraftPattern() {
        super("craftPattern");
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer p, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float xs, final float ys, final float zs) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile instanceof TileCraftCrate) {
            final TileCraftCrate crate = (TileCraftCrate)tile;
            crate.pattern = p.func_184586_b(hand).func_77952_i();
            world.func_184138_a(pos, world.func_180495_p(pos), world.func_180495_p(pos), 8);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < TileCraftCrate.PATTERNS.length; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 9, "craftPattern");
    }
}
