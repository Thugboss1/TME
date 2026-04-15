// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDevices;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.client.ClientUtils;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import blusunrize.immersiveengineering.common.Config;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemCoresample extends ItemIEBase
{
    public ItemCoresample() {
        super("coresample", 1, new String[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable World world, final List<String> list, final ITooltipFlag flag) {
        if (ItemNBTHelper.hasKey(stack, "coords")) {
            if (ItemNBTHelper.hasKey(stack, "mineral")) {
                final String mineral = ItemNBTHelper.getString(stack, "mineral");
                final String unloc = "desc.immersiveengineering.info.mineral." + mineral;
                final String loc = I18n.func_135052_a(unloc, new Object[0]);
                list.add(I18n.func_135052_a("chat.immersiveengineering.info.coresample.mineral", new Object[] { unloc.equals(loc) ? mineral : loc }));
            }
            else {
                list.add(I18n.func_135052_a("chat.immersiveengineering.info.coresample.noMineral", new Object[0]));
            }
            final int[] coords = ItemNBTHelper.getIntArray(stack, "coords");
            final boolean singleplayer = Minecraft.func_71410_x().func_71356_B();
            if (world == null || world.field_73011_w.getDimension() != 0) {
                final World clientWorld = (World)Minecraft.func_71410_x().field_71441_e;
                if (clientWorld != null && clientWorld.field_73011_w.getDimension() == coords[0]) {
                    world = clientWorld;
                }
            }
            final String s0 = coords[1] * 16 + ", " + coords[2] * 16;
            final String s2 = coords[1] * 16 + 16 + ", " + (coords[2] * 16 + 16);
            String s3;
            if (world != null && world.field_73011_w != null) {
                String name = world.field_73011_w.func_186058_p().func_186065_b();
                if (name.toLowerCase(Locale.ENGLISH).startsWith("the ")) {
                    name = name.substring(4);
                }
                s3 = name.substring(0, 1).toUpperCase(Locale.ENGLISH) + name.substring(1);
            }
            else {
                s3 = "Dimension " + coords[0];
            }
            list.add(s3);
            if (Config.IEConfig.coreSampleCoords) {
                list.add(I18n.func_135052_a("chat.immersiveengineering.info.coresample.pos", new Object[] { s0, s2, "" }));
            }
            if (ItemNBTHelper.hasKey(stack, "infinite")) {
                list.add(I18n.func_135052_a("chat.immersiveengineering.info.coresample.infinite", new Object[0]));
            }
            else if (ItemNBTHelper.hasKey(stack, "depletion")) {
                list.add(I18n.func_135052_a("chat.immersiveengineering.info.coresample.yield", new Object[] { ExcavatorHandler.mineralVeinCapacity - ItemNBTHelper.getInt(stack, "depletion") }));
            }
            final boolean hasStamp = ItemNBTHelper.hasKey(stack, "timestamp");
            if (hasStamp && world != null) {
                final long timestamp = ItemNBTHelper.getLong(stack, "timestamp");
                final long dist = world.func_82737_E() - timestamp;
                if (dist < 0L) {
                    list.add("Somehow this sample is dated in the future...are you a time traveller?!");
                }
                else {
                    list.add(I18n.func_135052_a("chat.immersiveengineering.info.coresample.timestamp", new Object[] { ClientUtils.fomatTimestamp(dist, ClientUtils.TimestampFormat.DHM) }));
                }
            }
            else if (hasStamp) {
                list.add(I18n.func_135052_a("chat.immersiveengineering.info.coresample.timezone", new Object[0]));
            }
            else {
                list.add(I18n.func_135052_a("chat.immersiveengineering.info.coresample.noTimestamp", new Object[0]));
            }
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_70093_af()) {
            return super.func_180614_a(player, world, pos, hand, side, hitX, hitY, hitZ);
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!block.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(side);
        }
        if (!stack.func_190926_b() && player.func_175151_a(pos, side, stack) && world.func_190527_a((Block)IEContent.blockStoneDevice, pos, false, side, (Entity)null)) {
            final IBlockState toolbox = IEContent.blockStoneDevice.func_176203_a(BlockTypes_StoneDevices.CORESAMPLE.getMeta());
            if (world.func_180501_a(pos, toolbox, 3)) {
                IEContent.blockStoneDevice.onIEBlockPlacedBy(world, pos, toolbox, side, hitX, hitY, hitZ, (EntityLivingBase)player, stack);
                final SoundType soundtype = world.func_180495_p(pos).func_177230_c().getSoundType(world.func_180495_p(pos), world, pos, (Entity)player);
                world.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
                stack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
}
