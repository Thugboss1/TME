// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.powered;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import appeng.core.sync.AppEngPacket;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.packets.PacketLightning;
import appeng.core.AppEng;
import appeng.util.Platform;
import appeng.api.config.Actionable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import appeng.core.AEConfig;
import appeng.items.tools.powered.powersink.AEBasePoweredItem;

public class ToolChargedStaff extends AEBasePoweredItem
{
    public ToolChargedStaff() {
        super(AEConfig.instance().getChargedStaffBattery());
    }
    
    public boolean func_77644_a(final ItemStack item, final EntityLivingBase target, final EntityLivingBase hitter) {
        if (this.getAECurrentPower(item) > 300.0) {
            this.extractAEPower(item, 300.0, Actionable.MODULATE);
            if (Platform.isServer()) {
                for (int x = 0; x < 2; ++x) {
                    final AxisAlignedBB entityBoundingBox = target.func_174813_aQ();
                    final float dx = (float)(Platform.getRandomFloat() * target.field_70130_N + entityBoundingBox.field_72340_a);
                    final float dy = (float)(Platform.getRandomFloat() * target.field_70131_O + entityBoundingBox.field_72338_b);
                    final float dz = (float)(Platform.getRandomFloat() * target.field_70130_N + entityBoundingBox.field_72339_c);
                    AppEng.proxy.sendToAllNearExcept(null, dx, dy, dz, 32.0, target.field_70170_p, new PacketLightning(dx, dy, dz));
                }
            }
            target.func_70097_a(DamageSource.field_76376_m, 6.0f);
            return true;
        }
        return false;
    }
}
