// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.item;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.item.Item;
import net.minecraft.util.text.ITextComponent;
import li.cil.scannable.common.config.Constants;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.Minecraft;
import li.cil.scannable.common.config.Settings;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import li.cil.scannable.util.BlockUtils;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import li.cil.scannable.common.init.Items;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;

public final class ItemScannerModuleBlockConfigurable extends AbstractItemScannerModuleBlock
{
    private static final String TAG_BLOCK = "block";
    private static final String TAG_METADATA = "meta";
    
    @Nullable
    public static IBlockState getBlockState(final ItemStack stack) {
        if (!Items.isModuleBlock(stack)) {
            return null;
        }
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null || !nbt.func_150297_b("block", 8) || !nbt.func_150297_b("meta", 3)) {
            return null;
        }
        final ResourceLocation blockName = new ResourceLocation(nbt.func_74779_i("block"));
        final Block block = (Block)ForgeRegistries.BLOCKS.getValue(blockName);
        if (block == null || block == Blocks.field_150350_a) {
            return null;
        }
        final int blockMeta = nbt.func_74762_e("meta");
        return block.func_176203_a(blockMeta);
    }
    
    private static void setBlockState(final ItemStack stack, final IBlockState state) {
        NBTTagCompound nbt;
        if (!stack.func_77942_o()) {
            stack.func_77982_d(nbt = new NBTTagCompound());
        }
        else {
            nbt = stack.func_77978_p();
        }
        assert nbt != null;
        final ResourceLocation blockName = state.func_177230_c().getRegistryName();
        if (blockName == null) {
            return;
        }
        nbt.func_74778_a("block", blockName.toString());
        nbt.func_74768_a("meta", state.func_177230_c().func_176201_c(state));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final IBlockState state = getBlockState(stack);
        if (state == null) {
            tooltip.add(I18n.func_135052_a("tooltip.scannable.module_block", new Object[0]));
        }
        else {
            final ItemStack blockStack = BlockUtils.getItemStackFromState(state, world);
            if (!blockStack.func_190926_b()) {
                tooltip.add(I18n.func_135052_a("tooltip.scannable.module_block.name", new Object[] { blockStack.func_82833_r() }));
            }
            else {
                tooltip.add(I18n.func_135052_a("tooltip.scannable.module_block.name", new Object[] { state.func_177230_c().func_149732_F() }));
            }
        }
        super.func_77624_a(stack, world, tooltip, flag);
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return false;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.func_175667_e(pos)) {
            return EnumActionResult.PASS;
        }
        if (world.func_175623_d(pos)) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState state = world.func_180495_p(pos).func_185899_b((IBlockAccess)world, pos);
        if (Settings.getBlockBlacklistSet().contains(state.func_177230_c())) {
            if (world.field_72995_K) {
                Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146234_a((ITextComponent)new TextComponentTranslation("message.scannable.block_blacklisted", new Object[0]), Constants.CHAT_LINE_ID);
            }
            player.func_184811_cZ().func_185145_a((Item)this, 10);
            return EnumActionResult.SUCCESS;
        }
        setBlockState(stack, state);
        return EnumActionResult.SUCCESS;
    }
}
