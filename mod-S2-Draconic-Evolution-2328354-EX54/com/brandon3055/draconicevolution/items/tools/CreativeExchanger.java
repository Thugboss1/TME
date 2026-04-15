// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import com.brandon3055.brandonscore.utils.InfoHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import com.brandon3055.brandonscore.utils.FacingUtils;
import java.util.ArrayList;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.BooleanConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.AOEConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.math.RayTraceResult;
import codechicken.lib.raytracer.RayTracer;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.keybinding.KeyBindings;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.IHudDisplay;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import com.brandon3055.brandonscore.items.ItemBCore;

public class CreativeExchanger extends ItemBCore implements IConfigurableItem, IHudDisplay
{
    public CreativeExchanger() {
        this.func_77625_d(1);
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        tooltip.add(TextFormatting.BLUE + "Use tool config gui to configure. " + TextFormatting.GOLD + "Key: \"" + KeyBindings.toolConfig.getDisplayName() + "\"");
        tooltip.add(TextFormatting.BLUE + "To cycle config profile press: " + TextFormatting.GOLD + KeyBindings.toolProfileChange.getDisplayName());
        tooltip.add(TextFormatting.BLUE + "Shift+Right Click to select block.");
        tooltip.add(TextFormatting.BLUE + "Shift+Right Click air for clear mode.");
        tooltip.add("");
        tooltip.add(TextFormatting.AQUA + "Right Click to replace blocks in matching configuration.");
        tooltip.add(TextFormatting.AQUA + "Left Click to replace single block.");
        tooltip.add("");
        tooltip.add(TextFormatting.DARK_RED + "This item may not be completely stable.");
        tooltip.add(TextFormatting.DARK_RED + "Please be responsible and don't try anything stupid!");
        tooltip.add(TextFormatting.DARK_PURPLE + "Added for BTM will probably be refined for survival later.");
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final RayTraceResult traceResult = RayTracer.retrace(player);
        if (traceResult != null && traceResult.field_72313_a == RayTraceResult.Type.BLOCK) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        if (player.func_70093_af()) {
            player.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.DARK_RED + "Clear Mode"));
            ItemNBTHelper.setString(stack, "BlockName", "");
            ItemNBTHelper.setByte(stack, "BlockData", (byte)0);
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (world.field_72995_K) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState prevState = world.func_180495_p(pos);
        if (player.func_70093_af()) {
            final String name = ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)prevState.func_177230_c())).toString();
            final int data = prevState.func_177230_c().func_176201_c(prevState);
            ItemNBTHelper.setString(stack, "BlockName", name);
            ItemNBTHelper.setByte(stack, "BlockData", (byte)data);
            final Item item = Item.func_150898_a(prevState.func_177230_c());
            if (item != null) {
                player.func_145747_a(new TextComponentString("Selected: " + new TextComponentTranslation(item.func_77667_c(new ItemStack(item, 1, data)) + ".name", new Object[0]).func_150254_d()).func_150255_a(new Style().func_150238_a(TextFormatting.GREEN)));
            }
            return EnumActionResult.SUCCESS;
        }
        final Block newBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(ItemNBTHelper.getString(stack, "BlockName", "")));
        final IBlockState newState = newBlock.func_176203_a((int)ItemNBTHelper.getByte(stack, "BlockData", (byte)0));
        final List<BlockPos> toReplace = getBlocksToReplace(stack, pos, world, side);
        boolean replaced = false;
        for (final BlockPos replacePos : toReplace) {
            world.func_175656_a(replacePos, newState);
            replaced = true;
        }
        if (replaced) {
            if (newState.func_177230_c() == Blocks.field_150350_a) {
                world.func_175718_b(2001, pos, Block.func_176210_f(prevState));
            }
            else {
                world.func_175718_b(2001, pos, Block.func_176210_f(newState));
            }
        }
        return EnumActionResult.SUCCESS;
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final Block newBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(ItemNBTHelper.getString(stack, "BlockName", "")));
        if (newBlock == Blocks.field_150350_a) {
            if (player.field_70170_p.field_72995_K) {
                player.func_145747_a(new TextComponentString("[ERROR-404] Set Block not Found").func_150255_a(new Style().func_150238_a(TextFormatting.DARK_RED)));
            }
            return false;
        }
        final IBlockState currentState = player.field_70170_p.func_180495_p(pos);
        final IBlockState newState = newBlock.func_176203_a((int)ItemNBTHelper.getByte(stack, "BlockData", (byte)0));
        if (newState == currentState) {
            return false;
        }
        player.field_70170_p.func_175656_a(pos, newState);
        player.field_70170_p.func_175718_b(2001, pos, Block.func_176210_f(newState));
        player.field_70170_p.func_175685_c(pos, newBlock, true);
        return true;
    }
    
    public boolean func_150897_b(final IBlockState blockIn) {
        return false;
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        registry.register(stack, new AOEConfigField("AOE", 0, 0, 20, "Sets the replace AOE for the item"));
        registry.register(stack, new BooleanConfigField("replaceSame", false, "Only replace blocks that are the same as the one you right clicked."));
        registry.register(stack, new BooleanConfigField("replaceVisible", false, "Only replace blocks that are not hidden under another block. Logic: If you click on the north side of a block. It will only replace blocks within the AOE that have air on the north side of them"));
        registry.register(stack, new BooleanConfigField("fillLogic", false, "\"Fills\" the area. e.g. if you have an area of blocks with an air gap around them (Or another block type with ReplaceSame enabled) it will only replace blocks in that area."));
        return registry;
    }
    
    public int getProfileCount(final ItemStack stack) {
        return 5;
    }
    
    public static List<BlockPos> getBlocksToReplace(final ItemStack stack, final BlockPos pos, final World world, final EnumFacing side) {
        final int range = ToolConfigHelper.getIntegerField("AOE", stack);
        final boolean replaceSame = ToolConfigHelper.getBooleanField("replaceSame", stack);
        final boolean replaceVisible = ToolConfigHelper.getBooleanField("replaceVisible", stack);
        final boolean fillLogic = ToolConfigHelper.getBooleanField("fillLogic", stack);
        final IBlockState state = world.func_180495_p(pos);
        final List<BlockPos> toReplace = new ArrayList<BlockPos>();
        final List<BlockPos> scanned = new ArrayList<BlockPos>();
        toReplace.add(pos);
        scanned.add(pos);
        scanBlocks(world, pos, pos, state, side, range, replaceSame, replaceVisible, fillLogic, toReplace, scanned);
        return toReplace;
    }
    
    private static void scanBlocks(final World world, final BlockPos pos, final BlockPos origin, final IBlockState originState, final EnumFacing side, final int range, final boolean replaceSame, final boolean replaceVisible, final boolean fillLogic, final List<BlockPos> toReplace, final List<BlockPos> scanned) {
        for (final EnumFacing dir : FacingUtils.getFacingsAroundAxis(side.func_176740_k())) {
            final BlockPos newPos = pos.func_177972_a(dir);
            if (!scanned.contains(newPos)) {
                if (isInRange(origin, newPos, range)) {
                    scanned.add(newPos);
                    final IBlockState state = world.func_180495_p(newPos);
                    final boolean validReplace = !world.func_175623_d(newPos) && (!replaceSame || state == originState) && (!replaceVisible || world.func_175623_d(newPos.func_177972_a(side)) || state.func_177230_c().func_176200_f((IBlockAccess)world, newPos.func_177972_a(side))) && (!fillLogic || state == originState);
                    if (validReplace) {
                        toReplace.add(newPos);
                    }
                    if (!fillLogic || validReplace) {
                        scanBlocks(world, newPos, origin, originState, side, range, replaceSame, replaceVisible, fillLogic, toReplace, scanned);
                    }
                }
            }
        }
    }
    
    private static boolean isInRange(final BlockPos origin, final BlockPos pos, final int range) {
        final BlockPos diff = pos.func_177973_b((Vec3i)origin);
        return Math.abs(diff.func_177958_n()) <= range && Math.abs(diff.func_177956_o()) <= range && Math.abs(diff.func_177952_p()) <= range;
    }
    
    public void addDisplayData(@Nullable final ItemStack stack, final World world, @Nullable final BlockPos pos, final List<String> displayList) {
        final ItemConfigFieldRegistry registry = new ItemConfigFieldRegistry();
        this.getFields(stack, registry);
        final Block newBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(ItemNBTHelper.getString(stack, "BlockName", "")));
        String opMode = TextFormatting.DARK_RED + "Clear Mode";
        if (newBlock != Blocks.field_150350_a) {
            opMode = TextFormatting.GREEN + "Block: " + TextFormatting.GOLD + I18n.func_135052_a(newBlock.func_176203_a((int)ItemNBTHelper.getByte(stack, "BlockData", (byte)0)).func_177230_c().func_149739_a() + ".name", new Object[0]);
        }
        displayList.add(TextFormatting.DARK_PURPLE + ToolConfigHelper.getProfileName(stack, ToolConfigHelper.getProfile(stack)));
        displayList.add(opMode);
        for (final IItemConfigField field : registry.getFields()) {
            displayList.add(InfoHelper.ITC() + I18n.func_135052_a(field.getUnlocalizedName(), new Object[0]) + ": " + InfoHelper.HITC() + field.getReadableValue());
        }
    }
}
