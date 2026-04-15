// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketFractureLocatorUpdate;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.common.util.FractureLocatorSearchManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemFractureLocator extends ItemTABase
{
    public ItemFractureLocator() {
        super(new String[0]);
        this.func_77627_a(true);
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && entity instanceof EntityPlayerMP && FractureLocatorSearchManager.canPlayerRequestLocation((EntityPlayer)entity)) {
            final BlockPos nearest = FractureLocatorSearchManager.findNearestFracture(world, entity.func_180425_c());
            if (nearest != null) {
                TANetwork.INSTANCE.sendTo((IMessage)new PacketFractureLocatorUpdate(nearest), (EntityPlayerMP)entity);
            }
            else {
                TANetwork.INSTANCE.sendTo((IMessage)new PacketFractureLocatorUpdate(), (EntityPlayerMP)entity);
            }
            FractureLocatorSearchManager.resetPlayerLocationTime((EntityPlayer)entity);
        }
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ARCANE;
    }
    
    @SideOnly(Side.CLIENT)
    private double getLookYaw(final Entity entity) {
        double yaw = 0.0;
        if (entity instanceof EntityLivingBase) {
            yaw = ((EntityLivingBase)entity).field_70759_as;
        }
        else {
            yaw = entity.field_70177_z;
        }
        return (double)Math.floorMod((long)yaw + 90L, 360L);
    }
    
    @SideOnly(Side.CLIENT)
    private double normalize(double input) {
        input = (input + 3.141592653589793) % 6.283185307179586;
        if (input < 0.0) {
            input += 6.283185307179586;
        }
        return input - 3.141592653589793;
    }
    
    @SideOnly(Side.CLIENT)
    private double angleDifference(final double a1, final double a2) {
        return this.normalize(a2 - a1);
    }
    
    @SideOnly(Side.CLIENT)
    private double calcError(final double value, final double expected) {
        return Math.abs(this.angleDifference(expected, value)) / 3.141592653589793;
    }
    
    @SideOnly(Side.CLIENT)
    public int getTintColor(final ItemStack stack) {
        if (stack.func_77942_o() && stack.func_77978_p().func_74767_n("found")) {
            final int[] pos = stack.func_77978_p().func_74759_k("pos");
            if (pos.length == 3) {
                final Vec3d fracture = new Vec3d((double)pos[0], (double)pos[1], (double)pos[2]);
                final Entity entity = (Entity)((stack.func_82836_z() != null) ? stack.func_82836_z() : Minecraft.func_71410_x().field_71439_g);
                final float partialTicks = Minecraft.func_71410_x().func_184121_ak();
                final Vec3d playerPos = entity.func_174824_e(partialTicks);
                final double optimalAngle = this.normalize(Math.atan2(fracture.field_72449_c + 0.5 - playerPos.field_72449_c, fracture.field_72450_a + 0.5 - playerPos.field_72450_a));
                final double currentYaw = this.getLookYaw(entity) * 3.141592653589793 / 180.0;
                final int factor = (int)((1.0 - MathHelper.func_151237_a(this.calcError(currentYaw, optimalAngle), 0.0, 0.85)) * 255.0);
                return factor | factor << 8 | factor << 16;
            }
        }
        return 0;
    }
}
