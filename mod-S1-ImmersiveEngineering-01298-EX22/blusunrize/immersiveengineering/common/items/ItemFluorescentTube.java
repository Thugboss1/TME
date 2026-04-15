// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Arrays;
import javax.annotation.Nonnull;
import net.minecraft.util.DamageSource;
import java.util.Map;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import blusunrize.immersiveengineering.client.ClientProxy;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.entities.EntityFluorescentTube;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.api.tool.IElectricEquipment;
import blusunrize.immersiveengineering.api.tool.IConfigurableTool;

public class ItemFluorescentTube extends ItemIEBase implements IConfigurableTool, IElectricEquipment, IOBJModelCallback<ItemStack>
{
    private static final String LIT_TIME = "litTime";
    private static final String LIT_STRENGTH = "litStrength";
    private static final String[][] special;
    
    public ItemFluorescentTube() {
        super("fluorescent_tube", 1, new String[0]);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (side == EnumFacing.UP) {
            if (!world.field_72995_K) {
                final ItemStack stack = player.func_184586_b(hand);
                final Vec3d look = player.func_70040_Z();
                final float angle = (float)Math.toDegrees(Math.atan2(look.field_72450_a, look.field_72449_c));
                final EntityFluorescentTube tube = new EntityFluorescentTube(world, stack.func_77946_l(), angle);
                tube.func_70107_b((double)(pos.func_177958_n() + hitX), pos.func_177956_o() + 1.5, (double)(pos.func_177952_p() + hitZ));
                world.func_72838_d((Entity)tube);
                stack.func_77979_a(1);
                if (stack.func_190916_E() > 0) {
                    player.func_184201_a(EntityEquipmentSlot.MAINHAND, stack);
                }
                else {
                    player.func_184201_a(EntityEquipmentSlot.MAINHAND, ItemStack.field_190927_a);
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(player, world, pos, hand, side, hitX, hitY, hitZ);
    }
    
    public static float[] getRGB(final ItemStack s) {
        if (ItemNBTHelper.hasKey(s, "rgb")) {
            final NBTTagCompound nbt = ItemNBTHelper.getTagCompound(s, "rgb");
            return new float[] { nbt.func_74760_g("r"), nbt.func_74760_g("g"), nbt.func_74760_g("b") };
        }
        return new float[] { 1.0f, 1.0f, 1.0f };
    }
    
    public static void setRGB(final ItemStack s, final float[] rgb) {
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74776_a("r", rgb[0]);
        nbt.func_74776_a("g", rgb[1]);
        nbt.func_74776_a("b", rgb[2]);
        ItemNBTHelper.setTagCompound(s, "rgb", nbt);
    }
    
    @Override
    public boolean canConfigure(final ItemStack stack) {
        return true;
    }
    
    @Override
    public ToolConfig.ToolConfigBoolean[] getBooleanOptions(final ItemStack stack) {
        return new ToolConfig.ToolConfigBoolean[0];
    }
    
    @Override
    public ToolConfig.ToolConfigFloat[] getFloatOptions(final ItemStack stack) {
        final ToolConfig.ToolConfigFloat[] ret = new ToolConfig.ToolConfigFloat[3];
        final float[] rgb = getRGB(stack);
        ret[0] = new ToolConfig.ToolConfigFloat("red", 60, 20, rgb[0]);
        ret[1] = new ToolConfig.ToolConfigFloat("green", 60, 40, rgb[1]);
        ret[2] = new ToolConfig.ToolConfigFloat("blue", 60, 60, rgb[2]);
        return ret;
    }
    
    @Override
    public void applyConfigOption(final ItemStack stack, final String key, final Object value) {
        final int id = key.equals("red") ? 0 : (key.equals("green") ? 1 : 2);
        final float[] rgb = getRGB(stack);
        rgb[id] = (float)value;
        setRGB(stack, rgb);
    }
    
    @Override
    public String fomatConfigName(final ItemStack stack, final ToolConfig config) {
        return config.name;
    }
    
    @Override
    public String fomatConfigDescription(final ItemStack stack, final ToolConfig config) {
        return config.name;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        list.add(I18n.func_135052_a("desc.immersiveengineering.info.colour", new Object[] { "#" + hexColorString(stack) }));
    }
    
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRenderer(final ItemStack stack) {
        return ClientProxy.itemFont;
    }
    
    public boolean hasCustomItemColours() {
        return true;
    }
    
    public int getColourForIEItem(final ItemStack stack, final int pass) {
        if (pass == 0) {
            return getRGBInt(stack, 1.0f);
        }
        return super.getColourForIEItem(stack, pass);
    }
    
    public static int getRGBInt(final ItemStack stack, final float factor) {
        final float[] fRGB = getRGB(stack);
        return ((int)(fRGB[0] * 255.0f * factor) << 16) + ((int)(fRGB[1] * 255.0f * factor) << 8) + (int)(fRGB[2] * 255.0f * factor);
    }
    
    public static String hexColorString(final ItemStack stack) {
        String hexCol;
        for (hexCol = Integer.toHexString(getRGBInt(stack, 1.0f)); hexCol.length() < 6; hexCol = "0" + hexCol) {}
        return hexCol;
    }
    
    public static boolean isLit(final ItemStack stack) {
        return ItemNBTHelper.hasKey(stack, "litTime");
    }
    
    public static void setLit(final ItemStack stack, final float strength) {
        ItemNBTHelper.setInt(stack, "litTime", 35);
        ItemNBTHelper.setFloat(stack, "litStrength", MathHelper.func_76131_a(strength, 0.0f, 1.0f));
    }
    
    @Override
    public void onStrike(final ItemStack s, final EntityEquipmentSlot eqSlot, final EntityLivingBase p, final Map<String, Object> cache, final DamageSource dmg, final ElectricSource eSource) {
        setLit(s, eSource.level);
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        super.func_77663_a(stack, worldIn, entityIn, itemSlot, isSelected);
        if (!worldIn.field_72995_K && isLit(stack)) {
            int litTicksRemaining = ItemNBTHelper.getInt(stack, "litTime");
            if (--litTicksRemaining <= 0) {
                ItemNBTHelper.remove(stack, "litTime");
                ItemNBTHelper.remove(stack, "litStrength");
            }
            else {
                ItemNBTHelper.setInt(stack, "litTime", litTicksRemaining);
            }
        }
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, @Nonnull final ItemStack newStack, final boolean slotChanged) {
        return !ItemStack.func_179545_c(oldStack, newStack) || !Arrays.equals(getRGB(oldStack), getRGB(newStack));
    }
    
    @Override
    public String[][] getSpecialGroups(final ItemStack stack, final ItemCameraTransforms.TransformType transform, final EntityLivingBase entity) {
        if (isLit(stack)) {
            return ItemFluorescentTube.special;
        }
        return IOBJModelCallback.EMPTY_STRING_A;
    }
    
    @Override
    public boolean areGroupsFullbright(final ItemStack stack, final String[] groups) {
        return groups.length == 1 && "tube".equals(groups[0]) && isLit(stack);
    }
    
    @Override
    public int getRenderColour(final ItemStack object, final String group) {
        if ("tube".equals(group)) {
            final boolean lit = isLit(object);
            final float min = 0.3f + (lit ? (ItemNBTHelper.getFloat(object, "litStrength") * 0.68f) : 0.0f);
            final float mult = min + (lit ? (Utils.RAND.nextFloat() * MathHelper.func_76131_a(1.0f - min, 0.0f, 0.1f)) : 0.0f);
            return getRGBInt(object, mult) | 0xFF000000;
        }
        return -15658735;
    }
    
    static {
        special = new String[][] { { "tube" } };
    }
}
