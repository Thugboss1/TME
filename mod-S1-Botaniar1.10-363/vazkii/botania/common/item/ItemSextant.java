// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import java.util.EnumMap;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import vazkii.botania.common.Botania;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;

public class ItemSextant extends ItemMod
{
    private static final int MAX_RADIUS = 256;
    private static final String TAG_SOURCE_X = "sourceX";
    private static final String TAG_SOURCE_Y = "sourceY";
    private static final String TAG_SOURCE_Z = "sourceZ";
    
    public ItemSextant() {
        super("sextant");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int count) {
        if (this.func_77626_a(stack) - count < 10 || !(living instanceof EntityPlayer)) {
            return;
        }
        final int x = ItemNBTHelper.getInt(stack, "sourceX", 0);
        final int y = ItemNBTHelper.getInt(stack, "sourceY", -1);
        final int z = ItemNBTHelper.getInt(stack, "sourceZ", 0);
        if (y != -1) {
            final Vector3 source = new Vector3(x, y, z);
            final double radius = calculateRadius(stack, (EntityPlayer)living);
            if (count % 10 == 0) {
                for (int i = 0; i < 360; ++i) {
                    final float radian = (float)(i * 3.141592653589793 / 180.0);
                    final double xp = x + Math.cos(radian) * radius;
                    final double zp = z + Math.sin(radian) * radius;
                    Botania.proxy.wispFX(xp + 0.5, source.y + 1.0, zp + 0.5, 0.0f, 1.0f, 1.0f, 0.3f, -0.01f);
                }
            }
        }
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase living, final int time) {
        if (!(living instanceof EntityPlayer)) {
            return;
        }
        final double radius = calculateRadius(stack, (EntityPlayer)living);
        if (1.0 < radius && radius <= 256.0) {
            final int x = ItemNBTHelper.getInt(stack, "sourceX", 0);
            final int y = ItemNBTHelper.getInt(stack, "sourceY", -1);
            final int z = ItemNBTHelper.getInt(stack, "sourceZ", 0);
            if (y != -1) {
                Botania.proxy.setMultiblock(world, x, y, z, radius, Blocks.field_150347_e);
            }
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        Botania.proxy.removeSextantMultiblock();
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_70093_af()) {
            final RayTraceResult pos = ToolCommons.raytraceFromEntity(world, (Entity)player, false, 128.0);
            if (pos != null && pos.field_72308_g == null && pos.func_178782_a() != null) {
                if (!world.field_72995_K) {
                    ItemNBTHelper.setInt(stack, "sourceX", pos.func_178782_a().func_177958_n());
                    ItemNBTHelper.setInt(stack, "sourceY", pos.func_178782_a().func_177956_o());
                    ItemNBTHelper.setInt(stack, "sourceZ", pos.func_178782_a().func_177952_p());
                }
            }
            else {
                ItemNBTHelper.setInt(stack, "sourceY", -1);
            }
            player.func_184598_c(hand);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public static double calculateRadius(final ItemStack stack, final EntityPlayer player) {
        final int x = ItemNBTHelper.getInt(stack, "sourceX", 0);
        final int y = ItemNBTHelper.getInt(stack, "sourceY", -1);
        final int z = ItemNBTHelper.getInt(stack, "sourceZ", 0);
        final Vector3 source = new Vector3(x, y, z);
        Botania.proxy.wispFX(source.x + 0.5, source.y + 1.0, source.z + 0.5, 1.0f, 0.0f, 0.0f, 0.2f, -0.1f);
        final Vector3 centerVec = Vector3.fromEntityCenter((Entity)player);
        final Vector3 diffVec = source.subtract(centerVec);
        Vector3 lookVec = new Vector3(player.func_70040_Z());
        final double mul = diffVec.y / lookVec.y;
        lookVec = lookVec.multiply(mul).add(centerVec);
        lookVec = new Vector3(MathHelper.func_76128_c(lookVec.x), lookVec.y, MathHelper.func_76128_c(lookVec.z));
        return vazkii.botania.common.core.helper.MathHelper.pointDistancePlane(source.x, source.z, lookVec.x, lookVec.z);
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHUD(final ScaledResolution resolution, final EntityPlayer player, final ItemStack stack) {
        final ItemStack onUse = player.func_184607_cu();
        final int time = player.func_184605_cv();
        if (onUse == stack && stack.func_77973_b().func_77626_a(stack) - time >= 10) {
            double radius = calculateRadius(stack, player);
            final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
            final int x = resolution.func_78326_a() / 2 + 30;
            final int y = resolution.func_78328_b() / 2;
            String s = Integer.toString((int)radius);
            final boolean inRange = 0.0 < radius && radius <= 256.0;
            if (!inRange) {
                s = TextFormatting.RED + s;
            }
            font.func_175063_a(s, (float)(x - font.func_78256_a(s) / 2), (float)(y - 4), 16777215);
            if (inRange) {
                radius += 4.0;
                GlStateManager.func_179090_x();
                GL11.glLineWidth(3.0f);
                GL11.glBegin(3);
                GlStateManager.func_179131_c(0.0f, 1.0f, 1.0f, 1.0f);
                for (int i = 0; i < 361; ++i) {
                    final float radian = (float)(i * 3.141592653589793 / 180.0);
                    final double xp = x + Math.cos(radian) * radius;
                    final double yp = y + Math.sin(radian) * radius;
                    GL11.glVertex2d(xp, yp);
                }
                GL11.glEnd();
                GlStateManager.func_179098_w();
            }
        }
    }
    
    public static class MultiblockSextant extends Multiblock
    {
        @Override
        public Map<EnumFacing, Multiblock> createRotations() {
            final Map<EnumFacing, Multiblock> ret = new EnumMap<EnumFacing, Multiblock>(EnumFacing.class);
            for (final EnumFacing e : EnumFacing.field_82609_l) {
                ret.put(e, this);
            }
            return ret;
        }
    }
}
