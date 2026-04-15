// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.Entity;
import vazkii.botania.api.mana.ITinyPlanetExcempt;
import com.google.common.base.Predicates;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IBaubleRender;

public class ItemTinyPlanet extends ItemBauble implements IBaubleRender
{
    public static final String TAG_ORBIT = "orbit";
    
    public ItemTinyPlanet() {
        super("tinyPlanet");
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.CHARM;
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        final double x = player.field_70165_t;
        double y = player.field_70163_u + 1.2000000476837158;
        final double z = player.field_70161_v;
        if (player.field_70170_p.field_72995_K) {
            y -= 1.6200000047683716;
        }
        applyEffect(player.field_70170_p, x, y, z);
    }
    
    public static void applyEffect(final World world, final double x, final double y, final double z) {
        final int range = 8;
        final List<EntityThrowable> entities = world.func_175647_a((Class)EntityThrowable.class, new AxisAlignedBB(x - range, y - range, z - range, x + range, y + range, z + range), Predicates.instanceOf((Class)IManaBurst.class));
        for (final EntityThrowable entity : entities) {
            final IManaBurst burst = (IManaBurst)entity;
            final ItemStack lens = burst.getSourceLens();
            if (lens != null && lens.func_77973_b() instanceof ITinyPlanetExcempt && !((ITinyPlanetExcempt)lens.func_77973_b()).shouldPull(lens)) {
                continue;
            }
            final int orbitTime = getEntityOrbitTime((Entity)entity);
            if (orbitTime == 0) {
                burst.setMinManaLoss(burst.getMinManaLoss() * 3);
            }
            final float radius = Math.min(7.5f, (Math.max(40, orbitTime) - 40) / 40.0f + 1.5f);
            final int angle = orbitTime % 360;
            final float xTarget = (float)(x + Math.cos(angle * 10 * 3.141592653589793 / 180.0) * radius);
            final float yTarget = (float)y;
            final float zTarget = (float)(z + Math.sin(angle * 10 * 3.141592653589793 / 180.0) * radius);
            final Vector3 targetVec = new Vector3(xTarget, yTarget, zTarget);
            final Vector3 currentVec = new Vector3(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
            final Vector3 moveVector = targetVec.subtract(currentVec);
            burst.setMotion(moveVector.x, moveVector.y, moveVector.z);
            incrementOrbitTime((Entity)entity);
        }
    }
    
    public static int getEntityOrbitTime(final Entity entity) {
        final NBTTagCompound cmp = entity.getEntityData();
        if (cmp.func_74764_b("orbit")) {
            return cmp.func_74762_e("orbit");
        }
        return 0;
    }
    
    public static void incrementOrbitTime(final Entity entity) {
        final NBTTagCompound cmp = entity.getEntityData();
        final int time = getEntityOrbitTime(entity);
        cmp.func_74768_a("orbit", time + 1);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        if (type == RenderType.HEAD) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179109_b(0.0f, -1.5f, 0.5f);
            Minecraft.func_71410_x().func_175602_ab().func_175016_a(ModBlocks.tinyPlanet.func_176223_P(), 1.0f);
        }
    }
}
