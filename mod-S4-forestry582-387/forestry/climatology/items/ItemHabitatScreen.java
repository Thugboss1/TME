// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.items;

import forestry.api.climate.IClimateTransformer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.Translator;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import forestry.api.climate.IClimateState;
import forestry.core.utils.StringUtil;
import net.minecraft.util.text.TextFormatting;
import forestry.core.climate.ClimateRoot;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.climate.IClimateHousing;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import forestry.core.items.IColoredItem;
import forestry.core.items.ItemForestry;

public class ItemHabitatScreen extends ItemForestry implements IColoredItem
{
    public static final String POSITION_KEY = "greenhouse";
    public static final String DIMENSION_KEY = "dimension";
    public static final String PREVIEW_KEY = "preview";
    
    public static boolean isPreviewModeActive(final ItemStack itemStack) {
        final NBTTagCompound nbtTagCompound = itemStack.func_77978_p();
        return nbtTagCompound != null && nbtTagCompound.func_74764_b("preview") && nbtTagCompound.func_74767_n("preview");
    }
    
    public static void setPreviewMode(final ItemStack itemStack, final boolean preview) {
        itemStack.func_77983_a("preview", (NBTBase)new NBTTagByte((byte)(preview ? 1 : 0)));
    }
    
    @Nullable
    public static BlockPos getPosition(final ItemStack itemStack) {
        final NBTTagCompound nbtTagCompound = itemStack.func_77978_p();
        if (nbtTagCompound == null || !nbtTagCompound.func_74764_b("greenhouse")) {
            return null;
        }
        final NBTTagCompound compound = nbtTagCompound.func_74775_l("greenhouse");
        if (compound.func_82582_d()) {
            return null;
        }
        return NBTUtil.func_186861_c(compound);
    }
    
    public static int getDimension(final ItemStack itemStack) {
        final NBTTagCompound nbtTagCompound = itemStack.func_77978_p();
        if (nbtTagCompound == null || !nbtTagCompound.func_74764_b("dimension")) {
            return Integer.MAX_VALUE;
        }
        return nbtTagCompound.func_74762_e("dimension");
    }
    
    public static boolean isValid(final ItemStack stack, @Nullable final World world) {
        final BlockPos pos = getPosition(stack);
        final int dimension = getDimension(stack);
        return pos != null && world != null && dimension != Integer.MAX_VALUE && dimension == world.field_73011_w.getDimension() && world.func_175667_e(pos) && TileUtil.getTile((IBlockAccess)world, pos, IClimateHousing.class) != null;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack itemStack = player.func_184586_b(hand);
        if (!player.func_70093_af()) {
            final boolean previewModeActive = isPreviewModeActive(itemStack);
            setPreviewMode(itemStack, !previewModeActive);
            if (!world.field_72995_K) {
                final String text = previewModeActive ? "for.habitat_screen.mode.inactive" : "for.habitat_screen.mode.active";
                player.func_146105_b((ITextComponent)new TextComponentTranslation(text, new Object[0]), true);
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStack);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (player.func_70093_af()) {
            final IClimateHousing housing = TileUtil.getTile((IBlockAccess)world, pos, IClimateHousing.class);
            if (housing != null) {
                final ItemStack heldItem = player.func_184586_b(hand);
                heldItem.func_77983_a("greenhouse", (NBTBase)NBTUtil.func_186859_a(pos));
                heldItem.func_77983_a("dimension", (NBTBase)new NBTTagInt(world.field_73011_w.getDimension()));
            }
        }
        if (!world.field_72995_K) {
            final IClimateState climateState = ClimateRoot.getInstance().getState(world, pos);
            IClimateState state;
            if (climateState.isPresent()) {
                state = climateState;
                if (!state.isPresent()) {
                    state = ClimateRoot.getInstance().getBiomeState(world, pos);
                }
            }
            else {
                state = ClimateRoot.getInstance().getBiomeState(world, pos);
            }
            if (state.isPresent()) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("for.habitat_screen.status.state", new Object[] { TextFormatting.GOLD.toString() + StringUtil.floatAsPercent(state.getTemperature()), TextFormatting.BLUE.toString() + StringUtil.floatAsPercent(state.getHumidity()) }), true);
            }
            else {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("for.habitat_screen.status.nostate", new Object[0]), true);
            }
        }
        return EnumActionResult.SUCCESS;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, tooltip, flag);
        if (world == null) {
            return;
        }
        final boolean previewModeActive = isPreviewModeActive(stack);
        tooltip.add(Translator.translateToLocal(previewModeActive ? "for.habitat_screen.mode.active" : "for.habitat_screen.mode.inactive"));
        final boolean isValid = isValid(stack, world);
        final BlockPos pos = getPosition(stack);
        if (pos != null) {
            final String state = isValid ? Translator.translateToLocalFormatted("for.habitat_screen.state.linked", pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), world.field_73011_w.getDimension()) : Translator.translateToLocal("for.habitat_screen.state.fail");
            tooltip.add(state);
        }
        if (!isValid || pos == null) {
            return;
        }
        final IClimateHousing housing = TileUtil.getTile((IBlockAccess)world, pos, IClimateHousing.class);
        if (housing == null) {
            return;
        }
        final IClimateState climateState = housing.getTransformer().getCurrent();
        tooltip.add(Translator.translateToLocalFormatted("for.habitat_screen.temperature", TextFormatting.GOLD + StringUtil.floatAsPercent(climateState.getTemperature())));
        tooltip.add(Translator.translateToLocalFormatted("for.habitat_screen.humidity", TextFormatting.BLUE + StringUtil.floatAsPercent(climateState.getHumidity())));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        if (tintIndex == 2) {
            return isValid(stack, (World)Minecraft.func_71410_x().field_71441_e) ? 1356406 : 12197655;
        }
        if (tintIndex != 1) {
            return 16777215;
        }
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (!isValid(stack, world)) {
            return 16777215;
        }
        final BlockPos pos = getPosition(stack);
        if (pos == null) {
            return 16777215;
        }
        final IClimateHousing housing = TileUtil.getTile((IBlockAccess)world, pos, IClimateHousing.class);
        if (housing == null) {
            return 16777215;
        }
        final IClimateTransformer transformer = housing.getTransformer();
        final IClimateState state = transformer.getCurrent();
        return state.getTemperatureEnum().color;
    }
}
