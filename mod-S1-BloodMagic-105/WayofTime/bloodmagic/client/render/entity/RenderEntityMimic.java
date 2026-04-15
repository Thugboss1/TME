// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntitySkull;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.StringUtils;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.model.ModelBase;
import WayofTime.bloodmagic.client.render.model.ModelMimic;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.entity.mob.EntityMimic;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderEntityMimic extends RenderLiving<EntityMimic>
{
    private static final ResourceLocation SPIDER_TEXTURES;
    Minecraft minecraft;
    
    public RenderEntityMimic(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBase)new ModelMimic(), 1.0f);
        this.minecraft = Minecraft.func_71410_x();
    }
    
    public void doRender(final EntityMimic mimic, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)mimic, x, y, z, entityYaw, partialTicks);
        GlStateManager.func_179094_E();
        if (mimic.getMimicItemStack() != null) {
            GlStateManager.func_179094_E();
            if (this.field_188301_f) {
                GlStateManager.func_179142_g();
                GlStateManager.func_187431_e(this.func_188298_c((Entity)mimic));
            }
            GlStateManager.func_179137_b(x, y, z);
            final ItemStack itemstack = mimic.getMimicItemStack();
            final Item item = itemstack.func_77973_b();
            final Minecraft minecraft = Minecraft.func_71410_x();
            GlStateManager.func_179094_E();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            if (item == Items.field_151144_bL) {
                final float f2 = 1.1875f;
                GlStateManager.func_179152_a(1.1875f, -1.1875f, -1.1875f);
                GameProfile gameprofile = null;
                if (itemstack.func_77942_o()) {
                    final NBTTagCompound nbttagcompound = itemstack.func_77978_p();
                    if (nbttagcompound.func_150297_b("SkullOwner", 10)) {
                        gameprofile = NBTUtil.func_152459_a(nbttagcompound.func_74775_l("SkullOwner"));
                    }
                    else if (nbttagcompound.func_150297_b("SkullOwner", 8)) {
                        final String s = nbttagcompound.func_74779_i("SkullOwner");
                        if (!StringUtils.func_151246_b(s)) {
                            gameprofile = TileEntitySkull.func_174884_b(new GameProfile((UUID)null, s));
                            nbttagcompound.func_74782_a("SkullOwner", (NBTBase)NBTUtil.func_180708_a(new NBTTagCompound(), gameprofile));
                        }
                    }
                }
                TileEntitySkullRenderer.field_147536_b.func_188190_a(-0.5f, 0.0f, -0.5f, EnumFacing.UP, 180.0f, itemstack.func_77960_j(), gameprofile, -1, 0.0f);
            }
            else if (!(item instanceof ItemArmor) || ((ItemArmor)item).func_185083_B_() != EntityEquipmentSlot.HEAD) {
                GlStateManager.func_179109_b(0.0f, 0.5f, 0.0f);
                GlStateManager.func_179114_b(-(mimic.field_70758_at + partialTicks * (mimic.field_70759_as - mimic.field_70758_at)) - 180.0f, 0.0f, 1.0f, 0.0f);
                minecraft.func_175597_ag().func_178099_a((EntityLivingBase)mimic, itemstack, ItemCameraTransforms.TransformType.HEAD);
            }
            GlStateManager.func_179121_F();
            if (this.field_188301_f) {
                GlStateManager.func_187417_n();
                GlStateManager.func_179119_h();
            }
            GlStateManager.func_179121_F();
            super.func_76986_a((EntityLiving)mimic, x, y, z, entityYaw, partialTicks);
        }
        GlStateManager.func_179121_F();
        if (!this.field_188301_f) {
            this.func_110827_b((EntityLiving)mimic, x, y, z, entityYaw, partialTicks);
        }
    }
    
    protected float getDeathMaxRotation(final EntityMimic mimic) {
        return 180.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntityMimic mimic) {
        return RenderEntityMimic.SPIDER_TEXTURES;
    }
    
    static {
        SPIDER_TEXTURES = new ResourceLocation("textures/entity/spider/spider.png");
    }
}
