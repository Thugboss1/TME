// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.item.IBlockProvider;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemCobbleRod extends ItemMod implements IManaUsingItem, IBlockProvider
{
    static final int COST = 150;
    
    public ItemCobbleRod() {
        super("cobbleRod");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        return ItemDirtRod.place(player, world, pos, hand, side, par8, par9, par10, Blocks.field_150347_e, 150, 0.3f, 0.3f, 0.3f);
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean provideBlock(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta, final boolean doit) {
        return block == Blocks.field_150347_e && meta == 0 && (!doit || ManaItemHandler.requestManaExactForTool(requestor, player, 150, true));
    }
    
    @Override
    public int getBlockCount(final EntityPlayer player, final ItemStack requestor, final ItemStack stack, final Block block, final int meta) {
        if (block == Blocks.field_150347_e && meta == 0) {
            return -1;
        }
        return 0;
    }
}
