// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.material;

import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockColored;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.item.Item16Colors;

public class ItemDye extends Item16Colors
{
    public ItemDye() {
        super("dye");
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        final ItemStack stack = player.func_184586_b(hand);
        final Block block = world.func_180495_p(pos).func_177230_c();
        final EnumDyeColor color = EnumDyeColor.func_176764_b(stack.func_77952_i());
        if ((block == Blocks.field_150325_L && color != world.func_180495_p(pos).func_177229_b((IProperty)BlockColored.field_176581_a)) || (block == Blocks.field_150404_cg && color != world.func_180495_p(pos).func_177229_b((IProperty)BlockCarpet.field_176330_a))) {
            world.func_180501_a(pos, world.func_180495_p(pos).func_177226_a((IProperty)((block == Blocks.field_150325_L) ? BlockColored.field_176581_a : BlockCarpet.field_176330_a), (Comparable)color), 3);
            stack.func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IManaPool) {
            final IManaPool pool = (IManaPool)tile;
            if (color != pool.getColor()) {
                pool.setColor(color);
                stack.func_190918_g(1);
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase target, final EnumHand hand) {
        if (target instanceof EntitySheep) {
            final EntitySheep entitysheep = (EntitySheep)target;
            final EnumDyeColor i = EnumDyeColor.func_176764_b(stack.func_77952_i());
            if (!entitysheep.func_70892_o() && entitysheep.func_175509_cj() != i) {
                entitysheep.func_175512_b(i);
                stack.func_190918_g(1);
            }
            return true;
        }
        return false;
    }
}
