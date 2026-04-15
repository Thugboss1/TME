// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.TileAltar;
import net.minecraft.util.text.TextComponentTranslation;
import WayofTime.bloodmagic.util.helper.NumeralHelper;
import net.minecraft.util.math.RayTraceResult;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.util.ChatUtil;
import net.minecraft.util.text.ITextComponent;
import WayofTime.bloodmagic.iface.IDocumentedBlock;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.altar.AltarTier;
import WayofTime.bloodmagic.altar.IAltarManipulator;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemSanguineBook extends Item implements IVariantProvider, IAltarManipulator
{
    private AltarTier currentDisplayedTier;
    
    public ItemSanguineBook() {
        this.currentDisplayedTier = AltarTier.ONE;
        this.func_77655_b("bloodmagic.sanguineBook");
        this.func_77637_a(BloodMagic.TAB_BM);
        this.func_77625_d(1);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
        }
        final IBlockState hitState = world.func_180495_p(pos);
        if (player.func_70093_af() && hitState.func_177230_c() instanceof IDocumentedBlock) {
            this.trySetDisplayedTier(world, pos);
            final IDocumentedBlock documentedBlock = (IDocumentedBlock)hitState.func_177230_c();
            final List<ITextComponent> docs = documentedBlock.getDocumentation(player, world, pos, hitState);
            if (!docs.isEmpty()) {
                ChatUtil.sendNoSpam(player, (ITextComponent[])docs.toArray(new ITextComponent[docs.size()]));
                return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
            }
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        stack = NBTHelper.checkNBT(stack);
        final RayTraceResult rayTrace = this.func_77621_a(world, player, false);
        if (rayTrace == null || rayTrace.field_72313_a == RayTraceResult.Type.MISS || rayTrace.field_72313_a == RayTraceResult.Type.ENTITY) {
            if (stack.func_77978_p().func_74762_e("currentTier") >= AltarTier.MAXTIERS - 1) {
                stack.func_77978_p().func_74768_a("currentTier", 0);
            }
            else {
                stack.func_77978_p().func_74768_a("currentTier", stack.func_77978_p().func_74762_e("currentTier") + 1);
            }
            this.currentDisplayedTier = AltarTier.values()[stack.func_77978_p().func_74762_e("currentTier")];
            player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.altarMaker.setTier", new Object[] { NumeralHelper.toRoman(stack.func_77978_p().func_74762_e("currentTier") + 1) }), true);
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public boolean trySetDisplayedTier(final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        return !(tile instanceof TileAltar) || !((TileAltar)tile).setCurrentTierDisplayed(this.currentDisplayedTier);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.book.shifting", new Object[0]));
        tooltip.add(TextFormatting.OBFUSCATED + "~ILikeTehNutsAndICannotLie");
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentTier", stack.func_77978_p().func_74762_e("currentTier") + 1));
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
