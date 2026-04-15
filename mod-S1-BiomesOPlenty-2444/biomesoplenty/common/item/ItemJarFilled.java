// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import java.util.Objects;
import net.minecraft.stats.StatList;
import net.minecraft.stats.StatBase;
import net.minecraft.entity.player.EntityPlayerMP;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.util.math.BlockPos;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemJarFilled extends Item
{
    public ItemJarFilled() {
        this.func_77627_a(true);
        this.func_77656_e(0);
        this.func_77625_d(1);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (final JarContents contents : JarContents.values()) {
                subItems.add((Object)new ItemStack((Item)this, 1, contents.ordinal()));
            }
        }
    }
    
    public int func_77647_b(final int metadata) {
        return metadata;
    }
    
    public JarContents getContentsType(final ItemStack stack) {
        final int meta = stack.func_77960_j();
        try {
            return JarContents.values()[meta];
        }
        catch (final Exception e) {
            return JarContents.HONEY;
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77658_a() + "_" + this.getContentsType(stack).func_176610_l();
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack heldStack = player.func_184586_b(hand);
        if (this.getContentsType(heldStack) != JarContents.BLUE_FIRE) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)heldStack);
        }
        final RayTraceResult raytraceresult = this.func_77621_a(world, player, false);
        if (raytraceresult == null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)heldStack);
        }
        if (raytraceresult.field_72313_a != RayTraceResult.Type.BLOCK) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)heldStack);
        }
        final BlockPos rayPos = raytraceresult.func_178782_a();
        if (!world.func_175660_a(player, rayPos)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)heldStack);
        }
        final boolean isReplaceable = world.func_180495_p(rayPos).func_177230_c().func_176200_f((IBlockAccess)world, rayPos);
        final BlockPos pos = (isReplaceable && raytraceresult.field_178784_b == EnumFacing.UP) ? rayPos : rayPos.func_177972_a(raytraceresult.field_178784_b);
        if (!player.func_175151_a(pos, raytraceresult.field_178784_b, heldStack)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)heldStack);
        }
        if (world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos) && world.func_180495_p(pos.func_177977_b()).func_185896_q()) {
            world.func_175656_a(pos, BOPBlocks.blue_fire.func_176223_P());
            this.emptyJar(player, hand);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)heldStack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)heldStack);
    }
    
    private void emptyJar(final EntityPlayer player, final EnumHand hand) {
        final ItemStack heldStack = player.func_184586_b(hand);
        final ItemStack emptyJar = new ItemStack(BOPItems.jar_empty);
        if (!player.field_71075_bZ.field_75098_d) {
            if (heldStack.func_190926_b()) {
                player.func_184611_a(hand, emptyJar);
            }
            else if (!player.field_71071_by.func_70441_a(emptyJar)) {
                player.func_71019_a(emptyJar, false);
            }
            else if (player instanceof EntityPlayerMP) {
                ((EntityPlayerMP)player).func_71120_a(player.field_71069_bz);
            }
            heldStack.func_190918_g(1);
            player.func_71029_a((StatBase)Objects.requireNonNull(StatList.func_188057_b((Item)this)));
        }
    }
    
    public enum JarContents implements IStringSerializable
    {
        HONEY, 
        BLUE_FIRE;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
