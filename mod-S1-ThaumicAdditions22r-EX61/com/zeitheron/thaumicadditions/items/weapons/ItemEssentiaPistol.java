// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.weapons;

import com.zeitheron.hammercore.client.render.vertex.SimpleBlockRendering;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.client.utils.RenderBlocks;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import com.zeitheron.hammercore.client.render.item.IItemRender;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumHandSide;
import net.minecraft.entity.EntityLivingBase;
import com.zeitheron.thaumicadditions.entity.EntityEssentiaShot;
import net.minecraft.util.EnumActionResult;
import com.zeitheron.hammercore.internal.GuiManager;
import com.zeitheron.hammercore.utils.WorldLocation;
import com.zeitheron.thaumicadditions.init.GuisTAR;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.thaumicadditions.api.items.EssentiaJarManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.Item;

public class ItemEssentiaPistol extends Item
{
    final AspectList emptylist;
    
    public ItemEssentiaPistol() {
        this.emptylist = new AspectList();
        this.func_77655_b("essentia_pistol");
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final int i = stack.func_77942_o() ? stack.func_77978_p().func_74762_e("Count") : 1;
        tooltip.add(I18n.func_135052_a("tooltip.thaumadditions:essentia_pistol.shoot", new Object[] { i }));
        final ItemStack jarStack = getJar(stack);
        final EssentiaJarManager.IJar jar = EssentiaJarManager.fromStack(jarStack);
        final AspectList list = (jar != null) ? jar.getEssentia(jarStack) : this.emptylist;
        for (final Aspect a : list.getAspectsSortedByAmount()) {
            tooltip.add(" - " + a.getName() + " x" + String.format("%,d", list.getAmount(a)));
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (playerIn.func_70093_af()) {
            GuiManager.openGuiCallback(GuisTAR.ESSENTIA_PISTOL, playerIn, new WorldLocation(worldIn, playerIn.func_180425_c()));
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(handIn));
        }
        final ItemStack stack = playerIn.func_184586_b(handIn);
        final ItemStack jarStack = getJar(stack);
        final EssentiaJarManager.IJar jar = EssentiaJarManager.fromStack(jarStack);
        final AspectList aspects = (jar != null) ? jar.getEssentia(jarStack) : this.emptylist;
        if (aspects != null && aspects.visSize() > 0) {
            if (!worldIn.field_72995_K) {
                final Aspect as = aspects.getAspects()[0];
                if (as == null) {
                    return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
                }
                final int amt = Math.min(Math.max(stack.func_77978_p().func_74762_e("Count"), 1), aspects.getAmount(as));
                final AspectList a = new AspectList();
                a.add(as, amt);
                final EntityEssentiaShot shot = new EntityEssentiaShot(worldIn, (EntityLivingBase)playerIn, a);
                final EnumHandSide hs = playerIn.func_184591_cq();
                final int shift = ((hs == EnumHandSide.RIGHT && handIn == EnumHand.MAIN_HAND) || (hs == EnumHandSide.LEFT && handIn == EnumHand.OFF_HAND)) ? 90 : -90;
                final float yaw = playerIn.field_70177_z + shift;
                final float pitch = playerIn.field_70125_A;
                final float f = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
                final float f2 = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
                final float f3 = -MathHelper.func_76134_b(-pitch * 0.017453292f);
                final float f4 = MathHelper.func_76126_a(-pitch * 0.017453292f);
                final Vec3d look = new Vec3d((double)(f2 * f3), (double)f4, (double)(f * f3));
                final Vec3d actualLook = playerIn.func_70676_i(1.0f).func_186678_a(0.4000000059604645);
                final EntityEssentiaShot entityEssentiaShot = shot;
                entityEssentiaShot.field_70165_t += look.field_72450_a * 0.6499999761581421 + actualLook.field_72450_a;
                final EntityEssentiaShot entityEssentiaShot2 = shot;
                entityEssentiaShot2.field_70163_u += actualLook.field_72448_b;
                final EntityEssentiaShot entityEssentiaShot3 = shot;
                entityEssentiaShot3.field_70161_v += look.field_72449_c * 0.6499999761581421 + actualLook.field_72449_c;
                shot.func_184538_a((Entity)playerIn, playerIn.field_70125_A, playerIn.field_70177_z, 0.0f, 1.5f, 0.0f);
                worldIn.func_72838_d((Entity)shot);
                if (!playerIn.field_71075_bZ.field_75098_d) {
                    jar.drain(jarStack, as, amt);
                    setJar(stack, jarStack);
                }
                SoundUtil.playSoundEffect(worldIn, "thaumadditions:essentia_pistol_shoot", playerIn.field_70165_t, playerIn.field_70163_u, playerIn.field_70161_v, 1.0f, 1.0f, SoundCategory.PLAYERS);
            }
            playerIn.func_184811_cZ().func_185145_a((Item)this, 10);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    public static void setJar(final ItemStack pistol, final ItemStack jar) {
        if (!pistol.func_190926_b()) {
            if (!pistol.func_77942_o()) {
                pistol.func_77982_d(new NBTTagCompound());
            }
            pistol.func_77978_p().func_74782_a("Jar", (NBTBase)jar.serializeNBT());
        }
    }
    
    public static ItemStack getJar(final ItemStack pistol) {
        if (!pistol.func_190926_b() && pistol.func_77942_o() && pistol.func_77978_p().func_74764_b("Jar")) {
            return new ItemStack(pistol.func_77978_p().func_74775_l("Jar"));
        }
        return ItemStack.field_190927_a;
    }
    
    @SideOnly(Side.CLIENT)
    public static class ItemRendererEssentiaPistol implements IItemRender
    {
        final AspectList emptylist;
        
        public ItemRendererEssentiaPistol() {
            this.emptylist = new AspectList();
        }
        
        public void renderItem(final ItemStack item) {
            final ItemStack jarStack = ItemEssentiaPistol.getJar(item);
            final EssentiaJarManager.IJar jar = EssentiaJarManager.fromStack(jarStack);
            final AspectList list = (jar != null) ? jar.getEssentia(jarStack) : this.emptylist;
            if (list == null || list.visSize() == 0) {
                return;
            }
            final float fill = list.visSize() / Math.max(1.0f, (float)jar.capacity(jarStack));
            final int color = AspectUtil.getColor(list, true);
            GlStateManager.func_179094_E();
            GlStateManager.func_179123_a();
            GlStateManager.func_179084_k();
            GL11.glBlendFunc(770, 771);
            GL11.glDisable(2896);
            GlStateManager.func_179114_b(22.5f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final SimpleBlockRendering sbr = RenderBlocks.forMod("thaumadditions").simpleRenderer;
            sbr.begin();
            sbr.setSprite(Minecraft.func_71410_x().func_147117_R().func_110572_b("thaumcraft:blocks/animatedglow"));
            Arrays.fill(sbr.rgb, color);
            sbr.setRenderBounds(0.4749999940395355, 0.5699999928474426, 0.4950000047683716, 0.5600000023841858, (double)(0.57f + 0.18f * fill), 0.5860000252723694);
            sbr.setBrightness(255);
            sbr.drawBlock(0.0, -0.02500000037252903, -0.019999999552965164);
            sbr.end();
            GL11.glEnable(2896);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179099_b();
            GlStateManager.func_179121_F();
        }
    }
}
