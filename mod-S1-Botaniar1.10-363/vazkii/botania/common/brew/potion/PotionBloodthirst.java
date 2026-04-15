// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.brew.potion;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import vazkii.botania.common.brew.ModPotions;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.monster.IMob;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionBloodthirst extends PotionMod
{
    private static final int RANGE = 64;
    
    public PotionBloodthirst() {
        super("bloodthirst", false, 12779520, 3);
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_188413_j();
    }
    
    @SubscribeEvent
    public void onSpawn(final LivingSpawnEvent.CheckSpawn event) {
        if (event.getResult() != Event.Result.ALLOW && event.getEntityLiving() instanceof IMob) {
            final AxisAlignedBB aabb = new AxisAlignedBB((double)(event.getX() - 64.0f), (double)(event.getY() - 64.0f), (double)(event.getZ() - 64.0f), (double)(event.getX() + 64.0f), (double)(event.getY() + 64.0f), (double)(event.getZ() + 64.0f));
            for (final EntityPlayer player : event.getWorld().field_73010_i) {
                if (this.hasEffect((EntityLivingBase)player) && !this.hasEffect((EntityLivingBase)player, ModPotions.emptiness) && player.func_174813_aQ().func_72326_a(aabb)) {
                    event.setResult(Event.Result.ALLOW);
                }
            }
        }
    }
}
