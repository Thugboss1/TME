// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.weapons;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import com.zeitheron.hammercore.utils.math.vec.Vector3;
import java.util.Map;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.EnumActionResult;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import com.zeitheron.hammercore.net.IPacket;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.zeitheron.thaumicadditions.net.fxh.FXShadowBeamParticle;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import com.zeitheron.hammercore.utils.VecDir;
import net.minecraft.entity.Entity;
import java.util.HashMap;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.enchantment.Enchantment;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.zeitheron.thaumicadditions.api.items.IAspectChargableItem;
import net.minecraft.item.Item;

public class ItemShadowBeamStaff extends Item implements IAspectChargableItem
{
    public ItemShadowBeamStaff() {
        this.func_77655_b("shadow_beam_staff");
        this.func_77625_d(1);
    }
    
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final int count = this.getHeldAspects(stack).getAmount(Aspect.ELDRITCH);
        tooltip.add(String.format(Aspect.ELDRITCH.getName() + ": %,d/%,d", count, 500));
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return false;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack held = playerIn.func_184586_b(handIn);
        final AspectList al = AspectChargableItemHelper.getAspects(held);
        final int alienis = al.getAmount(Aspect.ELDRITCH);
        if (!worldIn.field_72995_K && (alienis > 0 || playerIn.field_71075_bZ.field_75098_d)) {
            final List<Vec3d> positions = new ArrayList<Vec3d>();
            double cx = 0.0;
            double cy = 0.0;
            double cz = 0.0;
            recursiveLoop(playerIn, 1.0f, positions, 80.0);
            final Vec3d v = positions.get(0);
            positions.set(0, new Vec3d(v.field_72450_a, v.field_72448_b - 0.5, v.field_72449_c));
            for (int i = 0; i < positions.size(); ++i) {
                final Vec3d s = positions.get(i);
                cx += s.field_72450_a;
                cy += s.field_72448_b;
                cz += s.field_72449_c;
            }
            cx /= positions.size();
            cy /= positions.size();
            cz /= positions.size();
            final Map<Entity, Integer> strikes = new HashMap<Entity, Integer>();
            for (int j = 0; j < positions.size() - 1; ++j) {
                final Vec3d s2 = positions.get(j);
                final Vec3d e = positions.get(j + 1);
                final Vec3d dir = e.func_178788_d(s2).func_72432_b();
                final double dist = s2.func_72438_d(e);
                new VecDir(s2, e.func_72432_b(), dist).getEntitiesWithinDir(worldIn, (Class)EntityLivingBase.class).forEach(ent -> {
                    final Integer n = strikes.put(ent, strikes.computeIfAbsent(ent, e2 -> 0) + 1);
                    return;
                });
            }
            strikes.remove(playerIn);
            strikes.forEach((ent, count) -> ent.func_70097_a(DamageSource.func_76365_a(playerIn), (float)(5 * count)));
            HCNet.INSTANCE.sendToAllAround((IPacket)FXShadowBeamParticle.create(positions), new NetworkRegistry.TargetPoint(worldIn.field_73011_w.getDimension(), cx, cy, cz, 256.0));
            SoundUtil.playSoundEffect(worldIn, "thaumadditions:shadow_beam", cx, cy, cz, 5.0f, 1.0f, SoundCategory.PLAYERS);
            if (!playerIn.field_71075_bZ.field_75098_d) {
                al.remove(Aspect.ELDRITCH, 1);
                AspectChargableItemHelper.setAspects(held, al);
            }
        }
        playerIn.func_184811_cZ().func_185145_a((Item)this, 20);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)held);
    }
    
    public static void recursiveLoop(final EntityPlayer player, final float partialTime, final List<Vec3d> positions, double distance) {
        final Vector3 vector3;
        final Vector3 v = vector3 = new Vector3(player.field_70169_q + (player.field_70165_t - player.field_70169_q) * partialTime, player.field_70167_r + (player.field_70163_u - player.field_70167_r) * partialTime, player.field_70166_s + (player.field_70161_v - player.field_70166_s) * partialTime);
        vector3.y += player.func_70047_e();
        final Vec3d headVec = v.vec3();
        positions.add(headVec);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        final Vec3d endVec = headVec.func_72441_c(lookVec.field_72450_a * distance, lookVec.field_72448_b * distance, lookVec.field_72449_c * distance);
        RayTraceResult res = player.field_70170_p.func_147447_a(headVec, endVec, false, true, true);
        if (res != null && res.field_72313_a == RayTraceResult.Type.BLOCK) {
            Vec3d end = res.field_72307_f;
            positions.add(end);
            distance -= positions.get(0).func_72438_d(end);
            for (boolean hasChanged = true; hasChanged; hasChanged = true) {
                hasChanged = false;
                final Vec3d start = positions.get(positions.size() - 1);
                Vec3d dir = start.func_178788_d((Vec3d)positions.get(positions.size() - 2)).func_72432_b();
                final EnumFacing.Axis axe = res.field_178784_b.func_176740_k();
                if (axe == EnumFacing.Axis.X) {
                    dir = new Vec3d(-dir.field_72450_a, dir.field_72448_b, dir.field_72449_c);
                }
                if (axe == EnumFacing.Axis.Y) {
                    dir = new Vec3d(dir.field_72450_a, -dir.field_72448_b, dir.field_72449_c);
                }
                if (axe == EnumFacing.Axis.Z) {
                    dir = new Vec3d(dir.field_72450_a, dir.field_72448_b, -dir.field_72449_c);
                }
                end = start.func_178787_e(dir.func_186678_a(distance));
                res = player.field_70170_p.func_147447_a(start.func_178787_e(dir.func_186678_a(0.01)), end, false, true, true);
                if (res == null || res.field_72313_a != RayTraceResult.Type.BLOCK) {
                    positions.add(end);
                    break;
                }
                end = res.field_72307_f;
                positions.add(end);
                distance -= start.func_72438_d(end);
            }
        }
        else {
            positions.add(endVec);
        }
    }
    
    public AspectList getHeldAspects(final ItemStack stack) {
        return AspectChargableItemHelper.getAspects(stack);
    }
    
    public boolean canAcceptAspect(final ItemStack stack, final Aspect aspect) {
        return aspect == Aspect.ELDRITCH;
    }
    
    public int getMaxAspectCount(final ItemStack stack, final Aspect aspect) {
        return 500;
    }
    
    public int acceptAspect(final ItemStack stack, final Aspect aspect, int amount) {
        if (aspect == Aspect.ELDRITCH) {
            final AspectList al = this.getHeldAspects(stack);
            amount = Math.min(500 - al.getAmount(aspect), amount);
            al.add(aspect, amount);
            AspectChargableItemHelper.setAspects(stack, al);
            return amount;
        }
        return 0;
    }
    
    public int extractAspect(final ItemStack stack, final Aspect aspect, int amount) {
        if (aspect == Aspect.ELDRITCH) {
            final AspectList al = this.getHeldAspects(stack);
            amount = Math.min(al.getAmount(aspect), amount);
            al.remove(aspect, amount);
            AspectChargableItemHelper.setAspects(stack, al);
            return amount;
        }
        return 0;
    }
    
    public Aspect getCurrentRequest(final ItemStack stack) {
        return Aspect.ELDRITCH;
    }
}
