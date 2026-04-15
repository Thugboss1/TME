// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.util.ChatUtil;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.util.NonNullList;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import java.util.Iterator;
import WayofTime.bloodmagic.ritual.Ritual;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.soul.IDiscreteDemonWill;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import java.util.ArrayList;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.ritual.EnumRitualReaderState;
import java.util.Collection;
import java.util.Arrays;
import org.lwjgl.input.Keyboard;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemRitualReader extends Item implements IVariantProvider
{
    public static final String tooltipBase = "tooltip.bloodmagic.ritualReader.";
    
    public ItemRitualReader() {
        this.func_77655_b("bloodmagic.ritualReader");
        this.func_77625_d(1);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag tooltipFlag) {
        if (!stack.func_77942_o()) {
            return;
        }
        final EnumRitualReaderState state = this.getState(stack);
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.ritualReader.currentState", TextHelper.localizeEffect("tooltip.bloodmagic.ritualReader." + state.toString().toLowerCase(), new Object[0])));
        tooltip.add("");
        final boolean sneaking = Keyboard.isKeyDown(54) || Keyboard.isKeyDown(42);
        if (sneaking) {
            tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect("tooltip.bloodmagic.ritualReader.desc." + state.toString().toLowerCase(), new Object[0]))));
        }
        else {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.extraInfo", new Object[0]));
        }
        super.func_77624_a(stack, world, (List)tooltip, tooltipFlag);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final RayTraceResult ray = this.func_77621_a(world, player, false);
        if (ray != null && ray.field_72313_a == RayTraceResult.Type.BLOCK) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        if (player.func_70093_af()) {
            if (!world.field_72995_K) {
                this.cycleReader(stack, player);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            final EnumRitualReaderState state = this.getState(stack);
            TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof IMasterRitualStone) {
                final IMasterRitualStone master = (IMasterRitualStone)tile;
                if (master.getCurrentRitual() == null) {
                    super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
                }
                this.setMasterBlockPos(stack, pos);
                this.setBlockPos(stack, BlockPos.field_177992_a);
                switch (state) {
                    case INFORMATION: {
                        master.provideInformationOfRitualToPlayer(player);
                        break;
                    }
                    case SET_AREA: {
                        if (player.func_70093_af() && player.func_184586_b(EnumHand.OFF_HAND).func_77973_b() instanceof ItemBloodOrb) {
                            final Ritual ritual = master.getCurrentRitual();
                            for (final String range : ritual.getListOfRanges()) {
                                final AreaDescriptor aabb = ritual.getBlockRange(range);
                                master.setBlockRange(range, aabb);
                            }
                            break;
                        }
                        String range2 = this.getCurrentBlockRange(stack);
                        if (range2 == null || range2.isEmpty() || player.func_70093_af()) {
                            final String newRange = range2 = master.getNextBlockRange(range2);
                            this.setCurrentBlockRange(stack, newRange);
                        }
                        master.provideInformationOfRangeToPlayer(player, range2);
                        break;
                    }
                    case SET_WILL_TYPES: {
                        final List<EnumDemonWillType> typeList = new ArrayList<EnumDemonWillType>();
                        final NonNullList<ItemStack> inv = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
                        for (int i = 0; i < 9; ++i) {
                            final ItemStack testStack = (ItemStack)inv.get(i);
                            if (!testStack.func_190926_b()) {
                                if (testStack.func_77973_b() instanceof IDiscreteDemonWill) {
                                    final EnumDemonWillType type = ((IDiscreteDemonWill)testStack.func_77973_b()).getType(testStack);
                                    if (!typeList.contains(type)) {
                                        typeList.add(type);
                                    }
                                }
                            }
                        }
                        master.setActiveWillConfig(player, typeList);
                        master.provideInformationOfWillConfigToPlayer(player, typeList);
                        break;
                    }
                }
                return EnumActionResult.FAIL;
            }
            if (state == EnumRitualReaderState.SET_AREA) {
                final BlockPos masterPos = this.getMasterBlockPos(stack);
                if (!masterPos.equals((Object)BlockPos.field_177992_a)) {
                    final BlockPos containedPos = this.getBlockPos(stack);
                    if (containedPos.equals((Object)BlockPos.field_177992_a)) {
                        final BlockPos pos2 = pos.func_177973_b((Vec3i)masterPos);
                        this.setBlockPos(stack, pos2);
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("ritual.bloodmagic.blockRange.firstBlock", new Object[0]), true);
                    }
                    else {
                        tile = world.func_175625_s(masterPos);
                        if (tile instanceof IMasterRitualStone) {
                            final IMasterRitualStone master2 = (IMasterRitualStone)tile;
                            final BlockPos pos3 = pos.func_177973_b((Vec3i)masterPos);
                            String range3 = this.getCurrentBlockRange(stack);
                            if (range3 == null || range3.isEmpty()) {
                                final String newRange2 = range3 = master2.getNextBlockRange(range3);
                                this.setCurrentBlockRange(stack, newRange2);
                            }
                            final Ritual ritual2 = master2.getCurrentRitual();
                            final int maxHorizontalRange = ritual2.getMaxHorizontalRadiusForRange(range3, null, null);
                            final int maxVerticalRange = ritual2.getMaxVerticalRadiusForRange(range3, null, null);
                            final int maxVolume = ritual2.getMaxVolumeForRange(range3, null, null);
                            switch (master2.setBlockRangeByBounds(player, range3, containedPos, pos3)) {
                                case SUCCESS: {
                                    player.func_146105_b((ITextComponent)new TextComponentTranslation("ritual.bloodmagic.blockRange.success", new Object[0]), true);
                                    break;
                                }
                                case NOT_WITHIN_BOUNDARIES: {
                                    player.func_146105_b((ITextComponent)new TextComponentTranslation("ritual.bloodmagic.blockRange.tooFar", new Object[] { maxVerticalRange, maxHorizontalRange }), false);
                                    break;
                                }
                                case VOLUME_TOO_LARGE: {
                                    player.func_146105_b((ITextComponent)new TextComponentTranslation("ritual.bloodmagic.blockRange.tooBig", new Object[] { maxVolume }), false);
                                    break;
                                }
                                default: {
                                    player.func_146105_b((ITextComponent)new TextComponentTranslation("ritual.bloodmagic.blockRange.noRange", new Object[0]), false);
                                    break;
                                }
                            }
                        }
                        this.setBlockPos(stack, BlockPos.field_177992_a);
                    }
                }
            }
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public BlockPos getBlockPos(ItemStack stack) {
        stack = NBTHelper.checkNBT(stack);
        return new BlockPos(stack.func_77978_p().func_74762_e("xCoord"), stack.func_77978_p().func_74762_e("yCoord"), stack.func_77978_p().func_74762_e("zCoord"));
    }
    
    public ItemStack setBlockPos(ItemStack stack, final BlockPos pos) {
        stack = NBTHelper.checkNBT(stack);
        final NBTTagCompound itemTag = stack.func_77978_p();
        itemTag.func_74768_a("xCoord", pos.func_177958_n());
        itemTag.func_74768_a("yCoord", pos.func_177956_o());
        itemTag.func_74768_a("zCoord", pos.func_177952_p());
        return stack;
    }
    
    public BlockPos getMasterBlockPos(ItemStack stack) {
        stack = NBTHelper.checkNBT(stack);
        return new BlockPos(stack.func_77978_p().func_74762_e("xCoordmaster"), stack.func_77978_p().func_74762_e("yCoordmaster"), stack.func_77978_p().func_74762_e("zCoordmaster"));
    }
    
    public ItemStack setMasterBlockPos(ItemStack stack, final BlockPos pos) {
        stack = NBTHelper.checkNBT(stack);
        final NBTTagCompound itemTag = stack.func_77978_p();
        itemTag.func_74768_a("xCoordmaster", pos.func_177958_n());
        itemTag.func_74768_a("yCoordmaster", pos.func_177956_o());
        itemTag.func_74768_a("zCoordmaster", pos.func_177952_p());
        return stack;
    }
    
    public String getCurrentBlockRange(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74779_i("range");
    }
    
    public void setCurrentBlockRange(final ItemStack stack, final String range) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74778_a("range", range);
    }
    
    public void cycleReader(final ItemStack stack, final EntityPlayer player) {
        final EnumRitualReaderState prevState = this.getState(stack);
        final int val = prevState.ordinal();
        final int nextVal = (val + 1 >= EnumRitualReaderState.values().length) ? 0 : (val + 1);
        final EnumRitualReaderState nextState = EnumRitualReaderState.values()[nextVal];
        this.setState(stack, nextState);
        this.notifyPlayerOfStateChange(nextState, player);
    }
    
    public void notifyPlayerOfStateChange(final EnumRitualReaderState state, final EntityPlayer player) {
        ChatUtil.sendNoSpam(player, (ITextComponent)new TextComponentTranslation("tooltip.bloodmagic.ritualReader.currentState", new Object[] { new TextComponentTranslation("tooltip.bloodmagic.ritualReader." + state.toString().toLowerCase(), new Object[0]) }));
    }
    
    public void setState(final ItemStack stack, final EnumRitualReaderState state) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74768_a("ritualReaderState", state.ordinal());
    }
    
    public EnumRitualReaderState getState(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
            return EnumRitualReaderState.INFORMATION;
        }
        final NBTTagCompound tag = stack.func_77978_p();
        return EnumRitualReaderState.values()[tag.func_74762_e("ritualReaderState")];
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
